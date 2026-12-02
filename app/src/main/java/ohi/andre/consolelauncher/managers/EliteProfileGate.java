package ohi.andre.consolelauncher.managers;

import android.app.Activity;
import android.app.AlertDialog;
import android.text.InputType;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.content.SharedPreferences;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.PackageManager;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import android.preference.PreferenceManager;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Local profile gate. Password and PIN are independently salted PBKDF2 hashes. */
public final class EliteProfileGate {
    private static boolean sessionReady = false;
    private static final String PREFIX = "tui_elite_";
    private static final String GUEST_APPS = PREFIX + "guest_allowed_packages";
    private EliteProfileGate() {}

    public static boolean check(Activity activity, Runnable onReady) {
        if (sessionReady) return true;
        SharedPreferences p = prefs(activity);
        if (!p.getBoolean(PREFIX + "created", false)) {
            showCreate(activity, onReady);
        } else {
            showUnlock(activity, onReady);
        }
        return false;
    }

    private static SharedPreferences prefs(Activity a) { return PreferenceManager.getDefaultSharedPreferences(a); }
    private static EditText field(Activity a, String hint, int type) {
        EditText e = new EditText(a); e.setHint(hint); e.setInputType(type); return e;
    }
    private static LinearLayout layout(Activity a) {
        LinearLayout l = new LinearLayout(a); l.setOrientation(LinearLayout.VERTICAL);
        int pad=(int)(a.getResources().getDisplayMetrics().density*18); l.setPadding(pad,pad,pad,pad); return l;
    }
    private static void showCreate(Activity a, Runnable ready) {
        LinearLayout box=layout(a);
        EditText first=field(a,"Prénom",InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_FLAG_CAP_WORDS);
        EditText last=field(a,"Nom",InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_FLAG_CAP_WORDS);
        EditText password=field(a,"Mot de passe (8 caractères minimum)",InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_VARIATION_PASSWORD);
        EditText pin=field(a,"Code PIN (4 à 8 chiffres)",InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_VARIATION_PASSWORD);
        box.addView(first); box.addView(last); box.addView(password); box.addView(pin);
        new AlertDialog.Builder(a).setTitle("Créer le profil T-UI ELITE").setMessage("Profil local. Le compte Google reste facultatif.")
            .setView(box).setCancelable(false)
            .setPositiveButton("Créer le profil",(d,w)->{
                String f=first.getText().toString().trim(), l=last.getText().toString().trim();
                String pw=password.getText().toString(), pn=pin.getText().toString();
                if(f.isEmpty()||l.isEmpty()||pw.length()<8||!pn.matches("[0-9]{4,8}")) {
                    new AlertDialog.Builder(a).setMessage("Renseigne prénom, nom, mot de passe (8 caractères minimum) et PIN (4 à 8 chiffres).")
                        .setPositiveButton("Recommencer",(x,y)->showCreate(a,ready)).show(); return;
                }
                SharedPreferences.Editor ed=prefs(a).edit(); ed.putString(PREFIX+"first",f).putString(PREFIX+"last",l)
                    .putString(PREFIX+"password",hash(pw)).putString(PREFIX+"pin",hash(pn)).putBoolean(PREFIX+"created",true).apply();
                chooseSession(a,ready);
            }).setNegativeButton("Mode invité",(d,w)->{ startGuest(a, ready); }).show();
    }
    private static void showUnlock(Activity a, Runnable ready) {
        LinearLayout box=layout(a);
        EditText pw=field(a,"Mot de passe",InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_VARIATION_PASSWORD);
        EditText pin=field(a,"ou code PIN",InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_VARIATION_PASSWORD);
        box.addView(pw); box.addView(pin);
        String name=prefs(a).getString(PREFIX+"first","")+" "+prefs(a).getString(PREFIX+"last","");
        new AlertDialog.Builder(a).setTitle("Bienvenue, "+name.trim()).setView(box).setCancelable(false)
            .setPositiveButton("Déverrouiller",(d,w)->{
                SharedPreferences p=prefs(a); String a1=hash(pw.getText().toString()), a2=hash(pin.getText().toString());
                if(verify(pw.getText().toString(), p.getString(PREFIX+"password","")) || verify(pin.getText().toString(), p.getString(PREFIX+"pin",""))) chooseSession(a,ready);
                else new AlertDialog.Builder(a).setMessage("Identifiants incorrects.").setPositiveButton("Réessayer",(x,y)->showUnlock(a,ready)).setNegativeButton("Invité",(x,y)->{startGuest(a, ready);}).show();
            }).setNegativeButton("Mode invité",(d,w)->{startGuest(a, ready);}).show();
    }
    private static void startGuest(Activity a, Runnable ready) {
        prefs(a).edit().putBoolean(PREFIX+"guest", true).apply();
        sessionReady = true;
        if (prefs(a).getStringSet(GUEST_APPS, null) == null || prefs(a).getStringSet(GUEST_APPS, new HashSet<String>()).size() != 4) {
            configureGuestApps(a, ready);
        } else ready.run();
    }

    private static void configureGuestApps(Activity a, Runnable ready) {
        Intent query = new Intent(Intent.ACTION_MAIN, null);
        query.addCategory(Intent.CATEGORY_LAUNCHER);
        PackageManager pm = a.getPackageManager();
        java.util.List<ResolveInfo> found = pm.queryIntentActivities(query, 0);
        final ArrayList<ResolveInfo> apps = new ArrayList<>();
        for (ResolveInfo r : found) {
            if (r.activityInfo == null || a.getPackageName().equals(r.activityInfo.packageName)) continue;
            apps.add(r);
        }
        Collections.sort(apps, new Comparator<ResolveInfo>() {
            @Override public int compare(ResolveInfo x, ResolveInfo y) {
                return x.loadLabel(pm).toString().compareToIgnoreCase(y.loadLabel(pm).toString());
            }
        });
        final String[] labels = new String[apps.size()];
        final boolean[] checked = new boolean[apps.size()];
        final Set<String> selected = new HashSet<>();
        for (int i=0;i<apps.size();i++) {
            labels[i] = apps.get(i).loadLabel(pm).toString();
            checked[i] = selected.contains(apps.get(i).activityInfo.packageName);
        }
        new AlertDialog.Builder(a).setTitle("Mode invité : choisir 4 applications")
            .setMultiChoiceItems(labels, checked, (dialog, which, isChecked) -> {
                if (isChecked && selected.size() >= 4) {
                    ((android.app.AlertDialog)dialog).getListView().setItemChecked(which, false);
                    Toast.makeText(a, "Quatre applications maximum.", Toast.LENGTH_SHORT).show();
                    return;
                }
                String pkg = apps.get(which).activityInfo.packageName;
                if (isChecked) selected.add(pkg); else selected.remove(pkg);
            })
            .setCancelable(false)
            .setPositiveButton("Valider", (dialog, which) -> {
                if (selected.size() != 4) {
                    Toast.makeText(a, "Sélectionne exactement quatre applications.", Toast.LENGTH_LONG).show();
                    configureGuestApps(a, ready);
                    return;
                }
                prefs(a).edit().putStringSet(GUEST_APPS, new HashSet<>(selected)).apply();
                ready.run();
            }).setNegativeButton("Quitter", (dialog, which) -> {
                sessionReady = false;
                a.finish();
            }).show();
    }

    public static boolean isGuestAppAllowed(Activity a, String packageName) {
        if (!isGuest(a)) return true;
        Set<String> allowed = prefs(a).getStringSet(GUEST_APPS, null);
        return allowed != null && allowed.size() == 4 && allowed.contains(packageName);
    }

    public static String guestAllowedApps(Activity a) {
        Set<String> allowed = prefs(a).getStringSet(GUEST_APPS, new HashSet<String>());
        return allowed.toString();
    }

    private static void chooseSession(Activity a,Runnable ready) {
        prefs(a).edit().putBoolean(PREFIX+"guest",false).apply(); sessionReady=true; ready.run();
    }
    public static String displayName(Activity a) { SharedPreferences p=prefs(a); return p.getString(PREFIX+"first","")+" "+p.getString(PREFIX+"last",""); }
    public static boolean isGuest(Activity a) { return prefs(a).getBoolean(PREFIX+"guest",false); }
    public static void endSession() { sessionReady=false; }
    private static String hash(String value) {
        try {
            byte[] salt = new byte[16]; new SecureRandom().nextBytes(salt);
            PBEKeySpec spec = new PBEKeySpec(value.toCharArray(), salt, 150000, 256);
            byte[] out = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            return Base64.encodeToString(salt, Base64.NO_WRAP) + ":" + Base64.encodeToString(out, Base64.NO_WRAP);
        } catch(Exception e) { return ""; }
    }
    private static boolean verify(String value, String stored) {
        try {
            String[] parts = stored.split(":"); if (parts.length != 2) return false;
            byte[] salt = Base64.decode(parts[0], Base64.NO_WRAP);
            byte[] expected = Base64.decode(parts[1], Base64.NO_WRAP);
            PBEKeySpec spec = new PBEKeySpec(value.toCharArray(), salt, 150000, 256);
            byte[] actual = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            return MessageDigest.isEqual(expected, actual);
        } catch(Exception e) { return false; }
    }
}

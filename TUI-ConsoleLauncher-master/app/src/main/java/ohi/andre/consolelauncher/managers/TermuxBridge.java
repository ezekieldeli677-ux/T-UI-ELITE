package ohi.andre.consolelauncher.managers;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import ohi.andre.consolelauncher.tuils.Tuils;

/** Executes shell commands through Termux: the T-UI screen remains in the foreground. */
public final class TermuxBridge {
    public static final String ACTION_RESULT = "ohi.andre.consolelauncher.TERMUX_RESULT";
    public static final String EXTRA_OUTPUT = "tui_termux_output";
    public static final String EXTRA_ERROR = "tui_termux_error";
    public static final String EXTRA_EXIT = "tui_termux_exit";
    private TermuxBridge() {}

    public static boolean isInstalled(Context context) {
        try { context.getPackageManager().getPackageInfo("com.termux", 0); return true; }
        catch (Exception e) { return false; }
    }

    public static String run(Context context, String command) {
        if (command == null || command.trim().isEmpty()) return "Usage: termux <command>";
        if (context instanceof Activity && EliteProfileGate.isGuest((Activity) context))
            return "Mode invité : l'accès au terminal Termux est désactivé.";
        if (!isInstalled(context)) return "Termux is not installed. Install Termux first.";
        try {
            int request = (int) (System.currentTimeMillis() & 0x0fffffff);
            Intent callback = new Intent(context, TermuxResultReceiver.class).setAction(ACTION_RESULT);
            PendingIntent result = PendingIntent.getBroadcast(context, request, callback,
                    PendingIntent.FLAG_UPDATE_CURRENT | (Build.VERSION.SDK_INT >= 31 ? PendingIntent.FLAG_MUTABLE : 0));
            Intent intent = new Intent("com.termux.RUN_COMMAND");
            intent.setComponent(new ComponentName("com.termux", "com.termux.app.RunCommandService"));
            intent.putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash");
            intent.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-lc", command});
            intent.putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home");
            intent.putExtra("com.termux.RUN_COMMAND_BACKGROUND", false);
            intent.putExtra("com.termux.RUN_COMMAND_PENDING_INTENT", result);
            context.startService(intent);
            return "[Termux] Command sent. Results will appear below when Termux returns them.";
        } catch (SecurityException e) {
            return "Termux denied the request. In Termux, enable: Settings → Allow external apps, then grant T-UI the RUN_COMMAND permission.";
        } catch (Exception e) {
            return "Unable to contact Termux: " + e.getMessage();
        }
    }
}

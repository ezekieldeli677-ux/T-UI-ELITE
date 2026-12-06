package ohi.andre.consolelauncher.commands.main.raw;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class mobile_data implements CommandAbstraction {
    private static boolean mobileDataEnabled = false;
    private static Context staticContext;

    public static void setContext(Context ctx) {
        staticContext = ctx;
    }

    @Override
    public String exec(ExecutePack pack) {
        ConnectivityManager cm = (ConnectivityManager) staticContext.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm == null) return "mobile_data: cannot get connectivity service";

        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null && activeNetwork.isConnected();

        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("on".equalsIgnoreCase(action)) {
                // Enable mobile data - require appropriate permissions
                return "mobile_data: enabling (requires system permission)";
            } else if ("off".equalsIgnoreCase(action)) {
                // Disable mobile data - require appropriate permissions
                return "mobile_data: disabling (requires system permission)";
            }
        }

        return "mobile_data: " + (isConnected ? "enabled" : "disabled");
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 3;
    }

    @Override
    public int helpRes() {
        return R.string.help_data;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "mobile_data: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: mobile_data [on|off]";
    }
}
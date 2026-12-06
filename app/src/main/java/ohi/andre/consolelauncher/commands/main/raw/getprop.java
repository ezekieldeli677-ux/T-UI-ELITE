package ohi.andre.consolelauncher.commands.main.raw;

import android.os.Build;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class getprop implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String key = pack.getString();
        if (key == null || key.isEmpty()) {
            // Return all prop-like info
            return "RODUCT: " + Build.PRODUCT + "\n"
                    + "MANUFACTURER: " + Build.MANUFACTURER + "\n"
                    + "MODEL: " + Build.MODEL + "\n"
                    + "FINGERPRINT: " + Build.FINGERPRINT + "\n"
                    + "SERIAL: " + Build.SERIAL;
        }
        // Try to read a specific prop
        // In a real implementation, we'd read /proc/property_service
        return "getprop: '" + key + "' not implemented (requires root/properties service)";
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 5;
    }

    @Override
    public int helpRes() {
        return R.string.help_getprop;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "getprop: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: getprop [key]";
    }
}
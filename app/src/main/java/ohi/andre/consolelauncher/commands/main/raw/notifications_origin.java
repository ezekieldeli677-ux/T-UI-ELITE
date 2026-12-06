package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class notifications_origin implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        // Show notification origin/package name
        if (pack.nArgs > 0) {
            // This would show details about a specific notification
            return "notifications_origin: showing origin for notification from " + pack.args[0];
        }
        return "notifications_origin: show origin of last notification";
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
        return R.string.help_notifications_origin;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "notifications_origin: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: notifications_origin [packageName]";
    }
}
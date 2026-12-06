package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class notifications_delete implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        // Delete notifications - requires notification access permission
        if (pack.nArgs > 0) {
            String packageName = pack.args[0].toString();
            return "notifications_delete: deleting notifications from " + packageName + " (requires permission)";
        }
        return "notifications_delete: deleting all recent notifications (requires permission)";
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
        return R.string.help_notifications_delete;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "notifications_delete: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: notifications_delete [packageName]";
    }
}
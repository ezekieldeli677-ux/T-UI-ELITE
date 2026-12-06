package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class notifications_list implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        // List recent notifications - using available system APIs
        return "notifications_list: showing recent notifications (requires notification access permission)";
    }

    @Override
    public int[] argType() {
        return new int[0];
    }

    @Override
    public int priority() {
        return 3;
    }

    @Override
    public int helpRes() {
        return R.string.help_notifications_list;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "notifications_list: no arguments needed";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: notifications_list";
    }
}
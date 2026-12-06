package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class notifications_filter implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        // Manage notification filters
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("list".equalsIgnoreCase(action)) {
                return "notifications_filter: listing filters (implementation requires notification access)";
            } else if ("add".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    return "notifications_filter: adding filter '" + pack.args[1] + "'";
                }
                return "notifications_filter: usage - add [filterName]";
            } else if ("rm".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    return "notifications_filter: removing filter '" + pack.args[1] + "'";
                }
                return "notifications_filter: usage - rm [filterName]";
            }
        }
        return "notifications_filter: usage - filter [list|add|rm]";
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
        return R.string.help_notifications_filter;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "notifications_filter: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: notifications_filter [list|add|rm]";
    }
}
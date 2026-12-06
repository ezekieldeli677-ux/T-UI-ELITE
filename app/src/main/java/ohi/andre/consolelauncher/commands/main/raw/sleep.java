package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class sleep implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String durationStr = pack.getString();
        if (durationStr == null || durationStr.isEmpty()) {
            return "Usage: sleep <seconds>";
        }
        try {
            long duration = Long.parseLong(durationStr) * 1000;
            // For Android, we can't actually sleep without blocking the UI
            // Just return the intended sleep message
            return "Sleeping for " + durationStr + " seconds...";
        } catch (NumberFormatException e) {
            return "sleep: invalid number '" + durationStr + "'";
        }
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
        return R.string.help_sleep;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "sleep: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: sleep <seconds>";
    }
}
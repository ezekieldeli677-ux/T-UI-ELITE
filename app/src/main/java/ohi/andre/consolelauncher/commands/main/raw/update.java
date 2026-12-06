package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class update implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("check".equalsIgnoreCase(action)) {
                // In a real implementation, this would check for updates
                return "update: checking for updates (network required)";
            } else if ("install".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String version = pack.args[1].toString();
                    return "update: installing version " + version + " (requires confirmation)";
                }
                return "update: usage - install [version]";
            }
        }
        return "update: available actions - check, install";
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 2;
    }

    @Override
    public int helpRes() {
        return R.string.help_update;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "update: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: update [check|install]";
    }
}
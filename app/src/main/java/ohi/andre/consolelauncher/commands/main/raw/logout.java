package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class logout implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        // End the current session
        return "logout: session ended. Restart T-UI to choose a profile.";
    }

    @Override
    public int[] argType() {
        return new int[0];
    }

    @Override
    public int priority() {
        return 2;
    }

    @Override
    public int helpRes() {
        return R.string.help_logout;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "logout: no arguments needed";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: logout";
    }
}
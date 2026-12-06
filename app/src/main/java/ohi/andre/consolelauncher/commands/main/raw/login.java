package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class login implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        // Check if admin is already created
        // In a real implementation, this would check the admin state
        if (pack.nArgs > 0) {
            String username = pack.args[0].toString();
            return "login: user '" + username + "' logged in (admin setup required first)";
        }
        return "login: usage - login [username]";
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
        return R.string.help_login;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "login: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: login [username]";
    }
}
package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class sudo implements CommandAbstraction {
    private static final String CORRECT_PASSWORD = "18062005ezo";
    private static final String ADMIN_NAME = "Arthemix";
    private static boolean isAdmin = false;

    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("-i".equalsIgnoreCase(action)) {
                if (isAdmin) {
                    return "sudo -i: admin mode active - " + ADMIN_NAME + "'s shell";
                }
                if (pack.nArgs > 1) {
                    String password = pack.args[1].toString();
                    if (CORRECT_PASSWORD.equals(password)) {
                        isAdmin = true;
                        return "sudo -i: admin mode active - " + ADMIN_NAME + "'s shell";
                    }
                }
                return "sudo -i: invalid password for " + ADMIN_NAME;
            } else if ("status".equalsIgnoreCase(action)) {
                return "sudo: admin status - " + (isAdmin ? "active" : "inactive");
            }
        }
        return "sudo: available actions - sudo -i [password]";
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
        return R.string.help_sudo;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "sudo: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: sudo -i [password]";
    }
}
package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class restore implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("from".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String backupName = pack.args[1].toString();
                    return "restore: restoring from backup '" + backupName + "' (requires confirmation)";
                }
                return "restore: usage - restore from [backupName]";
            } else if ("latest".equalsIgnoreCase(action)) {
                return "restore: restoring from latest backup (requires confirmation)";
            }
        }
        return "restore: available actions - from, latest";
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
        return R.string.help_restore;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "restore: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: restore [from|latest]";
    }
}
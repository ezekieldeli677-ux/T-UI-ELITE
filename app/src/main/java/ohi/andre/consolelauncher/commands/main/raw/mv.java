package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class mv implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String source = pack.getString();
        String destination = null;
        if (pack.nArgs > 1) {
            destination = pack.args[pack.nArgs - 1].toString();
        }
        if (source == null || source.isEmpty()) {
            return "Usage: mv <source> [<destination>]";
        }
        if (destination == null || destination.isEmpty()) {
            return "mv: missing destination file operand after '" + source + "'";
        }
        File srcFile = new File(source);
        if (!srcFile.exists()) {
            return "mv: cannot move '" + source + "': No such file or directory";
        }
        File destFile = new File(destination);
        if (srcFile.renameTo(destFile)) {
            return "Moved: " + source + " -> " + destination;
        } else {
            return "mv: failed to move '" + source + "' to '" + destination + "'";
        }
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT, CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 5;
    }

    @Override
    public int helpRes() {
        return R.string.help_mv;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "mv: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: mv <source> [<destination>]";
    }
}
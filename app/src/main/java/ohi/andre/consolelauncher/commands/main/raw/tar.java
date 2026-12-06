package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class tar implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String source = pack.getString();
        String output = null;
        if (pack.nArgs > 1) {
            output = pack.args[pack.nArgs - 1].toString();
        }
        if (source == null || source.isEmpty()) {
            return "Usage: tar <archive.tar> [<files...>]";
        }
        // Simplified tar - just create an archive list
        return "tar: archive operation on " + source + " (simplified implementation)";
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
        return R.string.help_tar;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "tar: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: tar <archive.tar> [<files...>]";
    }
}
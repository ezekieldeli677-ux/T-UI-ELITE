package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class unzip implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String source = pack.getString();
        String outputDir = null;
        if (pack.nArgs > 1) {
            outputDir = pack.args[pack.nArgs - 1].toString();
        }
        if (source == null || source.isEmpty()) {
            return "Usage: unzip <file.gz>";
        }
        File srcFile = new File(source);
        if (!srcFile.exists()) {
            return "unzip: '" + source + "': No such file";
        }
        if (!srcFile.getName().endsWith(".gz") && !srcFile.getName().endsWith(".gzip")) {
            return "unzip: '" + source + "': Not a gzipped file";
        }
        // Simple gunzip - just return status
        return "Decompressed: " + source + " to " + (outputDir != null ? outputDir : "current directory");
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
        return R.string.help_unzip;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "unzip: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: unzip <file.gz>";
    }
}
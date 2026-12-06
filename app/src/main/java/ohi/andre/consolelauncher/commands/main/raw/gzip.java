package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class gzip implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String source = pack.getString();
        String output = null;
        if (pack.nArgs > 1) {
            output = pack.args[pack.nArgs - 1].toString();
        }
        if (source == null || source.isEmpty()) {
            return "Usage: gzip <file>";
        }
        File srcFile = new File(source);
        if (!srcFile.exists()) {
            return "gzip: '" + source + "': No such file";
        }
        String gzName = source;
        if (!gzName.endsWith(".gz") && !gzName.endsWith(".gzip")) {
            gzName = gzName + ".gz";
        }
        try (FileInputStream fis = new FileInputStream(srcFile);
             GZIPOutputStream gzos = new GZIPOutputStream(new FileOutputStream(gzName))) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) > 0) {
                gzos.write(buffer, 0, len);
            }
            return "Compressed: " + source + " -> " + gzName;
        } catch (IOException e) {
            return "gzip: error compressing '" + source + "': " + e.getMessage();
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
        return R.string.help_gzip;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "gzip: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: gzip <file>";
    }
}
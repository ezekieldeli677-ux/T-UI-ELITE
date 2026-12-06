package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class cp implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String source = pack.getString();
        String destination = null;
        // Handle: cp <source> <destination>
        if (pack.nArgs > 1) {
            destination = pack.args[pack.nArgs - 1].toString();
        }
        if (source == null || source.isEmpty()) {
            return "Usage: cp <source> [<destination>]";
        }
        if (destination == null || destination.isEmpty()) {
            // Copy to current directory with same name
            File srcFile = new File(source);
            if (!srcFile.exists()) {
                return "cp: cannot stat '" + source + "': No such file or directory";
            }
            String destName = srcFile.getName();
            destination = System.getProperty("user.dir") + File.separator + destName;
        }
        File srcFile = new File(source);
        if (!srcFile.exists()) {
            return "cp: cannot stat '" + source + "': No such file or directory";
        }
        try (FileReader fr = new FileReader(srcFile); FileWriter fw = new FileWriter(destination)) {
            char[] buffer = new char[1024];
            int read;
            while ((read = fr.read(buffer)) != -1) {
                fw.write(buffer, 0, read);
            }
            return "Copied: " + source + " -> " + destination;
        } catch (IOException e) {
            return "cp: error copying '" + source + "': " + e.getMessage();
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
        return R.string.help_cp;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "cp: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: cp <source> [<destination>]";
    }
}
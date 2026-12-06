package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class awk implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            return "Usage: awk 'pattern { action }' [file]";
        }
        String pattern = null;
        if (pack.nArgs > 1) {
            pattern = pack.args[pack.nArgs - 1].toString();
        }
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                // Simple awk: print lines matching pattern
                if (pattern != null && line.contains(pattern)) {
                    sb.append(line).append("\n");
                }
            }
            return sb.toString();
        } catch (IOException e) {
            return "awk: " + path + ": No such file or directory";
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
        return R.string.help_awk;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "awk: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: awk 'pattern { action }' [file]";
    }
}
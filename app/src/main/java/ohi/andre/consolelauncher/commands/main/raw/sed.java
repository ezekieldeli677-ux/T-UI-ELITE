package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class sed implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            return "Usage: sed [options] [file]";
        }
        String replacement = null;
        if (pack.nArgs > 1) {
            replacement = pack.args[pack.nArgs - 1].toString();
        }
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                // Simple substitution: replace first occurrence
                if (replacement != null && !replacement.isEmpty()) {
                    int idx = line.indexOf(replacement);
                    if (idx >= 0) {
                        line = line.substring(0, idx) + line.substring(idx + replacement.length()).replaceFirst(replacement, "");
                    }
                }
                sb.append(line).append("\n");
            }
            return sb.toString();
        } catch (IOException e) {
            return "sed: " + path + ": No such file or directory";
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
        return R.string.help_sed;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "sed: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: sed [options] [file]";
    }
}
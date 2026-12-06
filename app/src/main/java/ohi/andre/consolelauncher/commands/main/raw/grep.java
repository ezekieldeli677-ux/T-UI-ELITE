package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class grep implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String pattern = pack.getString();
        if (pattern == null || pattern.isEmpty()) {
            return "Usage: grep <pattern> [file...]";
        }
        String path = null;
        if (pack.nArgs > 1) {
            path = pack.args[pack.nArgs - 1].toString();
        }
        StringBuilder sb = new StringBuilder();
        try {
            if (path == null || path.isEmpty()) {
                // Read from stdin - not fully implemented, return usage
                return "grep: standard input not supported";
            } else {
                BufferedReader br = new BufferedReader(new FileReader(path));
                String line;
                int lineNum = 0;
                while ((line = br.readLine()) != null) {
                    lineNum++;
                    if (line.contains(pattern)) {
                        sb.append(lineNum).append(":").append(line).append("\n");
                    }
                }
                br.close();
            }
        } catch (IOException e) {
            return "grep: " + path + ": No such file or directory";
        }
        return sb.toString();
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
        return R.string.help_grep;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "grep: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: grep <pattern> [file...]";
    }
}
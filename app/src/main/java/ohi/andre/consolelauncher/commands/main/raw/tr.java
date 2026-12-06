package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class tr implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            return "Usage: tr [set1 [set2]]";
        }
        String set1 = null;
        String set2 = null;
        if (pack.nArgs > 1) {
            set1 = pack.args[pack.nArgs - 2].toString();
        }
        if (pack.nArgs > 2) {
            set2 = pack.args[pack.nArgs - 1].toString();
        }
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                String result = line;
                // Replace set1 characters with set2
                if (set1 != null && set2 != null) {
                    for (int i = 0; i < line.length(); i++) {
                        char c = line.charAt(i);
                        int idx = set1.indexOf(c);
                        if (idx >= 0) {
                            result = result.substring(0, i) + set2.charAt(idx) + result.substring(i + 1);
                        }
                    }
                }
                sb.append(result).append("\n");
            }
            return sb.toString();
        } catch (IOException e) {
            return "tr: " + path + ": No such file or directory";
        }
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT, CommandAbstraction.PLAIN_TEXT, CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 5;
    }

    @Override
    public int helpRes() {
        return R.string.help_tr;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "tr: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: tr [set1 [set2]]";
    }
}
package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class diff implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty() || pack.nArgs < 2) {
            return "Usage: diff file1 file2";
        }
        String file1 = path;
        String file2 = pack.args[pack.nArgs - 1].toString();
        try (BufferedReader br1 = new BufferedReader(new FileReader(file1));
             BufferedReader br2 = new BufferedReader(new FileReader(file2))) {
            String line1, line2;
            int lineNum = 0;
            StringBuilder sb = new StringBuilder();
            while (true) {
                line1 = br1.readLine();
                line2 = br2.readLine();
                if (line1 == null && line2 == null) break;
                lineNum++;
                if (line1 == null) {
                    sb.append("< ").append(line2).append("\n");
                } else if (line2 == null) {
                    sb.append("> ").append(line1).append("\n");
                } else if (!line1.equals(line2)) {
                    sb.append(lineNum + ": ").append(line1).append(" <\n").append(lineNum + ": ").append(line2).append(" >\n");
                }
            }
            return sb.toString();
        } catch (IOException e) {
            return "diff: error reading files";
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
        return R.string.help_diff;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "diff: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: diff file1 file2";
    }
}
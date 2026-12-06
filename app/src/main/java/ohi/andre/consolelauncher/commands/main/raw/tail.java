package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class tail implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        int nLines = 10;
        if (pack.nArgs > 1) {
            try {
                nLines = Integer.parseInt(pack.args[pack.nArgs - 1].toString());
            } catch (NumberFormatException e) {
                return "Usage: tail [-n] [file]";
            }
        }
        if (path == null || path.isEmpty()) {
            return "Usage: tail [-n] [file]";
        }
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String[] lines = new String[0];
            String line;
            while ((line = br.readLine()) != null) {
                java.lang.System.arraycopy(lines, 0, lines, 1, lines.length);
                lines[0] = line;
            }
            for (int i = lines.length - nLines; i < lines.length; i++) {
                if (i >= 0) {
                    sb.append(lines[i]).append("\n");
                }
            }
        } catch (IOException e) {
            return "tail: " + path + ": No such file or directory";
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
        return R.string.help_tail;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "tail: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: tail [-n] [file]";
    }
}
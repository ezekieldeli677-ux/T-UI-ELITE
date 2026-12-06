package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class head implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        int nLines = 10;
        if (pack.nArgs > 1) {
            try {
                nLines = Integer.parseInt(pack.args[pack.nArgs - 1].toString());
            } catch (NumberFormatException e) {
                return "Usage: head [-n] [file]";
            }
        }
        if (path == null || path.isEmpty()) {
            return "Usage: head [-n] [file]";
        }
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            for (int i = 0; i < nLines && (line = br.readLine()) != null; i++) {
                sb.append(line).append("\n");
            }
        } catch (IOException e) {
            return "head: " + path + ": No such file or directory";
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
        return R.string.help_head;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "head: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: head [-n] [file]";
    }
}
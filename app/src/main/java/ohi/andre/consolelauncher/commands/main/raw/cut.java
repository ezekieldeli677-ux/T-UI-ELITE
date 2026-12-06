package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class cut implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        int field = 1;
        char delimiter = '\t';
        if (pack.nArgs > 1) {
            try {
                field = Integer.parseInt(pack.args[pack.nArgs - 1].toString());
            } catch (NumberFormatException e) {
                return "Usage: cut -d delimiter -f field [file]";
            }
        }
        if (pack.nArgs > 2) {
            delimiter = pack.args[pack.nArgs - 2].toString().charAt(0);
        }
        if (path == null || path.isEmpty()) {
            return "Usage: cut -d delimiter -f field [file]";
        }
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(String.valueOf(delimiter));
                if (field <= parts.length) {
                    sb.append(parts[field - 1]).append("\n");
                }
            }
            return sb.toString();
        } catch (IOException e) {
            return "cut: " + path + ": No such file or directory";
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
        return R.string.help_cut;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "cut: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: cut -d delimiter -f field [file]";
    }
}
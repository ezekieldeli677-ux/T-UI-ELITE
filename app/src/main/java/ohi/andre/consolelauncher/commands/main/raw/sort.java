package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class sort implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            return "Usage: sort [file]";
        }
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            ArrayList<String> lines = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
            Collections.sort(lines);
            StringBuilder sb = new StringBuilder();
            for (String l : lines) {
                sb.append(l).append("\n");
            }
            return sb.toString();
        } catch (IOException e) {
            return "sort: " + path + ": No such file or directory";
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
        return R.string.help_sort;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "sort: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: sort [file]";
    }
}
package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class wc implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            return "Usage: wc [file...]";
        }
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            int lines = 0, words = 0, chars = 0;
            String line;
            while ((line = br.readLine()) != null) {
                lines++;
                String[] w = line.split("\\s+");
                words += w.length;
                chars += line.length();
            }
            return " " + lines + " " + words + " " + chars + " " + path;
        } catch (IOException e) {
            return "wc: " + path + ": No such file or directory";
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
        return R.string.help_wc;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "wc: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: wc [file...]";
    }
}
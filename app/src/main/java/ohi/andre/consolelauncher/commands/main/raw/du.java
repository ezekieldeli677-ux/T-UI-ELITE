package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class du implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            path = System.getProperty("user.dir");
        }
        long size = computeDirectorySize(new File(path));
        return size + "K    " + path;
    }

    private long computeDirectorySize(File dir) {
        long size = 0;
        File[] files = dir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isDirectory()) {
                    size += computeDirectorySize(f);
                } else {
                    size += f.length();
                }
            }
        }
        return size;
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
        return R.string.help_du;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "du: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: du [path]";
    }
}
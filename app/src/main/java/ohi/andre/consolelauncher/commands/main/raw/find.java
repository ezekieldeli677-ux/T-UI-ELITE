package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class find implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        String pattern = null;
        if (pack.nArgs > 1) {
            pattern = pack.args[pack.nArgs - 1].toString();
        }
        if (path == null || path.isEmpty()) {
            return "Usage: find <path> [<pattern>]";
        }
        File dir = new File(path);
        if (!dir.exists()) {
            return "find: '" + path + "': No such file or directory";
        }
        StringBuilder sb = new StringBuilder();
        searchDirectory(dir, pattern, sb);
        return sb.toString();
    }

    private void searchDirectory(File file, String pattern, StringBuilder sb) {
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            if (files != null) {
                for (File f : files) {
                    searchDirectory(f, pattern, sb);
                }
            }
        } else {
            if (pattern == null || file.getName().contains(pattern)) {
                sb.append(file.getAbsolutePath()).append("\n");
            }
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
        return R.string.help_find;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "find: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: find <path> [<pattern>]";
    }
}
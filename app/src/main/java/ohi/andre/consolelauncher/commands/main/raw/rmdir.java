package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class rmdir implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            return "Usage: rmdir <directory>";
        }
        File dir = new File(path);
        if (dir.exists()) {
            if (dir.isDirectory()) {
                if (dir.listFiles() == null || dir.listFiles().length == 0) {
                    if (dir.delete()) {
                        return "Directory removed: " + path;
                    } else {
                        return "rmdir: failed to remove directory: " + path;
                    }
                } else {
                    return "rmdir: directory not empty: " + path;
                }
            } else {
                return "rmdir: " + path + ": Not a directory";
            }
        } else {
            return "rmdir: " + path + ": No such file or directory";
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
        return R.string.help_rmdir;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "rmdir: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: rmdir <directory>";
    }
}
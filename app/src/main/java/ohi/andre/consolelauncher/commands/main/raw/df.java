package ohi.andre.consolelauncher.commands.main.raw;

import android.os.Environment;
import android.os.StatFs;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class df implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            path = Environment.getDataDirectory().getAbsolutePath();
        }
        StatFs statFs = new StatFs(path);
        long blockSize = statFs.getBlockSizeLong();
        long totalBlocks = statFs.getBlockCountLong();
        long availableBlocks = statFs.getAvailableBlocksLong();
        long total = totalBlocks * blockSize / 1024L / 1024L;
        long available = availableBlocks * blockSize / 1024L / 1024L;
        return "Filesystem     1K-blocks    Used Available Use% Mounted on\n" + path + " " + total + " " + (total - available) + " " + available + " 100% " + path;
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
        return R.string.help_df;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "df: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: df [path]";
    }
}
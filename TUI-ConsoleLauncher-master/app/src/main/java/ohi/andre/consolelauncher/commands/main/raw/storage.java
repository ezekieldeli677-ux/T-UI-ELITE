package ohi.andre.consolelauncher.commands.main.raw;

import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

/** Read-only storage overview for locations visible to this app. */
public class storage implements CommandAbstraction {
    private String describe(String label, File path) {
        StatFs s = new StatFs(path.getAbsolutePath());
        long total = s.getTotalBytes() / 1073741824L;
        long free = s.getAvailableBytes() / 1073741824L;
        return label + ": " + free + " GB free / " + total + " GB total";
    }
    @Override public String exec(ExecutePack pack) {
        StringBuilder b = new StringBuilder(describe("APP DATA", Environment.getDataDirectory()));
        File external = pack.context.getExternalFilesDir(null);
        if (external != null) b.append("\n").append(describe("APP EXTERNAL", external));
        b.append("\nSHARED STORAGE: access depends on Android permissions and selected folders.");
        return b.toString();
    }
    @Override public int[] argType() { return new int[0]; }
    @Override public int priority() { return 2; }
    @Override public int helpRes() { return R.string.help_elite_storage; }
    @Override public String onArgNotFound(ExecutePack p, int i) { return null; }
    @Override public String onNotArgEnough(ExecutePack p, int n) { return p.context.getString(helpRes()); }
}

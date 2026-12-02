package ohi.andre.consolelauncher.commands.main.raw;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

/** Read-only Android device information. Works without root. */
public class sysinfo implements CommandAbstraction {
    @Override public String exec(ExecutePack pack) {
        Context c = pack.context;
        ActivityManager.MemoryInfo memory = new ActivityManager.MemoryInfo();
        ActivityManager am = (ActivityManager) c.getSystemService(Context.ACTIVITY_SERVICE);
        if (am != null) am.getMemoryInfo(memory);
        File data = Environment.getDataDirectory();
        StatFs fs = new StatFs(data.getAbsolutePath());
        long total = fs.getTotalBytes();
        long free = fs.getAvailableBytes();
        return "DEVICE: " + Build.MANUFACTURER + " " + Build.MODEL + "\n"
                + "ANDROID: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\n"
                + "BUILD: " + Build.DISPLAY + "\n"
                + "ARCH: " + Build.SUPPORTED_ABIS[0] + "\n"
                + "RAM AVAILABLE: " + (memory.availMem / 1048576L) + " MB / " + (memory.totalMem / 1048576L) + " MB\n"
                + "STORAGE AVAILABLE: " + (free / 1073741824L) + " GB / " + (total / 1073741824L) + " GB";
    }
    @Override public int[] argType() { return new int[0]; }
    @Override public int priority() { return 2; }
    @Override public int helpRes() { return R.string.help_elite_sysinfo; }
    @Override public String onArgNotFound(ExecutePack p, int i) { return null; }
    @Override public String onNotArgEnough(ExecutePack p, int n) { return p.context.getString(helpRes()); }
}

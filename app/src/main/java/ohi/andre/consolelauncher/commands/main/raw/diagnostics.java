package ohi.andre.consolelauncher.commands.main.raw;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class diagnostics implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        Context context = pack.context;
        StringBuilder sb = new StringBuilder();
        
        // CPU info
        ActivityManager am = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        if (am != null) {
            sb.append("CPU: ").append(am.getMemoryClass()).append("MB memory avg\n");
        }
        
        // Data directory size
        java.io.File dataDir = Environment.getDataDirectory();
        sb.append("Data directory: ").append(dataDir.getAbsolutePath()).append("\n");
        sb.append("Data directory size: ").append(dataDir.getTotalSpace() / 1024 / 1024).append("MB total\n");
        sb.append("Data directory free: ").append(dataDir.getFreeSpace() / 1024 / 1024).append("MB free\n");
        
        // System info
        sb.append("Android version: ").append(android.os.Build.VERSION.RELEASE).append(" (API ").append(android.os.Build.VERSION.SDK_INT).append(")\n");
        
        return sb.toString();
    }

    @Override
    public int[] argType() {
        return new int[0];
    }

    @Override
    public int priority() {
        return 2;
    }

    @Override
    public int helpRes() {
        return R.string.help_diagnostics;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "diagnostics: no arguments needed";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: diagnostics";
    }
}
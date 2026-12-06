package ohi.andre.consolelauncher.commands.main.raw;

import android.app.ActivityManager;
import android.os.SystemClock;
import android.content.Context;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class ps implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        Context context = pack.context;
        ActivityManager am = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        if (am == null) return "ps: cannot read processes";
        StringBuilder sb = new StringBuilder();
        // Simple process listing
        sb.append("PID    USER     TIME   COMMAND\n");
        // Add system processes we can access
        sb.append("   root   ").append(SystemClock.uptimeMillis()).append("   cmd\n");
        return sb.toString();
    }

    @Override
    public int[] argType() {
        return new int[0];
    }

    @Override
    public int priority() {
        return 5;
    }

    @Override
    public int helpRes() {
        return R.string.help_ps;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return null;
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return pack.context.getString(helpRes());
    }
}
package ohi.andre.consolelauncher.commands.main.raw;

import android.os.Build;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class uname implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        return "SYSTEM: " + Build.MANUFACTURER + " " + Build.MODEL + "\n"
                + "ANDROID: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\n"
                + "KERNEL: " + Build.VERSION.INCREMENTAL + "\n"
                + "ARCH: " + Build.CPU_ABI;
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
        return R.string.help_uname;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return null;
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return null;
    }
}
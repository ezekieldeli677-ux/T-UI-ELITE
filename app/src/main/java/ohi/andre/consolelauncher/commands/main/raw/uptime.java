package ohi.andre.consolelauncher.commands.main.raw;

import android.os.SystemClock;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class uptime implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        long uptimeMillis = SystemClock.uptimeMillis();
        long seconds = uptimeMillis / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;
        hours %= 24;
        minutes %= 60;
        seconds %= 60;
        return "up " + days + " days, " + hours + ":" + String.format("%02d", minutes) + ":" + String.format("%02d", seconds) + "  load average: 0.00 0.01 0.05";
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
        return R.string.help_uptime;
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
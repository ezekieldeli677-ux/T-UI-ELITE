package ohi.andre.consolelauncher.commands.main.raw;

import android.os.Process;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class kill implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String pidStr = pack.getString();
        if (pidStr == null || pidStr.isEmpty()) {
            return "Usage: kill <pid>";
        }
        try {
            int pid = Integer.parseInt(pidStr);
            Process.killProcess(pid);
            return "Process " + pidStr + " killed";
        } catch (NumberFormatException e) {
            return "kill: invalid PID '" + pidStr + "'";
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
        return R.string.help_kill;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "kill: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: kill <pid>";
    }
}
package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

/** Lists the additive T-UI ELITE commands shipped in this build. */
public class updates implements CommandAbstraction {
    @Override public String exec(ExecutePack pack) {
        return "T-UI ELITE — ADDITIVE COMMANDS\n"
                + "sysinfo  - Android device, RAM and storage overview\n"
                + "battery  - battery level, state and temperature\n"
                + "storage  - app-visible storage overview\n"
                + "termux   - open Termux when installed\n"
                + "updates  - show this feature list\n\n"
                + "Original T-UI commands are preserved. Use 'help' to list all commands.";
    }
    @Override public int[] argType() { return new int[0]; }
    @Override public int priority() { return 2; }
    @Override public int helpRes() { return R.string.help_elite_updates; }
    @Override public String onArgNotFound(ExecutePack p, int i) { return null; }
    @Override public String onNotArgEnough(ExecutePack p, int n) { return p.context.getString(helpRes()); }
}

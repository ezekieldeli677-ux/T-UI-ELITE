package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;
import ohi.andre.consolelauncher.managers.TermuxBridge;

/** Runs a command through Termux without opening the Termux activity. */
public class termux implements CommandAbstraction {
    @Override public String exec(ExecutePack pack) { return TermuxBridge.run(pack.context, pack.getString()); }
    @Override public int[] argType() { return new int[]{PLAIN_TEXT}; }
    @Override public int priority() { return 20; }
    @Override public int helpRes() { return R.string.help_elite_termux; }
    @Override public String onArgNotFound(ExecutePack p, int i) { return null; }
    @Override public String onNotArgEnough(ExecutePack p, int n) { return "Usage: termux <any Termux command>"; }
}

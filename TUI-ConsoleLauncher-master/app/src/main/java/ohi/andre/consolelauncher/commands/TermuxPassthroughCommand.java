package ohi.andre.consolelauncher.commands;

import ohi.andre.consolelauncher.managers.TermuxBridge;

/** Unknown T-UI commands are offered to Termux, preserving native T-UI commands' priority. */
public class TermuxPassthroughCommand implements CommandAbstraction {
    @Override public String exec(ExecutePack pack) { return TermuxBridge.run(pack.context, pack.getString()); }
    @Override public int[] argType() { return new int[]{PLAIN_TEXT}; }
    @Override public int priority() { return -100; }
    @Override public int helpRes() { return 0; }
    @Override public String onArgNotFound(ExecutePack p, int i) { return null; }
    @Override public String onNotArgEnough(ExecutePack p, int n) { return "Unknown command. Try help."; }
}

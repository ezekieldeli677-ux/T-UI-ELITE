package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class echo implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String text = pack.getString();
        if (text == null) return "";
        // Handle escape sequences: \n, \t, \\ 
        String result = text.replace("\\n", "\n").replace("\\t", "\t").replace("\\\\", "\\");
        return result;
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
        return R.string.help_echo;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "echo: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: echo [string]";
    }
}
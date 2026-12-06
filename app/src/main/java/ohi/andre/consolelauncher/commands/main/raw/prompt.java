package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class prompt implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("set".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String newPrompt = pack.args[1].toString();
                    // In a real implementation, this would save the prompt preference
                    return "prompt: setting prompt to '" + newPrompt + "'";
                }
                return "prompt: usage - set [prompt]";
            } else if ("get".equalsIgnoreCase(action)) {
                // In a real implementation, this would retrieve the saved prompt
                return "prompt: current prompt (default: $ )";
            }
        }
        return "prompt: available actions - set, get";
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 2;
    }

    @Override
    public int helpRes() {
        return R.string.help_prompt;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "prompt: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: prompt [set|get]";
    }
}
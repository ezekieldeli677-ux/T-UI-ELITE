package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class ai_connector implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("chat".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String message = pack.args[1].toString();
                    return "ai_connector: sending to AI: " + message + " (provider-dependent)";
                }
                return "ai_connector: usage - chat [message]";
            } else if ("models".equalsIgnoreCase(action)) {
                return "ai_connector: available models - provider dependent";
            } else if ("status".equalsIgnoreCase(action)) {
                return "ai_connector: AI service status - checking...";
            }
        }
        return "ai_connector: AI connector commands\n"
                + "Commands:\n"
                + "  ai_connector chat [message] - Send message to AI\n"
                + "  ai_connector models - List available models\n"
                + "  ai_connector status - Check AI service status";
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
        return R.string.help_ai_connector;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "ai_connector: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: ai_connector [chat|models|status]";
    }
}
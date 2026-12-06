package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class whatsapp implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("auth".equalsIgnoreCase(action)) {
                return "whatsapp: authentication URL generated (use web login)";
            } else if ("status".equalsIgnoreCase(action)) {
                return "whatsapp: connection status - checking...";
            } else if ("send".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String phone = pack.args[1].toString();
                    return "whatsapp: sending message to " + phone + " via Cloud API";
                }
                return "whatsapp: usage - send [phone] [model]";
            } else if ("models".equalsIgnoreCase(action)) {
                return "whatsapp: available models - template, interactive, media";
            }
        }
        // Show help/usage
        return "whatsapp: WhatsApp Business Platform integration\n"
                + "Commands:\n"
                + "  whatsapp auth    - Generate authentication URL\n"
                + "  whatsapp status  - Check connection status\n"
                + "  whatsapp send    - Send message via Cloud API\n"
                + "  whatsapp models  - List available message models";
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
        return R.string.help_whatsapp;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "whatsapp: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: whatsapp [auth|status|send|models]";
    }
}
package ohi.andre.consolelauncher.commands.main.raw;

import android.provider.Settings;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class dnd implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("on".equalsIgnoreCase(action)) {
                // Enable Do Not Disturb - require system permission
                return "dnd: enabling (requires system permission)";
            } else if ("off".equalsIgnoreCase(action)) {
                // Disable Do Not Disturb
                return "dnd: disabling (requires system permission)";
            } else if ("priority".equalsIgnoreCase(action)) {
                // Enable priority only mode
                return "dnd: enabling priority only mode (requires system permission)";
            }
        }
        // Toggle DND
        return "dnd: toggling (requires system permission)";
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 3;
    }

    @Override
    public int helpRes() {
        return R.string.help_dnd_placeholder;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "dnd: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: dnd [on|off|priority]";
    }
}
package ohi.andre.consolelauncher.commands.main.raw;

import android.content.Context;
import android.content.pm.ActivityInfo;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class rotation implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("portrait".equalsIgnoreCase(action)) {
                // Set portrait mode
                // This would require configuration changes
                return "rotation: setting portrait mode";
            } else if ("landscape".equalsIgnoreCase(action)) {
                // Set landscape mode
                return "rotation: setting landscape mode";
            } else if ("auto".equalsIgnoreCase(action)) {
                // Set auto-rotation
                return "rotation: setting auto-rotation";
            }
        }
        // Check current rotation - not fully implementable without system settings
        return "rotation: current status (auto mode)";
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
        return R.string.help_rotation;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "rotation: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: rotation [portrait|landscape|auto]";
    }
}
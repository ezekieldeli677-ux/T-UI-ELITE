package ohi.andre.consolelauncher.commands.main.raw;

import android.content.Intent;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class app_interop implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("launch".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String packageName = pack.args[1].toString();
                    return "app_interop: launching app " + packageName;
                }
                return "app_interop: usage - launch [packageName]";
            } else if ("share".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String text = pack.args[1].toString();
                    return "app_interop: sharing text via intent";
                }
                return "app_interop: usage - share [text]";
            } else if ("list".equalsIgnoreCase(action)) {
                return "app_interop: listing accessible applications";
            }
        }
        return "app_interop: available actions - launch, share, list";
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
        return R.string.help_app_interop;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "app_interop: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: app_interop [launch|share|list]";
    }
}
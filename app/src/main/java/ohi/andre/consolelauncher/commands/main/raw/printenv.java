package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class printenv implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String key = pack.getString();
        if (key == null || key.isEmpty()) {
            // Return environment variables we can access
            return "ANDROID_DATA: " + android.os.Environment.getDataDirectory() + "\n"
                    + "EXTERNAL_STORAGE: " + android.os.Environment.getExternalStorageDirectory();
        }
        String value = System.getenv(key);
        if (value != null) {
            return key + "=" + value;
        }
        return "printenv: '" + key + "' not set";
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
        return R.string.help_printenv;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "printenv: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: printenv [key]";
    }
}
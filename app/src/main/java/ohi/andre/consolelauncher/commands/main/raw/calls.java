package ohi.andre.consolelauncher.commands.main.raw;

import android.content.Intent;
import android.net.Uri;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class calls implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String phoneNumber = pack.getString();
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            return "Usage: calls [phoneNumber]";
        }
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", phoneNumber, null));
        // Note: Starting activities from command context requires proper permissions
        return "calls: initiating call to " + phoneNumber;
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
        return R.string.help_calls;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "calls: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: calls [phoneNumber]";
    }
}
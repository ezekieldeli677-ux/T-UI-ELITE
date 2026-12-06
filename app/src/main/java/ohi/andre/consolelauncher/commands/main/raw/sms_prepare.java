package ohi.andre.consolelauncher.commands.main.raw;

import android.content.Intent;
import android.net.Uri;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class sms_prepare implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String phoneNumber = pack.getString();
        String message = null;
        if (pack.nArgs > 1) {
            message = pack.args[1].toString();
        }
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            return "Usage: sms_prepare [phoneNumber] [message]";
        }
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.fromParts("smsto", phoneNumber, null));
        if (message != null) {
            intent.putExtra("sms_body", message);
        }
        // Note: Starting activities from command context requires proper permissions
        return "sms_prepare: preparing SMS to " + phoneNumber;
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT, CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 3;
    }

    @Override
    public int helpRes() {
        return R.string.help_sms_prepare;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "sms_prepare: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: sms_prepare [phoneNumber] [message]";
    }
}
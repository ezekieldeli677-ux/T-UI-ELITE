package ohi.andre.consolelauncher.commands.main.raw;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class date implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String format = pack.getString();
        Date now = new Date();
        if (format != null && !format.isEmpty() && !format.equals("%c")) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.getDefault());
                return sdf.format(now);
            } catch (Exception e) {
                return "date: invalid format";
            }
        }
        SimpleDateFormat sdf = new SimpleDateFormat("%c", Locale.getDefault());
        return sdf.format(now);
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
        return R.string.help_date;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return null;
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return pack.context.getString(helpRes());
    }
}
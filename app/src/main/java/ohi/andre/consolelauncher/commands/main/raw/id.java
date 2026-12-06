package ohi.andre.consolelauncher.commands.main.raw;

import android.content.Context;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class id implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        Context context = pack.context;
        StringBuilder sb = new StringBuilder();
        sb.append("uid=unknown");
        return sb.toString();
    }

    @Override
    public int[] argType() {
        return new int[0];
    }

    @Override
    public int priority() {
        return 5;
    }

    @Override
    public int helpRes() {
        return R.string.help_id;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return null;
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return null;
    }
}
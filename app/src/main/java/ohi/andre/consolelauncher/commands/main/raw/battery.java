package ohi.andre.consolelauncher.commands.main.raw;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

/** Read-only battery diagnostics. */
public class battery implements CommandAbstraction {
    @Override public String exec(ExecutePack pack) {
        Intent i = pack.context.getApplicationContext().registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        if (i == null) return "Battery information is unavailable.";
        int level = i.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int scale = i.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
        int pct = (level >= 0 && scale > 0) ? Math.round(level * 100f / scale) : -1;
        int status = i.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
        int temp = i.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1);
        int plugged = i.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0);
        String state = status == BatteryManager.BATTERY_STATUS_CHARGING ? "charging" :
                status == BatteryManager.BATTERY_STATUS_FULL ? "full" :
                status == BatteryManager.BATTERY_STATUS_DISCHARGING ? "discharging" : "unknown";
        return "LEVEL: " + pct + "%\nSTATE: " + state + "\nTEMPERATURE: " + (temp >= 0 ? (temp / 10f) + " °C" : "unknown")
                + "\nPOWER SOURCE: " + (plugged == 0 ? "battery" : "external power");
    }
    @Override public int[] argType() { return new int[0]; }
    @Override public int priority() { return 2; }
    @Override public int helpRes() { return R.string.help_elite_battery; }
    @Override public String onArgNotFound(ExecutePack p, int i) { return null; }
    @Override public String onNotArgEnough(ExecutePack p, int n) { return p.context.getString(helpRes()); }
}

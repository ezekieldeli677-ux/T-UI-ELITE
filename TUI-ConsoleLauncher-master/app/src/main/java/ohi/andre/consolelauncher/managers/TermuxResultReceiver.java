package ohi.andre.consolelauncher.managers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import ohi.andre.consolelauncher.tuils.Tuils;

public class TermuxResultReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        String out = intent.getStringExtra(TermuxBridge.EXTRA_OUTPUT);
        String err = intent.getStringExtra(TermuxBridge.EXTRA_ERROR);
        int code = intent.getIntExtra(TermuxBridge.EXTRA_EXIT, -1);
        // Termux plugin versions may use the documented stdout/stderr/exitCode keys.
        if (out == null) out = intent.getStringExtra("stdout");
        if (err == null) err = intent.getStringExtra("stderr");
        if (code < 0) code = intent.getIntExtra("exitCode", -1);
        if (out != null && !out.isEmpty()) Tuils.sendOutput(context, out);
        if (err != null && !err.isEmpty()) Tuils.sendOutput(Color.RED, context, err);
        Tuils.sendOutput(context, "[Termux] exit code: " + code);
    }
}

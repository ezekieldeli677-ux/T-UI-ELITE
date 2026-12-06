package ohi.andre.consolelauncher.commands.main.raw;

import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;
import ohi.andre.consolelauncher.managers.ContactManager;

public class contact_groups implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        // List all contact groups
        // This would interact with the ContactManager
        return "Contact groups: (implementation requires ContactManager access)";
    }

    @Override
    public int[] argType() {
        return new int[0];
    }

    @Override
    public int priority() {
        return 3;
    }

    @Override
    public int helpRes() {
        return R.string.help_contact_groups;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "contact_groups: no arguments needed";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: contact_groups";
    }
}
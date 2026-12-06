package ohi.andre.consolelauncher.commands.main.raw;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.List;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;
import ohi.andre.consolelauncher.commands.main.MainPack;
import ohi.andre.consolelauncher.managers.ContactManager;
import ohi.andre.consolelauncher.tuils.Tuils;

public class contact implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String name = pack.getString();
        if (name == null || name.isEmpty()) {
            return "Usage: contact [name]";
        }
        String[] about = ((MainPack) pack).contacts.about(name);
        if (about == null) return "Contact not found: " + name;

        StringBuilder builder = new StringBuilder();
        builder.append("Name: ").append(about[0]).append("\n");
        builder.append("Numbers: ").append(about[1]).append("\n");
        builder.append("ID: ").append(about[2]).append("\n");
        builder.append("Times contacted: ").append(about[3]).append("\n");
        return builder.toString();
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
        return R.string.help_contact;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "contact: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: contact [name]";
    }
}
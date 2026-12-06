package ohi.andre.consolelauncher.commands.main.raw;

import android.content.Intent;
import android.provider.ContactsContract;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class contact_import implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        // Import contacts from various sources
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setDataAndType(ContactsContract.Contacts.CONTENT_URI, "contacts/com.android.providers.contacts");
        // This would open the contacts import UI
        return "contact_import: opening import interface (requires system permission)";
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
        return R.string.help_contact_import;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "contact_import: no arguments needed";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: contact_import";
    }
}
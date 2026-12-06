package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class plugin implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("list".equalsIgnoreCase(action)) {
                return "plugin: listing installed plugins (implementation pending)";
            } else if ("load".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String pluginName = pack.args[1].toString();
                    return "plugin: loading '" + pluginName + "' (implementation pending)";
                }
                return "plugin: usage - load [pluginName]";
            } else if ("unload".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String pluginName = pack.args[1].toString();
                    return "plugin: unloading '" + pluginName + "' (implementation pending)";
                }
                return "plugin: usage - unload [pluginName]";
            }
        }
        return "plugin: available actions - load, unlist, unload";
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 2;
    }

    @Override
    public int helpRes() {
        return R.string.help_plugin;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "plugin: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: plugin [load|unload]";
    }
}
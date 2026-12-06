package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class cursor implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("style".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String style = pack.args[1].toString();
                    // In a real implementation, this would save the cursor style
                    return "cursor: setting style to '" + style + "'";
                }
                return "cursor: usage - style [block|underline|beam]";
            } else if ("color".equalsIgnoreCase(action)) {
                if (pack.nArgs > 1) {
                    String color = pack.args[1].toString();
                    // In a real implementation, this would save the cursor color
                    return "cursor: setting color to '" + color + "'";
                }
                return "cursor: usage - color [#RRGGBB]";
            }
        }
        return "cursor: available actions - style, color";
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
        return R.string.help_cursor;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "cursor: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: cursor [style|color]";
    }
}
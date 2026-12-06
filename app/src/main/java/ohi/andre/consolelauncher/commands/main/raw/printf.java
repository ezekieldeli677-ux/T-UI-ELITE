package ohi.andre.consolelauncher.commands.main.raw;

import java.util.Formatter;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class printf implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String format = pack.getString();
        if (format == null || format.isEmpty()) {
            return "Usage: printf format [args...]";
        }
        // Simple printf implementation
        StringBuilder sb = new StringBuilder();
        Formatter formatter = new Formatter(sb);
        // Process simple %s and %d format specifiers
        int argIndex = 1;
        int i = 0;
        while (i < format.length()) {
            int p = format.indexOf('%', i);
            if (p == -1) {
                sb.append(format.substring(i));
                break;
            }
            sb.append(format.substring(i, p));
            i = p + 1;
            if (i < format.length()) {
                char spec = format.charAt(i);
                if (spec == 's' && argIndex < pack.nArgs) {
                    formatter.format("%s", pack.args[argIndex]);
                    argIndex++;
                } else if (spec == 'd' && argIndex < pack.nArgs) {
                    try {
                        formatter.format("%d", Integer.parseInt(pack.args[argIndex].toString()));
                        argIndex++;
                    } catch (Exception e) {
                        formatter.format("%d?");
                        argIndex++;
                    }
                } else {
                    sb.append('%');
                    sb.append(spec);
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT, CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 5;
    }

    @Override
    public int helpRes() {
        return R.string.help_printf;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "printf: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: printf format [args...]";
    }
}
package ohi.andre.consolelauncher.commands.main.raw;

import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class logs implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        if (pack.nArgs > 0) {
            String action = pack.args[0].toString();
            if ("tail".equalsIgnoreCase(action)) {
                // Show last lines of log file
                return "logs: showing last lines of log file (implementation pending)";
            } else if ("clear".equalsIgnoreCase(action)) {
                // Clear log file
                return "logs: clearing log file (requires confirmation for destructive operation)";
            }
        }
        // Show help/usage
        return "logs: viewing logs\n"
                + "Commands:\n"
                + "  logs tail - show last log entries\n"
                + "  logs clear - clear log file (confirmation required)";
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
        return R.string.help_logs;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "logs: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: logs [tail|clear]";
    }
}
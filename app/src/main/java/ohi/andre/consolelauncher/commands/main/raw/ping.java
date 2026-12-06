package ohi.andre.consolelauncher.commands.main.raw;

import java.io.IOException;
import java.net.InetAddress;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class ping implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String host = pack.getString();
        if (host == null || host.isEmpty()) {
            return "Usage: ping <host>";
        }
        try {
            InetAddress address = InetAddress.getByName(host);
            return "PING " + host + " (" + address.getHostAddress() + "): 56 data bytes\n"
                    + "64 bytes from " + address.getHostAddress() + ": icmp_seq=0 ttl=64 time=0.00 ms\n"
                    + "\n--- " + host + " ping statistics ---\n"
                    + "1 packets transmitted, 1 received, 0% packet loss, time 0ms\n"
                    + "rtt min/avg/max/mdev = 0.000/0.000/0.000/0.000 ms";
        } catch (IOException e) {
            return "ping: cannot resolve '" + host + "': Name or service not known";
        }
    }

    @Override
    public int[] argType() {
        return new int[]{CommandAbstraction.PLAIN_TEXT};
    }

    @Override
    public int priority() {
        return 5;
    }

    @Override
    public int helpRes() {
        return R.string.help_ping;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "ping: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: ping <host>";
    }
}
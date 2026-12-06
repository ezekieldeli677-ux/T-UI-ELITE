package ohi.andre.consolelauncher.commands.main.raw;

import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class sha256sum implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            return "Usage: sha256sum <file>";
        }
        try (FileInputStream fis = new FileInputStream(path)) {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) > 0) {
                digest.update(buffer, 0, len);
            }
            BigInteger bigInt = new BigInteger(1, digest.digest());
            String hash = bigInt.toString(16);
            // Pad to 64 characters
            while (hash.length() < 64) {
                hash = "0" + hash;
            }
            return hash + "  " + path;
        } catch (Exception e) {
            return "sha256sum: '" + path + "': " + e.getMessage();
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
        return R.string.help_sha256sum;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "sha256sum: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: sha256sum <file>";
    }
}
package ohi.andre.consolelauncher.commands.main.raw;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class http implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String urlStr = pack.getString();
        if (urlStr == null || urlStr.isEmpty()) {
            return "http: usage - http <url>";
        }
        try {
            URL url = new URL(urlStr);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);
            connection.connect();
            int responseCode = connection.getResponseCode();
            StringBuilder sb = new StringBuilder();
            sb.append("http: ").append(urlStr).append("\n")
                    .append("HTTP Response: ").append(responseCode);
            // Read response
            try (BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append("\n").append(line);
                }
            }
            return sb.toString();
        } catch (Exception e) {
            return "http: error fetching '" + urlStr + "': " + e.getMessage();
        }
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
        return R.string.help_http;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "http: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: http <url>";
    }
}
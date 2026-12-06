package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import java.io.FileWriter;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class touch implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            return "touch: missing argument";
        }
        
        File file = new File(path);
        
        // Si le fichier existe déjà, ne pas le remplacer mais retourner un message
        if (file.exists()) {
            return "touch: file already exists: " + path;
        }
        
        // Essayer de créer le fichier
        try {
            FileWriter writer = new FileWriter(file);
            writer.write("");
            writer.close();
            return "File created: " + path;
        } catch (Exception e) {
            // Essayer dans le dossier interne de l'app
            String appDir = getAppWritableDir();
            if (appDir != null) {
                File appFile = new File(appDir, /* filename from path */ "newfile.txt");
                try {
                    FileWriter writer = new FileWriter(appFile);
                    writer.write("");
                    writer.close();
                    return "File created in app storage: " + appDir;
                } catch (Exception ex) {
                    // ignore
                }
            }
            return "touch: cannot create file: " + path;
        }
    }
    
    /** Retourne un dossier writable dans le stockage de l'app */
    private String getAppWritableDir() {
        try {
            String[] paths = {
                "/data/data/ohi.andre.consolelauncher/files/",
                "/data/user/0/files/"
            };
            for (String p : paths) {
                File f = new File(p);
                if (f.exists() && f.canWrite()) return p;
            }
        } catch (Exception e) {
            // ignore
        }
        return null;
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
        return R.string.help_touch;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "touch: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: touch [filename]";
    }
}
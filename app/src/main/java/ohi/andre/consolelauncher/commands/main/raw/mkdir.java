package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class mkdir implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            return "mkdir: missing argument";
        }
        
        // Si le répertoire existe déjà
        if (new File(path).exists()) {
            return "mkdir: cannot create directory: " + path + " (already exists)";
        }
        
        // Essayer de créer le répertoire
        File dir = new File(path);
        if (dir.mkdirs()) {
            return "Directory created: " + path;
        }
        
        // Si échec, essayer le dossier interne de l'app
        String appDir = getAppWritableDir();
        if (appDir != null) {
            File appDirFile = new File(appDir);
            if (appDirFile.mkdirs()) {
                return "Directory created in app storage: " + appDir;
            }
        }
        
        return "mkdir: cannot create directory: " + path;
    }
    
    /** Retourne un dossier writable dans le stockage de l'app */
    private String getAppWritableDir() {
        try {
            // Essayer plusieurs emplacements
            String[] paths = {
                "/data/data/ohi.andre.consolelauncher/files/",
                "/data/user/0/files/"
            };
            for (String p : paths) {
                File f = new File(p);
                if (f.exists() && f.canWrite()) {
                    return p;
                }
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
        return R.string.help_mkdir;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "mkdir: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: mkdir [directory]";
    }
}
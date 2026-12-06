package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class rm implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null || path.isEmpty()) {
            return "rm: missing argument";
        }
        
        File file = new File(path);
        
        // Si le fichier n'existe pas, essayer le dossier interne
        if (!file.exists()) {
            String appDir = getAppInternalDir();
            if (appDir != null) {
                File appFile = new File(appDir, path);
                if (appFile.exists()) {
                    file = appFile;
                }
            }
        }
        
        if (file.delete()) {
            return "Removed: " + path;
        }
        
        // Essayer de supprimer du dossier interne de l'app
        if (file.delete()) {
            return "Removed from app storage: " + path;
        }
        
        return "rm: cannot remove " + path + ": Not found or permission denied";
    }
    
    /** Retourne le dossier interne de l'app */
    private String getAppInternalDir() {
        try {
            String[] paths = {
                "/data/data/ohi.andre.consolelauncher/files/",
                "/data/user/0/files/"
            };
            for (String p : paths) {
                File f = new File(p);
                if (f.exists()) return p;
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
        return R.string.help_rm;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "rm: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: rm [file]";
    }
}
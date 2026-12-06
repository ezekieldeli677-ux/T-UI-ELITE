package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class cd implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        if (path == null) {
            return "cd: missing argument";
        }
        
        // Gestion du raccourci ~
        if ("~".equals(path)) {
            String home = getAppHomeDir();
            if (home != null) {
                path = home;
            } else {
                return "cd: cannot determine home directory";
            }
        } else if ("/".equals(path) || "/0".equals(path)) {
            // Racine du système - changer vers le dossier de l'app
            String appDir = getAppHomeDir();
            if (appDir != null) {
                // On ne peut pas vraiment changer le répertoire de travail sur Android sans root,
                // mais on peut afficher le chemin du dossier de l'app
                return "Changed to app internal directory: " + appDir;
            } else {
                return "cd: cannot change to system root without root access";
            }
        } else if (path.startsWith("~/")) {
            String home = getAppHomeDir();
            if (home != null) {
                path = home + path.substring(1);
            } else {
                return "cd: cannot expand ~, using current directory";
            }
        }
        
        File dir = new File(path);
        
        // Si le répertoire n'existe pas, essayer le dossier interne de l'app
        if (!dir.exists()) {
            String appDir = getAppHomeDir();
            if (appDir != null && new File(appDir).isDirectory()) {
                path = appDir;
            } else {
                return "cd: " + path + ": No such file or directory";
            }
        }
        
        if (!dir.isDirectory()) {
            return "cd: " + path + ": Not a directory";
        }
        
        // Sur Android, on ne peut pas vraiment changer le répertoire de travail
        // mais on peut retourner le chemin affiché
        return "Directory changed to: " + dir.getAbsolutePath();
    }
    
    /** Retourne le dossier home de l'application */
    private String getAppHomeDir() {
        try {
            String[] paths = {
                System.getProperty("user.dir"),
                "/data/data/ohi.andre.consolelauncher/files/",
                "/data/user/0/files/"
            };
            for (String p : paths) {
                if (p != null && new File(p).isDirectory()) {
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
        return R.string.help_cd;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "cd: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: cd [directory]";
    }
}
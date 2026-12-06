package ohi.andre.consolelauncher.commands.main.raw;

import java.io.File;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;

public class ls implements CommandAbstraction {
    @Override
    public String exec(ExecutePack pack) {
        String path = pack.getString();
        
        // Aucun chemin = dossier courant
        if (path == null || path.isEmpty()) {
            path = System.getProperty("user.dir");
        }
        // Gestion de la racine / ou /0 sans root
        else if ("/".equals(path) || "/0".equals(path)) {
            return "Racine du système\n" +
                   "-> Dossier interne de l'application : /data/data/ohi.andre.consolelauncher/files/\n" +
                   " (Accès racine limité sans root, utilisation du stockage de l'app)";
        }
        
        File dir = new File(path);
        if (!dir.exists()) {
            return "Aucun répertoire trouvé: " + path;
        }
        if (!dir.isDirectory()) {
            return "Ce n'est pas un répertoire: " + path;
        }
        File[] files = dir.listFiles();
        if (files == null) return "Impossible de lire le répertoire: " + path;
        StringBuilder sb = new StringBuilder();
        for (File file : files) {
            sb.append(file.getName());
            if (file.isDirectory()) sb.append("/");
            sb.append("\n");
        }
        return sb.toString();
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
        return R.string.help_ls;
    }

    @Override
    public String onArgNotFound(ExecutePack pack, int indexNotFound) {
        return "ls: missing argument";
    }

    @Override
    public String onNotArgEnough(ExecutePack pack, int nArgs) {
        return "Usage: ls [path]";
    }
}
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CreerFichier {
    public static void main(String[] args) {

        String chemin = "newfile.txt";
        File f = new File(chemin);

        try {
            if (f.createNewFile()) {
                System.out.println("Fichier créé avec succès (" + f.getAbsolutePath() + ")");
            } else {
                System.out.println("Le fichier existe déjà. Ajout d'une phrase.");

                try (FileWriter fw = new FileWriter(f, true)) {
                    fw.write(System.lineSeparator() + "Phrase ajoutée automatiquement.");
                }
            }
        } catch (IOException e) {
            System.out.println("Erreur I/O: " + e.getMessage());
        }
    }
}
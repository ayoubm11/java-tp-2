import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class CopierFichier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Chemin du fichier source: ");
        String source = sc.nextLine();
        System.out.print("Chemin du fichier destination: ");
        String dest = sc.nextLine();

        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(dest)) {

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
            System.out.println("Copie terminée avec succès.");
        } catch (IOException e) {
            System.out.println("Erreur pendant la copie: " + e.getMessage());
        }
    }
}

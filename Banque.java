import java.util.ArrayList;
import java.util.List;

public class Banque {
    private final List<CompteBancaire> comptes = new ArrayList<>();
    private int compteur = 0;

    // Génération automatique 
    private synchronized String genererNumero() {
        compteur++;
        return String.format("C%03d", compteur);
    }

    public synchronized CompteBancaire ajouterCompte(String titulaire, double soldeInitial)
            throws MontantInvalideException {
        String num = genererNumero();
        CompteBancaire c = new CompteBancaire(num, titulaire, soldeInitial);
        comptes.add(c);
        return c;
    }

    public synchronized CompteBancaire trouverCompte(String numeroCompte) throws CompteNonTrouveException {
        if (numeroCompte == null || numeroCompte.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro de compte ne peut pas être vide.");
        }
        for (CompteBancaire c : comptes) {
            if (c.getNumeroCompte().equalsIgnoreCase(numeroCompte.trim())) {
                return c;
            }
        }
        throw new CompteNonTrouveException("Compte introuvable: " + numeroCompte);
    }

    public synchronized List<CompteBancaire> getTousLesComptes() {
        return new ArrayList<>(comptes);
    }

    public void afficherTousLesComptes() {
        if (comptes.isEmpty()) {
            System.out.println("Aucun compte enregistré.");
            return;
        }
        System.out.println("Liste des comptes :");
        for (CompteBancaire c : comptes) {
            System.out.println(c);
        }
    }
}

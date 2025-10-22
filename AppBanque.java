import java.util.Scanner;

public class AppBanque {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Banque banque = new Banque();

    public static void main(String[] args) {
        boolean quitter = false;
        while (!quitter) {
            afficherMenu();
            System.out.print("Choix: ");
            String choixStr = scanner.nextLine();
            try {
                int choix = Integer.parseInt(choixStr);
                switch (choix) {
                    case 1 -> ajouterCompte();
                    case 2 -> deposer();
                    case 3 -> retirer();
                    case 4 -> transferer();
                    case 5 -> rechercherCompte();
                    case 6 -> banque.afficherTousLesComptes();
                    case 7 -> {
                        System.out.println("Au revoir.");
                        quitter = true;
                    }
                    default -> System.out.println("Choix invalide.");
                }
            } catch (NumberFormatException nfe) {
                System.out.println("Le choix doit être un nombre entier (ex: 1).");
            } catch (Exception e) {
                // Capture les exceptions non prévues pour afficher un message lisible
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    private static void afficherMenu() {
        System.out.println("\n=== Menu Banque ===");
        System.out.println("1. Ajouter un compte");
        System.out.println("2. Déposer de l'argent");
        System.out.println("3. Retirer de l'argent");
        System.out.println("4. Transférer de l'argent");
        System.out.println("5. Rechercher un compte");
        System.out.println("6. Afficher tous les comptes");
        System.out.println("7. Quitter");
    }

    private static void ajouterCompte() {
        try {
            System.out.print("Nom du titulaire: ");
            String titulaire = scanner.nextLine();
            if (titulaire == null || titulaire.trim().isEmpty()) {
                System.out.println("Le nom du titulaire ne peut pas être vide.");
                return;
            }
            System.out.print("Solde initial: ");
            String soldeStr = scanner.nextLine();
            double solde = Double.parseDouble(soldeStr);
            CompteBancaire c = banque.ajouterCompte(titulaire, solde);
            System.out.println("Compte créé: " + c.getNumeroCompte());
        } catch (NumberFormatException nfe) {
            System.out.println("Le solde doit être un nombre valide (ex. : 200.50).");
        } catch (MontantInvalideException mie) {
            System.out.println("Erreur montant: " + mie.getMessage());
        } catch (IllegalArgumentException iae) {
            System.out.println("Erreur: " + iae.getMessage());
        }
    }

    private static void deposer() {
        try {
            System.out.print("Numéro de compte: ");
            String num = scanner.nextLine();
            CompteBancaire c = banque.trouverCompte(num);
            System.out.print("Montant à déposer: ");
            double m = Double.parseDouble(scanner.nextLine());
            c.deposer(m);
            System.out.println("Dépôt effectué. Nouveau solde: " + c.getSolde());
        } catch (CompteNonTrouveException e) {
            System.out.println("Erreur: " + e.getMessage());
        } catch (NumberFormatException nfe) {
            System.out.println("Le montant doit être un nombre valide (ex. : 200.50).");
        } catch (MontantInvalideException mie) {
            System.out.println("Erreur montant: " + mie.getMessage());
        }
    }

    private static void retirer() {
        try {
            System.out.print("Numéro de compte: ");
            String num = scanner.nextLine();
            CompteBancaire c = banque.trouverCompte(num);
            System.out.print("Montant à retirer: ");
            double m = Double.parseDouble(scanner.nextLine());
            c.retirer(m);
            System.out.println("Retrait effectué. Nouveau solde: " + c.getSolde());
        } catch (CompteNonTrouveException e) {
            System.out.println("Erreur: " + e.getMessage());
        } catch (NumberFormatException nfe) {
            System.out.println("Le montant doit être un nombre valide (ex. : 200.50).");
        } catch (MontantInvalideException | SoldeInsuffisantException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    private static void transferer() {
        try {
            System.out.print("Numéro compte source: ");
            String src = scanner.nextLine();
            System.out.print("Numéro compte destinataire: ");
            String dest = scanner.nextLine();
            CompteBancaire cSource = banque.trouverCompte(src);
            CompteBancaire cDest = banque.trouverCompte(dest);
            System.out.print("Montant à transférer: ");
            double m = Double.parseDouble(scanner.nextLine());
            cSource.transferer(m, cDest);
            System.out.println("Transfert effectué.");
            System.out.println("Solde source: " + cSource.getSolde());
            System.out.println("Solde destinataire: " + cDest.getSolde());
        } catch (CompteNonTrouveException e) {
            System.out.println("Erreur: " + e.getMessage());
        } catch (NumberFormatException nfe) {
            System.out.println("Le montant doit être un nombre valide (ex. : 200.50).");
        } catch (MontantInvalideException | SoldeInsuffisantException | IllegalArgumentException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    private static void rechercherCompte() {
        try {
            System.out.print("Numéro de compte: ");
            String num = scanner.nextLine();
            CompteBancaire c = banque.trouverCompte(num);
            System.out.println("Compte trouvé: " + c);
        } catch (CompteNonTrouveException e) {
            System.out.println("Erreur: " + e.getMessage());
        } catch (IllegalArgumentException iae) {
            System.out.println("Erreur: " + iae.getMessage());
        }
    }
}

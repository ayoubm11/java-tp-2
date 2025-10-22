import java.text.DecimalFormat;

public class CompteBancaire {
    private final String numeroCompte;
    private final String titulaire;
    private double solde;

    public CompteBancaire(String numeroCompte, String titulaire, double soldeInitial)
            throws MontantInvalideException {
        if (titulaire == null || titulaire.trim().isEmpty()) {
            throw new IllegalArgumentException("Le titulaire ne peut pas être vide.");
        }
        if (soldeInitial < 0) {
            throw new MontantInvalideException("Le solde initial doit être >= 0.");
        }
        this.numeroCompte = numeroCompte;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
    }

    public synchronized void deposer(double montant) throws MontantInvalideException {
        if (montant <= 0) {
            throw new MontantInvalideException("Le montant de dépôt doit être > 0.");
        }
        solde += montant;
    }

    public synchronized void retirer(double montant) throws MontantInvalideException, SoldeInsuffisantException {
        if (montant <= 0) {
            throw new MontantInvalideException("Le montant de retrait doit être > 0.");
        }
        if (montant > solde) {
            throw new SoldeInsuffisantException("Solde insuffisant pour ce retrait.");
        }
        solde -= montant;
    }

    public synchronized void transferer(double montant, CompteBancaire destinataire)
            throws MontantInvalideException, SoldeInsuffisantException {
        if (destinataire == null) {
            throw new IllegalArgumentException("Le compte destinataire ne peut pas être null.");
        }
        if (montant <= 0) {
            throw new MontantInvalideException("Le montant de transfert doit être > 0.");
        }
        if (montant > solde) {
            throw new SoldeInsuffisantException("Solde insuffisant pour ce transfert.");
        }
        // retrait puis dépôt (simplement)
        this.solde -= montant;
        try {
            destinataire.deposer(montant);
        } catch (MontantInvalideException e) {
            // Théoriquement impossible car montant > 0 testé, mais on restaure si erreur
            this.solde += montant;
            throw new RuntimeException("Erreur durant le dépôt sur le compte destinataire.", e);
        }
    }

    public double getSolde() {
        return solde;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#0.00");
        return String.format("Compte %s | Titulaire: %s | Solde: %s",
                numeroCompte, titulaire, df.format(solde));
    }
}

package tp7_abstract;

public class ProprieteProfessionnelle extends Propriete {
    private int nbEmployes;
    private boolean estEtatique;

    public ProprieteProfessionnelle(int id, Personne responsable, String adresse, double surface, int nbEmployes, boolean estEtatique) {
        super(id, responsable, adresse, surface);
        this.nbEmployes = nbEmployes;
        this.estEtatique = estEtatique;
    }

    public double calculImpot() {
        if (estEtatique) return 0;
        return (100 * (surface / 100)) + (30 * nbEmployes);
    }

    public String toString() {
        return "Propriété Professionnelle → " + super.toString() +
               ", Nb Employés: " + nbEmployes +
               ", Est étatique: " + estEtatique +
               ", Impôt: " + calculImpot() + " DT";
    }
}

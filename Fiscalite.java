package tp7_abstract;

public class Fiscalite {
    public static void main(String[] args) {

        Personne p1 = new Personne(123, "Ben Ali", "Ahmed");
        Personne p2 = new Personne(456, "Trabelsi", "Sami");
        Personne p3 = new Personne(789, "Jlassi", "Ines");


        Lotissement lot = new Lotissement(10);


        lot.ajouter(new ProprietePrivee(1, p1, "Corniche", 350, 4));
        lot.ajouter(new Villa(2, p2, "Dar Chaabane", 400, 6, true));
        Appartement a = new Appartement(3, p2, "Hammamet", 1200, 8, 3);
        lot.ajouter(a);
        lot.ajouter(new ProprieteProfessionnelle(4, p3, "Korba", 1000, 50, true));
        lot.ajouter(new ProprieteProfessionnelle(5, p1, "Bir Bouragba", 2500, 400, false));

        System.out.println("\n=== Liste des propriétés ===");
        lot.afficherProprietes();

        System.out.println("\nNombre global de pièces : " + lot.getNbPieces());

        ProprietePrivee minProp = null;
        double minImpot = Double.MAX_VALUE;

        for (int i = 0; i < lot.nombre; i++) {
            if (lot.tabProp[i] instanceof ProprietePrivee) {
                double imp = lot.tabProp[i].calculImpot();
                if (imp < minImpot) {
                    minImpot = imp;
                    minProp = (ProprietePrivee) lot.tabProp[i];
                }
            }
        }

        if (minProp != null) {
            System.out.println("\nPropriété privée avec le moins d’impôts :");
            System.out.println("Responsable : " + minProp.getResponsable());
            System.out.println("Montant des impôts : " + minImpot + " DT");
        }

        lot.supprimer(a);

        System.out.println("\n=== Liste après suppression de l’appartement de Hammamet ===");
        lot.afficherProprietes();
    }
}


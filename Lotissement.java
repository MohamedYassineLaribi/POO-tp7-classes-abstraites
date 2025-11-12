package tp7_abstract;

public class Lotissement implements GestionPropriete {
    protected Propriete[] tabProp;
    protected int nombre;
    protected int capacite;

    public Lotissement(int capacite) {
        this.capacite = capacite;
        this.tabProp = new Propriete[capacite];
        this.nombre = 0;
    }

    public boolean ajouter(Propriete p) {
        if (nombre < capacite) {
            tabProp[nombre++] = p;
            return true;
        }
        return false;
    }

    public boolean supprimer(Propriete p) {
        for (int i = 0; i < nombre; i++) {
            if (tabProp[i].equals(p)) {
                for (int j = i; j < nombre - 1; j++) {
                    tabProp[j] = tabProp[j + 1];
                }
                tabProp[--nombre] = null;
                return true;
            }
        }
        return false;
    }

    public void afficherProprietes() {
        for (int i = 0; i < nombre; i++) {
        	System.out.println("\n");
            System.out.println(tabProp[i]);
        }
    }

    public Propriete getProprieteByIndex(int i) {
        if (i >= 0 && i < nombre)
            return tabProp[i];
        return null;
    }

    public int getNbPieces() {
        int total = 0;
        for (int i = 0; i < nombre; i++) {
            if (tabProp[i] instanceof ProprietePrivee) {
                total += ((ProprietePrivee) tabProp[i]).getNbPieces();
            }
        }
        return total;
    }
}

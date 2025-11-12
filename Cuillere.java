package tp7;

public class Cuillere extends Ustensile {
	public double longeur;
	public Cuillere(int i, double d) {
		super(i);
		longeur=d;
	}
	public double calculervaleur() {
		if(2025-super.annee<50) {
			return 0;
		}
		return (2025-super.annee-50)*1;
	}

}

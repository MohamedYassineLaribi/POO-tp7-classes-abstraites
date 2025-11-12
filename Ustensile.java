package tp7;

abstract class Ustensile {
	protected int annee;
	public Ustensile(int i) {
		annee=i;
	}
	public double calculervaleur() {
		if(2025-annee<50) {
			return 0;
		}
		return (2025-annee-50)*1;
	}

	

}

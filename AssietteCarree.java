package tp7;

public class AssietteCarree extends Assiette {
	public double cote;

	public AssietteCarree(int i, double d) {
		super(i);
		cote=d;
	}
	public double calculersurface() {
		return cote*cote;
	}
	public double calculervaleur() {

		return 5*super.calculervaleur();
	}
	
}

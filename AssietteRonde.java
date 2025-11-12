package tp7;

public class AssietteRonde extends Assiette {
	public AssietteRonde(int i) {
		super(i);
	}

	public double rayon;

	public AssietteRonde(int i, double d) {
		super(i);
		rayon=d;
	}
	public double calculersurface() {
		return rayon*rayon*3.14;
		
	}


}

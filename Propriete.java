package tp7_abstract;

public abstract class Propriete {
    protected int id;
    protected Personne responsable;
    protected String adresse;
    protected double surface;

    public Propriete(int id, Personne responsable, String adresse, double surface) {
        this.id = id;
        this.responsable = responsable;
        this.adresse = adresse;
        this.surface = surface;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Personne getResponsable() { return responsable; }
    public void setResponsable(Personne responsable) { this.responsable = responsable; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public double getSurface() { return surface; }
    public void setSurface(double surface) { this.surface = surface; }

    public abstract double calculImpot();

    public String toString() {
        return "ID: " + id + ", Adresse: " + adresse + ", Surface: " + surface + " m², Responsable: [" + responsable + "]";
    }


    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Propriete)) return false;
        Propriete p = (Propriete) obj;
        return this.id == p.id;
    }
}


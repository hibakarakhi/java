package personne;

public class Personnel extends Personne {
	   
	    protected String adresse;
	    protected float salaire;

	    
	    public Personnel() {
	        super();
	        this.adresse = "";
	        this.salaire = 0;
	    }

	   
	    public Personnel(String nom, byte age, String adresse, float salaire) {
	        super(nom, age);
	        this.adresse = adresse;
	        this.salaire = salaire;
	    }

	   
	    public Personnel(Personnel p) {
	        super(p.nom, p.age);
	        this.adresse = p.adresse;
	        this.salaire = p.salaire;
	    }

	   
	    public void setPersonnel(String nom, byte age, String adresse, float salaire) {
	        super.setPersonne(nom, age);
	        this.adresse = adresse;
	        this.salaire = salaire;
	    }

	    
	    public String getAdresse() {
	        return adresse;
	    }

	    public float getSalaire() {
	        return salaire;
	    }

	    
	    public String toString() {
	        return super.toString() + ", Adresse: " + adresse + ", Salaire: " + salaire;
	    }
	}




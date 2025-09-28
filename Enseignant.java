package personne;

public class Enseignant extends Personnel {
   
    private String matiereEnseignant;

    
    public Enseignant() {
        super();
        this.matiereEnseignant = "";
    }

   
    public Enseignant(String nom, byte age, String adresse, float salaire, String matiere) {
        super(nom, age, adresse, salaire);
        this.matiereEnseignant = matiere;
    }

   
    public Enseignant(Enseignant e) {
        super(e.nom, e.age, e.adresse, e.salaire);
        this.matiereEnseignant = e.matiereEnseignant;
    }

    
    public void setEnseignant(String nom, byte age, String adresse, float salaire, String matiere) {
        super.setPersonnel(nom, age, adresse, salaire);
        this.matiereEnseignant = matiere;
    }

   
    public String getMatiereEnseignant() {
        return matiereEnseignant;
    }

   
    public String toString() {
        return super.toString() + ", Matière: " + matiereEnseignant;
    }
}

package personne;

public class TestPersonnel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		    Personne p1 = new Personne("Ali", (byte) 25);
	        Personnel pers1 = new Personnel("Sara", (byte) 30, "Casablanca", 8500);
	        Enseignant ens1 = new Enseignant("Youssef", (byte) 40, "Rabat", 12000, "Mathématiques");

	       
	        Personne[] tableau = new Personne[3];
	        tableau[0] = p1;
	        tableau[1] = pers1;
	        tableau[2] = ens1;

	       
	        for (int i = 0; i < tableau.length; i++) {
	            System.out.println(tableau[i].toString());
	        }

	}}

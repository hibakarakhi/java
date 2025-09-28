package src;

import java.awt.Graphics;

public class ObjetGraphique {
	protected int X, Y , largeur, hauteur;
	  public ObjetGraphique() {
	        
	        this.X = 0;
	        this.Y=0;
	        this.largeur=0;
	        this.hauteur=0;
	    }
	  public ObjetGraphique(int X,int Y, int largeur ,int hauteur ) {
	        
	        this.X = X;
	        this.Y=Y;
	        this.largeur=largeur;
	        this.hauteur=hauteur;
	    }
	 
	  public ObjetGraphique(ObjetGraphique Og ) {
	        
	        this.X = Og.X;
	        this.Y=Og.Y;
	        this.largeur=Og.largeur;
	        this.hauteur=Og.hauteur;
	    }
	  public int getHauteur() {
		  return hauteur; 
		  }
	    public int getLargeur() {
	    	return largeur; 
	    	}
	    public int getX() {
	    	return X; 
	    	}
	    public int getY() { 
	    	return Y; 
	    	}
	    public void setObjetGraphique(int x, int y, int largeur, int hauteur) {
	        this.X = x;
	        this.Y = y;
	        this.largeur = largeur;
	        this.hauteur = hauteur;
	    }

	    public void setTaille(int largeur, int hauteur) {
	        this.largeur = largeur;
	        this.hauteur = hauteur;
	    }

	    public void setPosition(int x, int y) {
	        this.X = Y;
	        this.Y = y;
	    }

	    public void deplacer(int dx, int dy) {
	        this.X += dx;
	        this.Y+= dy;
	    }
		public void tracer(Graphics g) {
			// TODO Auto-generated method stub
			
		}
	    
}

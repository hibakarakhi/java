package src;

import java.awt.Graphics;

public class Rectangle extends ObjetGraphique {
   
    public Rectangle() {
        super();
    }

 
    public Rectangle(int X, int Y, int largeur, int hauteur, String couleur) {
        super(X, Y, largeur, hauteur);
       
    }

  
    public Rectangle(Rectangle r) {
        super(r);
    }

    // Méthode tracer
    @Override
    public void tracer(Graphics g) {
        g.drawRect(X, Y, largeur, hauteur); 
    }
}

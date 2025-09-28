package src;

import java.awt.Graphics;

public class bouton extends Rectangle {
    private String text;

    public bouton() {
        super();
        this.text = "";
    }


    public bouton(int x, int y, int largeur, int hauteur, String text) {
        super(x, y, largeur, hauteur, "");  
        this.text = text;
    }

  
    public bouton(bouton b) {
        super(b.getX(), b.getY(), b.getLargeur(), b.getHauteur(), "");
        this.text = b.getText();
    }

    public void setText(String text) { this.text = text; }
    public String getText() { return text; }

    @Override
    public void tracer(Graphics g) {
        g.drawRect(X, Y, largeur, hauteur);
        g.drawString(text, X + 5, Y + hauteur / 2);
    }
}

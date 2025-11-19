
class Rectangle extends Forme{
    private double largeur;
    private double hauteur;

    public Rectangle(double largeur, double hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    public double getLargeur() {
        return largeur;
    }

    public void setLargeur(double largeur) {
        largeur = largeur;
    }

    public double getHauteur() {
        return hauteur;
    }

    public void setHauteur(double hauteur) {
       this.hauteur = hauteur;
    }
@Override
    public double calculateArea() {
        double area = largeur*hauteur;
        return area;
    }



    @Override
    public String toString(){

        return largeur + " " + hauteur;
    }
}





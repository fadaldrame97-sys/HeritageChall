class Cercle extends Forme{

    private double Rayon;

    public Cercle(double rayon) {
        Rayon=rayon;
    }
    @Override
    public double calculateArea() {
        double area = Math.PI*Rayon*Rayon;
        return area;
    }

    public double getRayon() {
        return Rayon;
    }

    public void setRayon(double rayon) {
        Rayon = rayon;
    }
    @Override
    public String toString() {
        return "Cercle{" + "Rayon=" + Rayon + '}';
    }
}

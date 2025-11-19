ArrayList<Forme> formes= new ArrayList<>();

void main() {

  Rectangle rectangle=new Rectangle(32,50);
  Cercle cercle=new Cercle(25);

  formes.add(rectangle);
  formes.add(cercle);
  for (Forme forme : formes) {
      System.out.println(forme.calculateArea());
  }
}

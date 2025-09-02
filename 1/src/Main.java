public class Main {
    public static void main(String[] args) {
        Circle c = new Circle("blue", true, 7);
        Square q = new Square(null, false, 5);
        Rectangle r = new Rectangle("black", true, 3, 6);
        Shape s = new Shape("verde", true);
        r.setFilled(false);
        showInfo(c);
        showInfo(q);
        showInfo(r);
        showInfo(s);
        
    }
    // Metodo poliformico
    public static void showInfo(Shape shape) {
        System.out.println(shape.toString());
    }
}

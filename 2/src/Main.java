public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new RectangularPrism("Prisma Retangular", 2, 3, 4);
        shapes[1] = new Sphere("Esfera", 5);
        shapes[2] = new Cylinder("Cilindro", 2, 3);
        for (Shape shape : shapes) {
            System.out.println(shape);
            System.out.println("Area: " + shape.area());
        }
    }
}

public class Sphere extends Shape {
    private double radius;

    public Sphere(String shapeName, double radius) {
        super(shapeName);
        this.radius = radius;
    }

    public double area() {
        return 4 * Math.PI * Math.pow(radius, 2);
    }

    public String toString() {
        return super.toString() +" e o raio e: " + radius;
    }
}

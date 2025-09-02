public class Cylinder extends Shape {
    private double radius;
    private double height;

    public Cylinder(String shapeName, double radius, double height) {
        super(shapeName);
        this.radius = radius;
        this.height = height;
    }

    public double area() {
        return 2 * Math.PI * radius * (radius + height);
    }

    public String toString() {
        return super.toString() + " e o raio e " + radius + " e a altura e " + height;
    }
}

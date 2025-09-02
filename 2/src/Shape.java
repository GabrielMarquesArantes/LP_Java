public abstract class Shape {
    protected String shapeName;

    public Shape(String shapeName) {
        this.shapeName = shapeName;
    }
    public double area() {
        return 0.0;
    }
    public String toString() {
        return "A forma e um(a) " + shapeName;
    }
}

public class RectangularPrism extends Shape {

    private double length;
    private double width;
    private double height;

    public RectangularPrism(String shapeName, double length, double width, double height) {
        super(shapeName);
        this.length = length;
        this.width = width;
        this.height = height;
    }

    public double area() {
        return 2 * (length * width + length * height + width * height);
    }

    public String toString() {
        return super.toString() + " e o comprimento, largura e altura sao: " + length + ", " + width + ", " + height;
    }
}
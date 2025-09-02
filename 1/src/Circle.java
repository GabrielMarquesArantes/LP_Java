public class Circle extends Shape {
    private double radius;

    public Circle(String color, boolean filled, double radius){
        super(color, filled);
        this.radius=radius;
    }
    public double getRadius(){
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }
    public double getArea(){
        return 3.14*Math.pow(radius, 2);
    }
    public double getPerimeter(){
        return 2*3.14*radius;
    }
    public String toString(){
        if (filled==true){
            return "Este e um circulo com um raio de " + radius +
        ", preenchido com a cor: " + color;
        }
        else{
            return "Este e um circulo nao preenchido com um raio de: "
            + radius;
        }
    }
}

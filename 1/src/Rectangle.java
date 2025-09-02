public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String color, boolean filled, double width, double height){
        super(color, filled);
        this.height=height;
        this.width=width;
    }
    public void setWidth(double width){
        this.width=width;
    }
    public void setHeight(double height){
        this.height=height;
    }
    public double getWidth(){
        return width;
    }
    public double getHeigth(){
        return height;
    }
    public double getArea(){
        return width*height;
    }
    public double getPerimeter(){
        return 2*(width+height);
    }
    public String toString(){
        if (filled==true){
            return "Este e um retangulo com um comprimento de "
            + width + " e altura de " + height +
            ", preenchido com a cor: " + color;
        }
        else{
            return "Este e um retangulo nao preenchido com um comprimento de "
            + width + " e altura de " + height;
        }
    }
}

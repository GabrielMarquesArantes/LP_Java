public class Shape {

    protected String color;
    protected boolean filled;

    public Shape(){
        this.color="black";
        this.filled=true;
    }

    public Shape(String color, boolean filled){
        this.color=color;
        this.filled=filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public boolean isFilled(){
        return filled;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public double Area(){
        return 0;
    }

    public double Perimeter(){
        return 0;
    }

    public String toString(){
        if (filled==true){
            return "Esta e uma forma preenchida com a cor: " + color;
        }
        else{
            return "Esta e uma forma nao preenchida";
        }
    }
}

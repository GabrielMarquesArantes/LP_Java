public class Square extends Rectangle {
    private double side;
    public Square(String color, boolean filled, double side){
        super(color, filled, side, side);
        this.side=side;
    }
    public String toString(){
        if (filled==true){
            return "Este e um quadrado com lado de " + side +
        ", preenchido com a cor: " + color;
        }
        else{
            return "Este e um quadrado nao preenchido com lado de: "
            + side;
        }
    }
}

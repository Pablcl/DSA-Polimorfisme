public class Rectangle extends Shape {
    double ancho;
    double largo;

    public Rectangle(double ancho, double largo){
        this.ancho = ancho;
        this.largo = largo;
    }

    public double area(){
        return (ancho * largo);
    }
}

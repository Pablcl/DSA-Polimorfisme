public class Circle extends Shape {
    double radio;

    public Circle(double radio){
        this.radio = radio;
    }
    public double area() {

        return (Math.PI * radio * radio);
    }


}

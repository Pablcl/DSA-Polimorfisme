public class Triangle extends Shape {
    double base;
    double altura;
    public Triangle(double base, double altura){
        this.base = base;
        this.altura = altura;
    }
    public double area(){
        return ((base * altura)/2);
    }
}

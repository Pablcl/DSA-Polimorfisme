import static java.util.Arrays.sort;

public class ShapesOrganiser {

    public static double sum(Shape[] v){
        double suma = 0;
        for (Shape shape : v) suma += shape.area();
        return suma;
    }

    static void print(Shape[] v){
        for (Shape shape : v) {
            System.out.print(shape.area() + " ");
        }
    }
    public static void main(String[] args) {
        Shape[] v = new Shape[4];

        v[0] = new Rectangle(5, 5);
        v[1] = new Circle(5);
        v[2] = new Square(5);
        v[3] = new Triangle(2, 3);

        double res = sum(v);

        System.out.println("sum: " + res);
        System.out.println();
        print(v);
        sort(v);
        System.out.println();
        print(v);
        System.out.println();
    }
}


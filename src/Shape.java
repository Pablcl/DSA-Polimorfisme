public abstract class Shape implements Comparable<Shape>{

    abstract double area();

    public int compareTo(Shape s) {
        return Double.compare(this.area(), s.area()); //de menor a mayor
    }


}


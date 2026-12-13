public class Triangle implements Shape {

    private double a;
    private double b;
    private double c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public double getA() {
        return a;
    }
    public double getB() {
        return b;
    }
    public double getC() {
        return c;
    }
    @Override
    public double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    @Override
    public double perimeter() {
        return a + b + c;
    }
    public String sideType() {
        if (Math.abs(a - b) < 1e-6 &&
            Math.abs(b - c) < 1e-6) {
            return "Equilateral";
        }
        else if (Math.abs(a - b) < 1e-6 ||
                 Math.abs(b - c) < 1e-6 ||
                 Math.abs(a - c) < 1e-6) {
            return "Isosceles";
        }
        else {
            return "Scalene";
        }
    }
    public String angleType() {

        double x = a;
        double y = b;
        double z = c;

        if (x > y) {
            double temp = x;
            x = y;
            y = temp;
        }
        if (y > z) {
            double temp = y;
            y = z;
            z = temp;
        }
        if (x > y) {
            double temp = x;
            x = y;
            y = temp;
        }
        double first = x * x + y * y;
        double second = z * z;

        if (Math.abs(first - second) < 1e-6) {
            return "Right";
        }
        else if (first > second) {
            return "Acute";
        }
        else {
            return "Obtuse";
        }
    }
    @Override
    public String name() {
        return "Triangle";
    }
}
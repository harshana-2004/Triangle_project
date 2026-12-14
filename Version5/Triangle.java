public class Triangle implements Shape {

    private double a;
    private double b;
    private double c;

    public Triangle(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException(
                "Triangle sides must be positive."
            );
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException(
                "Invalid triangle: Triangle inequality violated."
            );
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }
    @Override
    public double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s-a) * (s-b) * (s-c));
    }
    @Override
    public double perimeter() {
        return a + b + c;
    }
    @Override
    public String name() {
        return "Triangle";
    }
    public String sideType() {

        double EPS = 1e-6;

        if (Math.abs(a-b) < EPS && Math.abs(b-c) < EPS) {
            return "Equilateral";
        }
        else if (Math.abs(a-b) < EPS ||
                 Math.abs(b-c) < EPS ||
                 Math.abs(a-c) < EPS) {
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

        double m = x*x + y*y;
        double n = z*z;

        if (Math.abs(m-n) < 1e-6) {
            return "Right";
        }
        else if (m>n) {
            return "Acute";
        }
        else {
            return "Obtuse";
        }
    }
}
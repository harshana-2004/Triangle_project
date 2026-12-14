public class Version5 {
    public static void main(String[] args) {

        System.out.println("Invalid Shape");
        System.out.println();

        try {
            Triangle t1 = new Triangle(1, 2, 3);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Triangle t2 = new Triangle(2, -1, 2);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Triangle t3 = new Triangle(1, 1, 5);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Rectangle r1 = new Rectangle(0, 4);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nValid Shape");
        System.out.println();

        Shape[] shapes = {

            new Triangle(3, 4, 5),
            new Triangle(5, 5, 5),
            new Triangle(5, 5, 8),
            new Rectangle(3, 4),
            new Rectangle(2, 10)
        };

        Shape largest = shapes[0];

        for (Shape s : shapes) {

            System.out.println("Shape: " + s.name());
            System.out.printf("Area: %.2f%n", s.area());
            System.out.printf("Perimeter: %.2f%n", s.perimeter());
            System.out.println();

            if (s.area() > largest.area()) {
                largest = s;
            }
        }
        System.out.println("\nLARGEST AREA SHAPE");
        System.out.println("Name: " + largest.name());
        System.out.printf("Area: %.2f%n", largest.area());
        System.out.printf("Perimeter: %.2f%n", largest.perimeter());
    }
}
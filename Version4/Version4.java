public class Version4 {

    public static void main(String[] args) {

        Shape[] shapes = {

            new Triangle(3, 4, 5),
            new Triangle(5, 5, 5),
            new Triangle(5, 5, 8),

            new Rectangle(3, 4),
            new Rectangle(2, 10)

        };

        Shape largest = shapes[0];

        // Display all shapes
        for (Shape s : shapes) {

            System.out.println("Shape: " + s.name());

            System.out.printf("Area: %.2f%n", s.area());

            System.out.printf("Perimeter: %.2f%n", s.perimeter());

            System.out.println("--------------------");

            // Find largest area
            if (s.area() > largest.area()) {
                largest = s;
            }
        }

        System.out.println("\nLargest Area Shape");

        System.out.println("Name: " + largest.name());

        System.out.printf("Area: %.2f%n", largest.area());

        System.out.printf("Perimeter: %.2f%n", largest.perimeter());
    }
}
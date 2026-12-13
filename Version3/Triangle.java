public class Triangle {

    private double a;
    private double b;
    private double c;

    public Triangle(double a, double b, double c){
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA(){
        return a;
    }

    public double getB(){
        return b;
    }

    public double getC(){
        return c;
    }

    private boolean isValidTriangle(){
        return a > 0 && b > 0 && c > 0 &&
               (a+b) > c &&
               (a+c) > b &&
               (b+c) > a;
    }

    public void perimeter(){
        if(isValidTriangle()){
            double p = this.a+this.b+this.c;
			System.out.printf("Perimeter : %.2f cm%n", p);
        }
        else{
			System.out.printf("Invalid Triangle");
		}
    }

    public void area(){
        if(isValidTriangle()){
            double p = this.a+this.b+this.c;
			double s = p/2;
			double area = Math.sqrt((s*(s-a)*(s-b)*(s-c)));
			System.out.printf("Area      : %.2f cm\u00B2%n", area);
        }
        else{
			System.out.printf("Invalid Triangle");
		}
    }
	private boolean nearlyEqual(double x, double y) {
        return Math.abs(x-y) < 0.000001;
    }
	public String sideType(){
        if (isValidTriangle()){
            if (nearlyEqual(a,b) &&
                nearlyEqual(a,c) &&
                nearlyEqual(b,c)) {

                return "Equilateral";
            }
            else if (nearlyEqual(a,b) ||
                     nearlyEqual(a,c) ||
                     nearlyEqual(b,c)) {

                return "Isosceles";
            }
            else {
                return "Scalene";
            }
        }
        else {
            return "Invalid Triangle";
        }
	}
	public String angleType() {
        if (isValidTriangle()) {
            double[] sides = {a,b,c};
            for (int i = 0; i < sides.length-1; i++) {
                for (int j = 0; j < sides.length-1-i; j++) {
                    if (sides[j] > sides[j+1]) {
                        double temp = sides[j];
                        sides[j] = sides[j+1];
                        sides[j+1] = temp;
                    }
                }
            }
            double x = Math.pow(sides[0],2) + Math.pow(sides[1],2);
            double y = Math.pow(sides[2],2);
            if (nearlyEqual(x,y)) {
                return "Right";
            }
            else if (x > y) {
                return "Acute";
            }
            else {
                return "Obtuse";
            }
        }
        return "Invalid Triangle";
    }
	public String toString() {
		if (isValidTriangle()) {
			return String.format(
				"Triangle(%.2f, %.2f, %.2f): %s, %s",
				a, b, c, sideType(), angleType()
			);
		}
		return String.format(
			"Triangle(%.2f, %.2f, %.2f): Invalid Triangle",
			a, b, c
		);
	}
}



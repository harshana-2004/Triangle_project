import java.util.Scanner;

public class Version2{
	
	public static double perimeter(double a, double b, double c){
		if(a>0 && b>0 && c>0 && (a+b)>c && (a+c)>b && (b+c)>a){
			double p = a+b+c;
			return p;
		}
		else{
			return -1;
		}
	}
	public static double area(double a, double b, double c){
		if(a>0 && b>0 && c>0 && (a+b)>c && (a+c)>b && (b+c)>a){
			double p = a+b+c;
			double s = p/2;
			double area = Math.sqrt((s*(s-a)*(s-b)*(s-c)));
	
			return area;
		}
		else{
			return -1;
		}
	}
	
	public static final double EPS = 1e-6;
	
	public static boolean nearlyEqual(double x, double y) {
		return Math.abs(x - y) < EPS;
	}

	public static String sideType(double a, double b, double c){
		
		if(a>0 && b>0 && c>0 && (a+b)>c && (a+c)>b && (b+c)>a){
			if( nearlyEqual(a,b) &&
				nearlyEqual(a,c) &&
				nearlyEqual(b,c)){
					return "Equilateral";
				}
			else if(nearlyEqual(a,b) ||
					nearlyEqual(a,c) ||
					nearlyEqual(b,c)){
						return "Isosceles";
					}
			else{
				return "Scalene";
			}
		}
		else{
			return "Invalid Triangle";
		}
	}
	
	public static String angleType(double a, double b, double c){
		if(a>0 && b>0 && c>0 && (a+b)>c && (a+c)>b && (b+c)>a){
			double [] slides = {a,b,c};
			
			for (int i = 0; i < slides.length - 1; i++) {

				for (int j = 0; j < slides.length - 1 - i; j++) {

					if (slides[j] > slides[j + 1]) {

						double temp = slides[j];
						slides[j] = slides[j + 1];
						slides[j + 1] = temp;
					}
				}
			}
			
			if(nearlyEqual((Math.pow(slides[0],2)+Math.pow(slides[1],2)), Math.pow(slides[2],2))) {
				return "Right";
			}
			else if ((Math.pow(slides[0],2) + Math.pow(slides[1],2)) > Math.pow(slides[2],2)) {
				return "Acute";
			}
			else if ((Math.pow(slides[0],2) + Math.pow(slides[1],2)) < Math.pow(slides[2],2)) {
				return "Obtuse";
			}
			else{
				return "Something is wrong!";
			}
		}
		else{
			return "Invalid Triangle.";
		}
	}
	
	public static void main(String[]args){
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println();
		
		System.out.println("Triangle Calculator");
		System.out.println();
		System.out.println("Please enter all values in centimeters. ");
		
		System.out.println();
		
		System.out.print("Enter slide a : ");
		double a = sc.nextDouble();
		
		System.out.print("Enter slide b : ");
		double b = sc.nextDouble();
		
		System.out.print("Enter slide c : ");
		double c = sc.nextDouble();
		
		System.out.println();
		if(perimeter(a,b,c) != -1){
			System.out.printf("Perimeter : %.2f cm%n", perimeter(a,b,c));
			System.out.println();
			System.out.printf("Area : %.2f cm²%n", area(a,b,c));
		}
		else{
			System.out.println("Invalid Triangle.");
		}
		
		System.out.println();
		System.out.println("By sides : " + sideType(a,b,c));
		System.out.println();
		System.out.println("By angles : " + angleType(a,b,c));
		
	}
	
}
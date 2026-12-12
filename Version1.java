import java.util.Scanner;

public class Version1{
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
		
		double eps = 1e-6;
		
		if(a>0 && b>0 && c>0 && (a+b)>c && (a+c)>b && (b+c)>a){
			System.out.println("This is a valid triangle.");
			System.out.println();
			double p = a+b+c;
			double s = p/2;
			double area = Math.sqrt((s*(s-a)*(s-b)*(s-c)));
			System.out.printf("Perimeter : %.2f cm%n", p);
			System.out.printf("Area      : %.2f cm\u00B2%n", area);
			System.out.println();
			
			if( Math.abs(a-b)<eps &&
				Math.abs(a-c)<eps &&
				Math.abs(b-c)<eps){
					System.out.println("Type (By side ) : Equilateral.");
				}
			else if(Math.abs(a-b)<eps ||
					Math.abs(a-c)<eps ||
					Math.abs(b-c)<eps){
						System.out.println("Type (By side ) : Isosceles.");
					}
			else{
				System.out.println("Type (By side ) : Scalene.");
			}
			System.out.println();
			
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
			if( Math.abs((Math.pow(slides[0],2)+Math.pow(slides[1],2))- Math.pow(slides[2],2)) < eps ){
				System.out.println("Type (By angles) : Right.");
			}
			else if ((Math.pow(slides[0],2) + Math.pow(slides[1],2)) > Math.pow(slides[2],2)) {
				System.out.println("Type (By angles) : Acute.");
			}
			else if ((Math.pow(slides[0],2) + Math.pow(slides[1],2)) < Math.pow(slides[2],2)) {
				System.out.println("Type (By angles) : Obtuse.");
			}
			else{
				System.out.println("Something is wrong!");
			}
		}
		else if (a > 0 && b > 0 && c > 0 &&
				(Math.abs(a-(b+c)) < eps ||
				Math.abs(b-(a+c)) < eps ||
				Math.abs(c-(a+b)) < eps)) {
					System.out.println("This is a degenerate triangle.");
				}
		else{
			System.out.println("Invalid triangle");
		}
		
		
	}
}
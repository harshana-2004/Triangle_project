public class Version3{
	public static void main(String[]args){
		
		Triangle t1 = new Triangle(3, 4, 5);
        Triangle t2 = new Triangle(5, 5, 5);
        Triangle t3 = new Triangle(5, 5, 8);
        Triangle t4 = new Triangle(2, 3, 4);
		
		Triangle[] triangles = {t1, t2, t3, t4};

        for (int i = 0; i < triangles.length; i++) {

            System.out.println(" Triangle Details  ");

            System.out.println("Side A     : " + triangles[i].getA() + " cm");
            System.out.println("Side B     : " + triangles[i].getB() + " cm");
            System.out.println("Side C     : " + triangles[i].getC() + " cm");

            System.out.println("Side Type  : " + triangles[i].sideType());
            System.out.println("Angle Type : " + triangles[i].angleType());

            triangles[i].perimeter();
            triangles[i].area();
    
            System.out.println("toString   : " + triangles[i].toString());

            System.out.println();
        }
    }
}

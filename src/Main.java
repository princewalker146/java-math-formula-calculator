import java.util.Scanner;

public class Main{
    public static void main(String[] args){

//    CREATING THE VALUE OF PI AND EXP
System.out.println(Math.PI);
System.out.println(Math.E);

//Solving Java math in java
double result;
result= Math.pow(2,4);
System.out.println(result);

double value;
value=Math.pow(5,3);
System.out.println(value);
//THE ABSOLUTE VALUE METHOds
        result= Math.abs(-4);
        System.out.println(result);

//        SQUARE ROOT SOLVING USING JAVA
         result= Math.sqrt(100);
         System.out.println(result);
//         Round-up numbers
        result= Math.round(3.14);
        System.out.println(result);
//        To round up,use ceil method
        result= Math.ceil(3.142);
        System.out.println(result);
//        To round down,use floor method
        result= Math.floor(3.142);
        System.out.println(result);

// TO Find the max between two variables

result= Math.max(30,50);
System.out.println(result);

result = Math.min(20,10);
System.out.println(result);

//HYPOTENUSE OF THE RIGHT TRIANGLE
//        c=Math.sqrt(a^2 +b^2)
//import Scanner class

        Scanner scanner= new Scanner(System.in);


 double x;
 double y;
 double z;

 System.out.println("Enter the length of x");
 x= scanner.nextDouble();
 System.out.println("Enter the length of y");
y=scanner.nextDouble();
z= Math.sqrt(Math.pow(x,2)+ Math.pow(y,2));
        System.out.println("The side of a side(z) of side(x) and side(y) is "+z+ "cm");

//    volume=(4/3)*Math.PI*pow(radius,3)
// circumference=2*Math.PI*radius
// area= Math.PI* Math.pow(radius,2)

double radius;
double  circumference;
double area;
double volume;
System.out.println("Enter the radius:");
radius= scanner.nextDouble();
circumference= 2*Math.PI*radius;
 System.out.println("The circumference is + "+circumference);


 System.out.println("Enter the radius");
 area= scanner.nextDouble();
 area= Math.PI*Math.pow(radius,2);
 System.out.print("The area of the circle is "+area+"cm^2");
System.out.println("Enter your radius:");
volume= scanner.nextDouble();
volume=(4/3)*Math.PI*Math.pow(radius,3);
System.out.println("The volume for the circle is "+volume+ "cm^3");

//I WILL BUILD ABOUT FOUR CALCULATOR APP BEFORE I CONTINUE MY LESSON

        double perimeter;
        double Area;
        double length;
        double width;
         System.out.println("Enter the length of your shape:");
         length= scanner.nextDouble();
         System.out.println("Enter the width of your shape");
         width= scanner.nextDouble();
         perimeter= 2*length +2*width;
         System.out.println("The perimeter of a square is "+perimeter+"cm^2");

         System.out.println("Input the length of the shape again ");
         length= scanner.nextDouble();
         System.out.println("Input the width of the shape");
         width= scanner.nextDouble();
         Area = length*width;
         System.out.println("The area of the shape is "+Area+ "cm^2");







    }


}
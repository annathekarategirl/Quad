/*name of program: Quad
*programmer: Anna Moore
*date: 8/27/2026
*purpose: Return roots of quadratic
*/
import java.util.Scanner;
public class Quad{
    public static void main(String[] args){
        // get input, calc discriminant and determine what to return, then calculate whole quadratic formula and return roots
        //Initialize variables
        Scanner input=new Scanner(System.in);
        double a=0;
        double b=0;
        double c=0;
        double discriminant=0;
        double r1=0;
        double r2=0;
        //Get input
        System.out.print("Enter a,b,c: ");
        a=input.nextDouble();
        b=input.nextDouble();
        c=input.nextDouble();
        //Calculate
        discriminant=Math.pow(b,2)-4*a*c;
        if(discriminant>0){
            //two real roots
            r1=((-b)+Math.pow(Math.pow(b,2)-(4*a*c),0.5))/(2.0*a);
            r2=((-b)-Math.pow(Math.pow(b,2)-(4*a*c),0.5))/(2.0*a);
            System.out.print("The roots are "+r1+" and " +r2);
        } else if(discriminant==0){
            //one real root
            r1=(-b)/(2*a);
            System.out.print("The root is "+r1);
        } else{
            System.out.print("The equation has no real roots");
        }
    }
}
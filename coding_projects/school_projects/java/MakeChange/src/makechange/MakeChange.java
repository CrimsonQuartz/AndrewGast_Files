
package makechange;
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author Andrew Gast 9-12-24
 */
//NOTE for part C - do not change Add/Div methods to double data type.
//a: take float int, *100 ?
public class MakeChange {

    static Scanner sc = new Scanner(System.in);
    static boolean givehd;
    
    public static void main(String[] args) {
        int cents;
        System.out.println("Welcome to the Make Change Program. ");
        
        Random rnd = new Random();  //rnd gives access to random # generator
        System.out.print("Do you want half-dollars? (Y/N) ");
        String choice = sc.nextLine();
        givehd = choice.toUpperCase().startsWith("Y");
        
        
        cents = getCents();
        while (cents != 0) {
            if (rnd.nextInt(2)  == 0)   {
                makeChangeAdd(cents);//make change by additive method
            } else {
            makeChangeDiv(cents);//make change by division method
            }
            cents = getCents();
        }//end of while
        System.out.println("Thanks for using Make Change");
    }//end of main
    private static void makeChangeAdd(int cents)    {
        //System.out.println("additive method for " + cents);
        int hd=0,q=0,d=0,n=0,p=0;
        int t=0; //total cents so far
        
        if(givehd == true) {
            while (t + 50 <= cents)  {
                hd++;
                t += 50;
            }//if control is the same as "givehd == true"
                    
        }
        while (t + 25 <= cents)  {
            q = q + 1;
            t = t + 25;
        }//end of while for quarters
        
        while(t + 10 <= cents) {
            d++; //same d = d + 1
            t += 10; //same as t = t + 10
        }
        
        while (t + 5 <= cents)  {
            n++;
            t += 5;
        }
        p = cents - t;

        System.out.print("by ADD method, for "  + cents + " cents, I give: ");
          if (givehd) {
          System.out.print(hd + " half-dollars, ");
            }
        System.out.println(q + " quarters, " +
                           d + " dimes, " +
                           n + " nickels, and " +
                           p + " pennies.");
        
    }//end of add method
    private static void makeChangeDiv(int cents)    {
        //System.out.println("div method for " + cents);
         int hd=0,q=0,d=0,n=0,p=0;
        int r=cents; //total cents so far
        
        if(givehd == true) {
            hd = r / 50;
            r-=hd*50;
        }//if control is the same as "givehd == true"

            q = r / 25;
            r = r - (q *25);
            
            d = r / 10;
            r-=d*10;
            
            n = r / 5;
            r-=n*5;
            
            p = r;
            
            System.out.print("by DIV method, for "  + cents + " cents, I give: ");
                    if (givehd) {
                             System.out.print(hd + " half-dollars, ");
                              }
                        System.out.println(q + " quarters, " +
                           d + " dimes, " +
                           n + " nickels, and " +
                           p + " pennies.");
        
        
    }//end of div method
    private static int getCents()       {
        
 
        double d = UserInput.getDouble("Change for? ($0.01-$5.00 cents, 0=quit): ", 0.0, 5.0);
        int c = (int)d;
        
        return c;
    }//end of get int

    
}//end of program
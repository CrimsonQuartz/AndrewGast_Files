package calcchange;

import java.util.Scanner;

/**
 *
 * @author Andrew Gast
 * 8/27/2024 - 9/10/24
 */
public class CalcChange {

    static Scanner sc = new Scanner(System.in); //global scope
    public static void main(String[] args) {    
   
        String choice;
        int h,q,d,n,p;
        int gT=0,gD=0,gC=0;
        
       
        System.out.println("Welcome to the Change Calculator");
        System.out.print("Do you have change? (Y/N) ");
        choice = sc.nextLine().substring(0,1);
        System.out.println("Your answer was: " + choice); 
       
    
        while (choice.equalsIgnoreCase("Y")){
            //System.out.println("You are in the Loop");
            //System.out.print("How many quarters? ");
            //q = Integer.parseInt(sc.nextLine()  );
            //System.out.print("How many dimes? ");
            //d = Integer.parseInt(sc.nextLine()  );
            h = getCoin("Half Dollars");
            q = getCoin("Quarters");
            d = getCoin("Dimes");
            n = getCoin("Nickels");
            p = getCoin("Pennies");
            
            gT = coinTotal(h,q,d,n,p,gT);
            System.out.print("Do you have more change (Y/N): ");
            choice = sc.nextLine().substring(0,1);    
       }
        gD = gT / 100;
        gC = gT % 100;
        System.out.println("You entered a grand total of " + gT + " cents");
        System.out.println("Which is " + gD + " dollar(s)and " + gC + " cent(s)");
        System.out.println("Thanks for using the ChangeCalculator");
    } //end of main
   
    
    public static int coinTotal(int h, int q , int d , int n , int p, int gT) {
        int totcents, dollars, cents;
        totcents = (h * 50) + (q * 25) + (d * 10) + (n * 5) + p;
        System.out.println("You have " + totcents + " cents.");
        dollars = totcents / 100; //preforms integer division
        cents = totcents % 100; //modulus operations keeps the remainder
        System.out.println("Which is " + dollars + " dollar(s)and " + cents + " cent(s)");
        gT = gT + totcents;
        return gT;
    }
            
    
    public static int getCoin(String cointype) {
        int ccount=-1;
        do {
            try {
                System.out.print("How many " + cointype + "? ");
                ccount = Integer.parseInt(sc.nextLine());
                if (ccount <0) {
                    System.out.println("Value cannot be negative");                  
                }

            } catch (Exception e) {
                System.out.println("Exception: " + e.getMessage() );
                ccount = -1;
            }
            } while (ccount < 0);
        return ccount;
    }//end of try/catch
}//end of CalcChange
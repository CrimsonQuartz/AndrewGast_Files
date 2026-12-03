
package perfectchange;

import java.util.Scanner;

/**
 *
 * @author Andrew Gast 9/19/24
 */
public class PerfectChange {
        
        static Scanner sc = new Scanner(System.in);
        static int qoh,doh,noh,poh; //<coin> on hand
        static boolean usingset;
        
    public static void main(String[] args) {
        int cents = 0;
        System.out.println("Welcome to Perfect Change");
        usingset = getCoinSet();
        
        
        cents = UserInput.getInt("Change for? 1 or more cents, -1=New Coin Set, -2 All, 0=quit): ", -2, null);
        System.out.println();
        while (cents != 0)  {
            if (cents == -1) {
                usingset = getCoinSet();
            }else if (cents ==-2) {
                allChange();
            }else {
                if (usingset) {
                perfectChange(cents); 
                } else {
                    makeChange(cents); //method from makeChange.java
                    }            
            }
            cents = UserInput.getInt("Change for? 1 or more cents, -1=New Coin Set, -2 All, 0=quit): ", -2, null);
            System.out.println();
        }//end of while
        
    } //end of main
    public static boolean getCoinSet()   {
        
        String choice;
        System.out.print("Do you have a set of coins? Y/N: ");
        choice = sc.nextLine();
        boolean us;
                      
        if (choice.toUpperCase().startsWith("Y")) {

            qoh = UserInput.getInt("No. of Quarters? ", 0, null);
            doh = UserInput.getInt("No. of Dimes? ", 0 , null);
            noh = UserInput.getInt("No. of Nickels? ", 0, null);
            poh = UserInput.getInt("No. of Pennies? ", 0, null);
            us = true; 
        }else {
            qoh = 0;
            doh = 0;
            noh = 0;
            poh = 0;
            us = false;
        }
        return us;         
} //end of getCoinSet
    public static void perfectChange (int cents) {
        //System.out.println("I will get back to about perfect change for " + cents + " cents")
        int q,d,n,p;
        int t = cents;
    
////        System.out.println("Debug: coins on hand: " + qoh + doh + noh + poh); //debug
////        System.out.println("Debug: cents requested" + cents); //debug
////        System.out.println("Debug: Initial T: " + t); //debug

        q = t / 25; //number of quarters i would like to give
        if (q > qoh) {
            q = qoh; //can only give what is on hand
        }
        t -= q * 25;
        //end of q
        d = t / 10;
        if (d > doh) {
            d = doh;
        }
        t -= d * 10;
        //end of d
        n = t / 5;
        if (n > noh) {
            n = noh;
        }
        t -= n * 5;
        //end of n
////        System.out.println("Debug: T before pennies: " + t); //debug
        p = t;
        if (p > poh) {
            p = poh;
        }
        t -= p;
        //end of p
       //we hope t is zero after this step
////        System.out.println("Debug: Remaining T = " + t); //debug
////        System.out.println("Debug: Used coins: " + q + d + n+ p); //debug
        if (t != 0) {
            System.out.println("For " + cents + " cents, I could not make perfect change. I am short: " + t + " cents.");
            System.out.println();
            } else {
            ///you were able to make perfect change....
            System.out.println("For " + cents + " cents, I give:");
            System.out.println("    " + q + " quarters, " +
                                        d + " dimes, " + 
                                        n + " nickels, " +
                                        p + " pennies leaving ");
            
            System.out.print("    ");
            System.out.println((qoh - q) + " quarters, " + 
                               (doh - d) + " dimes, " +
                               (noh - n) + " nickels, " +
                               (poh - p) + " pennies.");
            System.out.println();
            
        }//end of if
}//end of perfectChange
    private static void makeChange(int cents)    {
        //pulled from makeChange "div" method & modified to fit needs here
        int q=0,d=0,n=0,p=0;
        int r=cents; //total cents so far
       
            q = r / 25;
            r -= (q * 25);
            
            d = r / 10;
            r -= d * 10;
            
            n = r / 5;
            r -= n * 5;
            
            p = r;
            
            System.out.println("For "  + cents + " cents, I give: " +
                           q + " quarters, " +
                           d + " dimes, " +
                           n + " nickels, and " +
                           p + " pennies.");
            System.out.println();
        
    }//end of makeChange (div) method
    public static void allChange() {
        int maxCents;
               
        maxCents = UserInput.getInt("Calculate up to which value? ", 0, null);
        
        for(int i=1; i<=maxCents; i++) {
            if (usingset) {
                perfectChange(i);
            } else {
                makeChange(i);
            }
        }
    }
}//end of program

/*  tell how much is left - done
    use makechange if no set - done
    remove limits , x >= 1, newcoinset = -1, all is -2, quit is 0. -done
    all has to ask what max is, loop up to max. - done
    ceiling becomes null everywhere - done  */
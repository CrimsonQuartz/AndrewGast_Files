
package makechange;

import java.util.Scanner;

/**
 *
 * @author Andrew Gast 9-12-24
 */
public class UserInput {

    public static int getInt(String prompt,int floor, int ceiling)  {
        //values floor and ceiling are ok input
        Scanner sc = new Scanner(System.in);
        int x;
        do {
            try {
                System.out.print(prompt);
                x = Integer.parseInt(sc.nextLine()   );
                if (x < floor)  {
                    System.out.println("Input of " + x + " is below floor of " + floor);
                } else if (x > ceiling) {
                    System.out.println("Input of " + x + " is above the ceiling of " + ceiling);
                }
            } catch (Exception e) {
                System.out.println("Illegal value: not an integer");
                x = floor - 1;
            }
            
        }while (x < floor || x > ceiling);
        x*=100.0;
        return x;
    } 
//getInt end

    public static double getDouble(String prompt, double floor, double ceiling) {
        Scanner sc = new Scanner(System.in);
        double x;
        do {
            try {
                System.out.print(prompt);
                x = Double.parseDouble(sc.nextLine()   );
                
                
                if (x < floor)  {
                    System.out.println("Input of " + x + " is below floor of " + floor);
                } else if (x > ceiling) {
                    System.out.println("Input of " + x + " is above the ceiling of " + ceiling);
                }
            } catch (Exception e) {
                System.out.println("Illegal value: not an integer");
                x = floor - 1.0;
            }
            
        }while (x < floor || x > ceiling);
        //System.out.println("getDouble INPUT: " + x);
        
        x *= 100.0;
        x = Math.round(x);
        //allows user to enter ".##" and get right output.
        //I needed to do rounding, to fix some values returning-
        //"#.99999" which would cause the makeChange-
        //programs lose count of a cent.
        
        //System.out.println("getDouble OUTPUT: " + x);
        return x;
        
    } //getDouble end
}//end of UserInput.java
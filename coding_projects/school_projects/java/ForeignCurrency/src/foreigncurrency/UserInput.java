
package foreigncurrency;

import java.util.Scanner;

/**
 *
 * @author Andrew Gast 9-12-24
 * Foreign Currency modification 10-3-24
 */
public class UserInput {

    public static int getInt(String prompt,Integer floor, Integer ceiling)  {
        //values floor and ceiling are ok input
        Scanner sc = new Scanner(System.in);
        int x = 0;
        boolean goodVal = false;
        do {
            try {
                System.out.print(prompt);
                x = Integer.parseInt(sc.nextLine()   );
                if (floor != null && x < floor)  {
                    System.out.println("Input of " + x + " is below floor of " + floor);
                    goodVal = false;
                    
                } else if (ceiling != null && x > ceiling) {
                    System.out.println("Input of " + x + " is above the ceiling of " + ceiling);
                    goodVal = false;
                } else {
                    goodVal = true;
                }
            } catch (Exception e) {
                System.out.println("Illegal value: not an integer");
                goodVal = false;
                
            }
            
        }while (!goodVal);
        return x;
    } 
//getInt end

    public static double getDouble(String prompt, Double floor, Double ceiling) {
        Scanner sc = new Scanner(System.in);
        double x = 0;
        boolean goodVal = false;
        do {
            try {
                System.out.print(prompt);
                x = Double.parseDouble(sc.nextLine()   );
                if (floor !=null && x < floor)  {
                    System.out.println("Input of " + x + " is below floor of " + floor);
                    goodVal = false;
                
                } else if (ceiling != null && x > ceiling) {
                    System.out.println("Input of " + x + " is above the ceiling of " + ceiling);
                    goodVal = false;
                } else {
                    goodVal = true;
                }
            } catch (Exception e) {
                System.out.println("Illegal value: not an double");
                goodVal = false;
            }
            
        }while (!goodVal);
        return x;
    } //getDouble end
}//end of UserInput.java
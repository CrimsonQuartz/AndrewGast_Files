package foreigncurrency;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Scanner;

/*
 *
 * @author Andrew Gast 10/3/24
 */
public class ForeignCurrency {

    static Scanner sc = new Scanner(System.in);
    static double[] cRates; //current rates
    static String[] cAbrev;
    static String[] cNames; 
    static int numCurr;
    //cRates will be an array that contains 5 values, each of which is a double.
    // array index values 0-4: cRates[0],cRates[1]...[cRates4]
    
    public static void main(String[] args) {
        System.out.println("Welcome to the foreign currency calculator");
        
        GetCurrencies();
        GetRates(); //method to obatain the exchange rates
        DoValuation();
        System.out.println("Thanks for using the Foreign Currency Calculator");
    }//end of main

    public static void GetCurrencies() {
        
         //number of currencies            
            numCurr = UserInput.getInt("How many curriencies do you wish to input? (1 or more) ",1, null);
            while (numCurr < 1) {
                System.out.println("Cannot be under 1");
                numCurr= sc.nextInt();
            }
            
//    if (numCurr == 0) {
//    
//        String[] temp = { "EUR","GBP","JPY","CAD","RUB" };
//        cAbrev = new String[temp.length];
//        cAbrev = temp;
//        String[] temp2 = { "Euros","Pounds Sterling", 
//                                "Yen", "Canadian Dollars", "Rubles"};
//        cNames = new String[temp2.length];
//        cNames = temp2;
//        cRates = new double[5];
//            
//    } else {
        cAbrev = new String[numCurr];
        cNames = new String[numCurr];
        cRates = new double[numCurr];
    //}
 
            for (int i = 0 ; i < numCurr ; i++) {
                
                System.out.println("Enter name of currency " + (i+1) + ": ");
                cNames[i] = sc.nextLine();
                
                    while ((cNames[i].length()) <= 0) {
                     System.out.println("Name cannot be blank. Please re-enter.");
                     cNames[i] = sc.nextLine();
                     }//end of while
                    
                System.out.println("Enter abreviation of currency " + (i+1) + "");
                cAbrev[i] = sc.nextLine().toUpperCase();
                    while ((cAbrev[i].length()) < 3 || ((cAbrev[i].length()) > 3)) {
                        System.out.println("Abreviations must be exactly 3 characters. Please re-enter.");
                        cAbrev[i] = sc.nextLine().toUpperCase();
                    }//end of while
        }//end of for
               
    }//end of get currencies
    
    public static void GetRates() {
        
        if (numCurr == 0) {
                numCurr = 5;
            }
        
        System.out.println("Enter exchange rates per USD");
        
        for (int i = 0 ; i < numCurr; i++) {
            cRates[i] = UserInput.getDouble(cAbrev[i] + ": ", 0.0, null);
            while (cRates[i] == 0.0) {
             System.out.println("Exchange rate cannot be zero. Please re-enter.");
             cRates[i] = UserInput.getDouble(cAbrev[i] + ": ", 0.0, null);
            }//end of while
        }//end of for
        
    }// end of GetRates
       
    public static void DoValuation() {
        NumberFormat curr = NumberFormat.getCurrencyInstance();

        int[] units = new int[numCurr]; 
        for (int i = 0 ; i < numCurr ; i++) {
            units[i] = 0;
        }
        
        double[] cTot = new double[numCurr];
        Arrays.fill(cTot,0.0);
               
        int choice, qty;
        double cVal=0.0, grandTotal=0.0;
        //String menu = "Select currency for valuation: (1=EUR, 2=GBP, 3=JPY, 4=CAD, 5=RUB 9=New Rates, 0=quit ";
        
        String menu = "Select currency for valuation: ("; //+ "(1=" + cAbrev[0] + ", 2=" + cAbrev[1] + ", 3=" + cAbrev[2] + ", 4=" + cAbrev[3] + ", 5=" + cAbrev[4] + ", 9 = New Rates, 0 = quit) ";
                //make this cleaner, and able to incorporate more than 5 choices
                
        for (int i = 0 ; i < numCurr ; ++i) {
            menu = menu + (i+1) + "=" + cAbrev[i] + ", ";
        }       
        menu = menu + "-1=NewRates, 0=quit) ";
    
        choice = UserInput.getInt(menu, -1, null);
        while (choice != 0) {
            cVal = 0.0;
            
        //Moved from switch to if/else to let the user use infinite currencies
            
            if (choice == -1) {
                GetRates();
            } else if (choice <= numCurr) {
                qty = UserInput.getInt("How many " + cNames[choice-1] + "? ", 0, null);
                cVal = qty * cRates[choice-1];
                System.out.println(qty + " " + cNames[choice-1] +  " will have a value of: " + curr.format(cVal));
                units[choice-1] += qty;
                cTot[choice-1] += cVal;
            } else {
                //System.out.println("Bad or not coded selection: " + choice);
                System.out.println("I do not have currency #" + choice);
            }
            
//            switch (choice) {
//                case -1 -> {
//                    GetRates();
//                }
//                //case 1,2,3,4,5 -> {
//                default -> {
//                    qty = UserInput.getInt("How many " + cNames[choice-1] + "? ", 0, null);
//                    cVal = qty * cRates[choice-1];
//                    System.out.println(qty + " " + cNames[choice-1] +  " will have a value of: " + curr.format(cVal));
//                    units[choice-1] += qty;
//                    cTot[choice-1] += cVal;
//                }                  
//                //case 6,7,8,9 -> {
//                //    System.out.println("I do not have currency #" + choice);
//                //}   
//                //case 9 -> {
//                    //GetRates();
//               // }                  
//                //default -> {
//                  //  System.out.println("Bad or not coded selection: " + choice);
//                //}
//            }//end of switch



            grandTotal += cVal;
            
            
            
            choice = UserInput.getInt(menu, -1, null);
        }//end of while loop
        
        System.out.println("Total Purchases: ");
        for (int i = 0 ; i < numCurr ; i++) {
                
                System.out.println("    " + cAbrev[i] + ": " + units[i] +  " " + cNames[i]
                + " costing: " + curr.format(cTot[i]));              
            }
            
        System.out.println("The grand total of the proposed currency purchases was: " + curr.format(grandTotal));
    
    }//end of DoValuation
    
{ //notes:


//Need to loop to ask for 5 currencies. Ask for Abrev. && Names
//Abrev will be all caps -> toUpper
//Set size of Abrev to exactly 3 characters. (hint; see GetRates structure.)
//NOTE: NO USER INPUT CALL HERE
//names are any input of at least 1 character
//note: in final version menu string must be built from currency abrev.
//bad practise to use break command, unless needed.
//"normally speaking, do not use breaks. if you do, dock points, unless needed"
}//notes

}//end of program


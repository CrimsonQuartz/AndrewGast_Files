package conversions;

import business.Converter;
import java.util.Scanner;

/**
 *
 * @author Andrew Gast 10-22-24
 */
public class Conversions {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int choice;
        String inval, menu; //input value
        boolean showK; //controls display of kelvin on temp conversions
        double result;
        
        System.out.print("Show kelvin on Temp conversions? (Y/N) ");
        inval = sc.nextLine();
        showK = inval.toUpperCase().startsWith("Y");
        menu = "Conversion? (1=Mi-to-Km, 2=Oz-to-Gr, 3=F-to-C, 4=C-to-F, 5=M-to-ft, 6=Li-to-Gal,7=Toggle-K, 0=end): ";
        
        choice = UserInput.getInt(menu, 0 , 7);
        while (choice != 0) {
            try {
                switch (choice) {
                    case 1 -> {
                        //Miles to Kilometers
                        System.out.print("Miles? ");
                        inval = sc.nextLine();
                        result = Converter.MitoKm(inval);
                        System.out.println(inval + " miles = " + result + " kilometers");
                    }//end of case 1
                    
                    case 2 -> {
                        //Ounces to Grams
                        System.out.print("Ounces? ");
                        inval = sc.nextLine();
                        result = Converter.OztoG(inval);
                        System.out.println(inval + " ounces = " + result + " grams");
                    }//end of case 2
                    
                    case 3 -> {
                        //F to C
                        System.out.print("Fahrenheit? ");
                        inval = sc.nextLine();
                        result = Converter.FtoC(inval); //result = celsius
                        System.out.println(inval + " F = " + result + " C");
                        if (showK) {
                            //call for Kelvin conversion....
                            System.out.println("    Which is also " + Converter.degreesK(String.valueOf(result)) +
                            " Kelvin");
                        }//end of if
                    }//end of case 3                          
                    
                    case 4 -> {
                        //C to F
                        System.out.print("Celsius? ");
                        inval = sc.nextLine();
                        result = Converter.CtoF(inval);
                        System.out.println(inval + " C = " + result + " F");
                        if (showK) {
                            //call for Kelvin conversion....
                            System.out.println("    Which is also " + Converter.degreesK(String.valueOf(inval)) +
                            " Kelvin");
                        }//end of if
                    }//end of case 4
                    
                    case 5 -> {
                        //M to Ft
                        System.out.print("Meters? ");
                        inval = sc.nextLine();
                        result = Converter.MtoF(inval);
                        System.out.println(inval + " meters = " + result + " feet.");
                    }//end of case 5
                    
                    case 6 -> {
                        //liter to gallon
                        System.out.print("Liters? ");
                        inval = sc.nextLine();
                        result = Converter.LitoGal(inval);
                        System.out.println(inval + " liters = " + result + " gallons.");
                    }//end of case 6
                    case 7 -> {
                        showK = (!showK);
                        System.out.print("    Toggled Kelvin ");
                        if (showK) {
                            System.out.println("on.");
                        } else {
                            System.out.println( "off.");
                        }
                    }
                    
                    default -> {
                        System.out.println("choice " + choice + " is undefined.");
                    }//end of defualt

                }//end of switch 
            } catch (NumberFormatException e) {
                System.out.println("Error: input value not numeric.");               
            } catch (Exception e) {
                System.out.println("Conversion error: " + e.getMessage());
            }//end of catch
            choice = UserInput.getInt(menu, 0 , 7);
        }//end of while
        System.out.println("Thanks for using the converter!");
    }//end of main
    
}//end of program

/* Notes

extra credit:
round k to 3 fractional digits before check for < abs zero in converter.java 
                                                                degreesK() --done
Add kelvin toggle. -- done.
Add rest of conversions. -- done


*///end of notes
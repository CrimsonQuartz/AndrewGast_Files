package business;

/**
 *
 * @author Andrew Gast 10-22-24
 */
public class Converter {
    
    public static double MitoKm(String miles) throws Exception {
        double mi, km;
        
        mi = Double.parseDouble(miles);
        if (mi < 0) {
            throw new Exception("Miles cannot be negative.");
        }//end of if
            
        km = mi * 1.60934;
        km = round(km);
        return km;
    }//end of MitoKm
    
    public static double OztoG(String ounces) throws Exception {
        double oz, grams; 
        
        oz = Double.parseDouble(ounces);
        if (oz < 0.0) {
            throw new Exception("Ounces cannot be negative");
        }
        grams = oz * 28.3495;
        grams = round(grams);
        return grams;
    }
    //remember: temps below 0 Kelvin are not allowed....
    public static double FtoC(String F) throws Exception{
        double fh,c;
        
        fh = Double.parseDouble(F);
        c = (fh - 32.0) * (5.0/9.0); 
        degreesK(String.valueOf(c)); //throw away value of K
        c = round(c);
        return c;
    }//end of FtoC
    
    public static double CtoF(String Celsius) throws Exception {
        double fh,c;
        
        c = Double.parseDouble(Celsius);
        fh = c * (9.0/5.0) + 32.0;
        degreesK(String.valueOf(c));
        fh = round(fh);
        return fh;
    }//end of C to F
   
    public static double degreesK(String temp) throws Exception{
        //assume that temp is always a Celcius value....
        double c,k;
        c = Double.parseDouble(temp);
        k = c + 273.150; 
        //round k to  before check for < abs zero
        k = round(k);
        if (k < 0.0) {
            throw new Exception("Illegal Temp: Below absolute zero.");
        }
        return k;        
    }//end of degreesK
    
    public static double MtoF(String meters) throws Exception {
        double m,ft;
        
        m = Double.parseDouble(meters);
        if (m < 0) {
            throw new Exception("Meters cannot be negative.");
        }
        ft = m * 3.2808;
        ft = round(ft);
        return ft;
    }//end of MtoF
    
    public static double LitoGal(String liters) throws Exception {
        double li,gal;
        li = Double.parseDouble(liters);
        if (li < 0) {
            throw new Exception("Liters cannot be negative.");
        }
        gal = li * 0.26417;
        gal = round(gal);
        return gal;
    }//end of liters to gallons
    
    public static double round(double numToRound) throws Exception {
        numToRound = Math.round(numToRound * 1000);
        numToRound /= 1000;
        return numToRound;
    }//end of round
}//end of program

//do NOT do direct I/O in this class.............
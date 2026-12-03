namespace CalcChange_CSharp
{
    internal class Program
    {
        static void Main(string[] args)
        {
            String choice;
            int h, q, d, n, p;
            int gT = 0, gD = 0, gC;



            Console.WriteLine("Welcome to the Change Calculator");
            Console.Write("Do you have change? (Y/N) ");
            choice = Console.ReadLine();
           

            while (choice.ToUpper().StartsWith("Y"))
            {

                h = getCoin("Half Dollars");
                q = getCoin("Quarters");
                d = getCoin("Dimes");
                n = getCoin("Nickels");
                p = getCoin("Pennies");

                //System.out.println("You have " + q + " quarters and " + d + " dimes");
                gT = coinTotal(h, q, d, n, p, gT);
                Console.Write("Do you have more change (Y/N): ");
                //System.out.print(gT);
                choice = Console.ReadLine();

            }

            gD = gT / 100;
            gC = gT % 100;
            Console.WriteLine("You entered a grand total of " + gT + " cents");
            Console.WriteLine("Which is " + gD + " dollar(s)and " + gC + " cent(s)");
            Console.WriteLine("Thanks for using the ChangeCalculator");
        }//end of main
        public static int coinTotal(int h, int q, int d, int n, int p, int gT)
        {
            int totcents, dollars, cents;
            totcents = (h * 50) + (q * 25) + (d * 10) + (n * 5) + p;
            Console.Write("You have " + totcents + " cents. ");
            dollars = totcents / 100; //preforms integer division
            cents = totcents % 100; //modulus operations keeps the remainder
            Console.WriteLine("Which is " + dollars + " dollar(s)and " + cents + " cent(s)");
            gT = gT + totcents;
            return gT;
        }

        //hint: running total


        public static int getCoin(string cointype)
        {
            int ccount = -1;
            do
            {
                try
                {
                    Console.Write("How many " + cointype + "? ");
                    ccount = Int32.Parse(Console.ReadLine());
                    if (ccount < 0)
                    {
                        Console.WriteLine("Value cannot be negative");
                    }

                }
                catch (Exception e)
                {
                    Console.WriteLine("Exception: " + e.Message);
                    ccount = -1;
                }
            } while (ccount < 0);
            return ccount;
        }//end of try/catch
    }//end of program
}//end of namespace

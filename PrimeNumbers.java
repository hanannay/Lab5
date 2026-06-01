import java.util.Scanner;

public class PrimeNumbers
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        String again;

        do
        {
            System.out.print("Enter a whole number > 2: ");
            int num = keyboard.nextInt();

            if(testForPrime(num))
                System.out.println(num + " is prime");
            else
                System.out.println(num + " is not prime");

            System.out.print("Enter yes to test another number, no to quit: ");
            again = keyboard.next();
        }
        while(again.equalsIgnoreCase("yes"));
    }

    public static boolean testForPrime(int num)
    {
        for(int i = 2; i <= Math.sqrt(num); i++)
        {
            if(num % i == 0)
                return false;
        }
        return true;
    }
}
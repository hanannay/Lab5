import java.util.Scanner;

public class FallingDistance
{
    public static final double ACCELERATION = 9.8;

    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Please enter how many seconds to compute: ");
        int seconds = keyboard.nextInt();

        System.out.println("Time(secs)\tDistance(m)");
        System.out.println("==========\t===========");

        for(int t = 1; t <= seconds; t++)
        {
            System.out.printf("%d\t\t%.1f%n", t, getDistance(t));
        }
    }

    public static double getDistance(int time)
    {
        return 0.5 * ACCELERATION * Math.pow(time, 2);
    }
}
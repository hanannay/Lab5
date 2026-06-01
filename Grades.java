import java.io.*;
import java.util.*;

public class Grades
{
    public static void main(String[] args) throws IOException
    {
        String inFile = getInFile();
        String outFile = getOutFile();

        processFile(inFile, outFile);

        System.out.println("Grade processing completed");
        System.out.println("You can retrieve the output file at, " + outFile);
    }

    public static String getInFile()
    {
        Scanner keyboard = new Scanner(System.in);
        String fileName;

        while(true)
        {
            System.out.print("Enter input file name: ");
            fileName = keyboard.nextLine();

            File file = new File(fileName);

            if(file.exists())
                return fileName;
            else
                System.out.println("Input file cannot be found. Try again.");
        }
    }

    public static String getOutFile()
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter output file name: ");
        return keyboard.nextLine();
    }

    public static void processFile(String inFile, String outFile) throws IOException
    {
        Scanner input = new Scanner(new File(inFile));
        PrintWriter output = new PrintWriter(outFile);

        int set = 1;

        while(input.hasNextLine())
        {
            String line = input.nextLine();
            Scanner lineScan = new Scanner(line);

            int a=0,b=0,c=0,d=0,f=0;
            int sum=0, count=0;
            int high = Integer.MIN_VALUE;
            int low = Integer.MAX_VALUE;

            while(lineScan.hasNextInt())
            {
                int score = lineScan.nextInt();

                if(score == -1) break;

                if(score >= 90) a++;
                else if(score >= 80) b++;
                else if(score >= 70) c++;
                else if(score >= 60) d++;
                else f++;

                sum += score;
                count++;

                if(score > high) high = score;
                if(score < low) low = score;
            }

            output.println("Set " + set + " of grades calculated");

            if(count == 0)
            {
                output.println("No grades to average");
            }
            else
            {
                output.println("Number of As: " + a);
                output.println("Number of Bs: " + b);
                output.println("Number of Cs: " + c);
                output.println("Number of Ds: " + d);
                output.println("Number of Fs: " + f);
                output.println("The high score was: " + high);
                output.println("The low score was: " + low);
                output.println("The avg score is: " + (double)sum / count);
            }

            set++;
        }

        output.close();
    }
}
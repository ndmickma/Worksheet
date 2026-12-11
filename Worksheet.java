import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter; 
import java.io.IOException;

public class Worksheet {
    private int [] firstNum;
    private int [] secondNum;
    private int [] answer;

    public Worksheet() {
        firstNum = new int [20];
        secondNum = new int [20];
        answer = new int [20];
    }

    public static void main(String [] args) {
        Worksheet wkst = new Worksheet();
        wkst.getInput();
    }

    public void getInput() {
        int small;
        int large;
        Scanner kb = new Scanner(System.in);
        System.out.println("\n\n\nWelcome to Worksheet.java! This program will " +
            "prompt you for information and then build a math worksheet based on your input!\n\n");
        System.out.print("Please enter the smallest number -> ");
        small = kb.nextInt();
        System.out.print("\nPlease enter the largest number -> ");
        large = kb.nextInt();
        System.out.println("\n\n\n");
        for(int i = 0; i < 20; i++) {
            firstNum[i] = (int)(Math.random()*(large-small+1)+small);
            secondNum[i] = (int)(Math.random()*(large-small+1)+small);
        }

        calculateAndPrint(large, small);
        
    }

    public void calculateAndPrint(int max, int min) {
        String outFileName = "Worksheet.txt";
        char symbol = 'k';
        int counter = 1; 

        for(int i = 0; i < 20; i++) {
            if((int)(Math.random()*2+0) == 0)
                answer[i] = firstNum[i] + secondNum[i];
            else
                answer[i] = firstNum[i] - secondNum[i];
        }

        File outFile = new File(outFileName);
        PrintWriter pr = null;
        try{
            pr = new PrintWriter(outFile);
        }
        catch(IOException e) {
            System.err.println("\n\n\nERROR: Cannot create file.\n\n\n");
            System.exit(1);
        }

        pr.printf("%-40s%40s\n", "Name____________________", "Date____________");
        pr.printf("Addition and subtraction practice using numbers %d to %d \n\n\n ", min, max);

        for(int j = 0; j < 20; j++) {
            if(firstNum[j] + secondNum[j] == answer[j])
                symbol = '+';
            else
                symbol = '-';

            if(counter % 4 == 0) {
                if(symbol == '-')
                    pr.printf("%2d. %4d - %4d =      ", counter, firstNum[j], secondNum[j]);
                else if(symbol == '+')
                    pr.printf("%2d. %4d + %4d =      ", counter, firstNum[j], secondNum[j]);
                pr.println();
                pr.println();
            }

            else {
                if(symbol == '-')  
                    pr.printf("%2d. %4d - %4d =      ", counter, firstNum[j], secondNum[j]);
                else if(symbol == '+')
                    pr.printf("%2d. %4d + %4d =      ", counter, firstNum[j], secondNum[j]);
            }
            counter++;
        }

        pr.println("\n\n\n\n\n");
        counter = 1;
        pr.println("Answer Key");
        for(int k = 0; k< 20; k++){
            if(counter % 4 == 0) {
                pr.printf("%2d. %4d                ", counter, answer[k]);
                pr.println();
                pr.println();
            }
            else {
                pr.printf("%2d. %4d                ", counter, answer[k]);
            }
            counter++;
        }
        pr.close();
    }
}

import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner tb = new Scanner(System.in);

        Random slump_generator = new Random();
        int hemligt_tal = slump_generator.nextInt(9) + 1;

        int svar;

        int trys = 3;

        for (int i = 0; i < trys; i++) {
            System.out.print("!Ange ett tal NU: ");
            svar = tb.nextInt();
            System.out.println();
            if (hemligt_tal == svar) 
            {
                System.out.println("Bra jobbat rätt svar");
                break;
            } 
            else if (hemligt_tal > svar) 
            {
                System.out.println("du gissade för lågt");
            } 
            else 
            {
                System.out.println("du gissade för högt");
            }
        }

        tb.close();

    }
}

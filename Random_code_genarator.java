
import java.util.Random;
import java.util.Scanner;
public class Random_code_genarator {
    public static void main(String[] args) {

        Random ram = new Random();
        Scanner stc= new Scanner(System.in);

        System.out.println("Enter your name:");

        int name = ram.nextInt(6);//it can produce num  0 to 5
        String character = stc.next();
        String str=character;

        if (name == 0) {
            character = "Vanshika";

        } else if (name == 1) {
            character = "Tanya";

        } else if (name == 2) {
            character = "Anshika";

        } else if (name == 3) {
            character = "Kriti";

        } else if (name == 4) {
            character = "Sonam";

        } else if (name == 5) {
            character = "Sakshi";

        } else {
            System.out.println("Error occour");
        }

        System.out.println(str+" and "+character+" dated each other.");


    }
}

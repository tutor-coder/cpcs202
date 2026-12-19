
import java.util.Scanner;

public class Q6 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int shirt = 66; //sum of all shirts

        System.out.print("Enter a numbers of the T-shirts: ");

        for (int i = 0; i < 10; i++) {
            shirt -= input.nextInt();
        }
        System.out.println("The shirt is " + shirt);

        /*
         * SECOND SOLUTION (with an array)
         * Save the 10 numbers in an array, then search for each shirt from 1 to 11.
         * The shirt that is not in the array is the missing shirt.
         * To try it: remove the code above (keep the first line with Scanner),
         * then remove the comment marks around this block.
         *
        int[] found = new int[10];
        System.out.print("Enter a numbers of the T-shirts: ");
        for (int i = 0; i < 10; i++) {
            found[i] = input.nextInt();
        }
        for (int i = 1; i <= 11; i++) {
            boolean forgot = true;
            for (int j = 0; j < 10; j++) {
                if (i == found[j]) {
                    forgot = false;
                    break;
                }
            }
            if (forgot) {
                System.out.println("The shirt is " + i);
                break;
            }
        }
        */
    }

}

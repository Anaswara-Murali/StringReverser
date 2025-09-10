import java.util.Scanner;

public class stringReverse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter a string to reverse: ");
        String input = scanner.nextLine();


        System.out.println("Original String: " + input);


        String reversed = reverseString(input);


        System.out.println("Reversed String: " + reversed);

        scanner.close();
    }


    public static String reverseString(String str) {

        if (str.isEmpty() || str.length() == 1) {
            return str;
        }


        return reverseString(str.substring(1)) + str.charAt(0);
    }
}

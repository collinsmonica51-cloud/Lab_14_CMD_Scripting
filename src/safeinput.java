import java.util.Scanner;

public class safeinput {

    /**
     * Forces user to enter a non-empty string.
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String input;
        do {
            System.out.print(prompt + ": ");
            input = pipe.nextLine().trim();
        } while (input.length() == 0);
        return input;
    }

    /**
     * Yes/No confirmation.
     */
    public static boolean getYNConfirm(String prompt) {
        Scanner in = new Scanner(System.in);
        String response;

        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            response = in.nextLine().trim().toUpperCase();

            if (response.equals("Y")) return true;
            if (response.equals("N")) return false;

            System.out.println("Please enter Y or N.");
        }
    }
}


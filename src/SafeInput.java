import java.util.Scanner;

public class SafeInput {
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";

        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal = 0;
        boolean validInput = false;

        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");

            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();

                if (retVal >= low && retVal <= high) {
                    validInput = true;
                } else {
                    System.out.println("Input out of range.");
                }
            } else {
                System.out.println("That is not a valid integer.");
                pipe.next();
            }

            pipe.nextLine();
        } while (!validInput);

        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean validInput = false;
        boolean retVal = false;

        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();

            if (response.equalsIgnoreCase("Y")) {
                retVal = true;
                validInput = true;
            } else if (response.equalsIgnoreCase("N")) {
                retVal = false;
                validInput = true;
            } else {
                System.out.println("Please enter Y or N.");
            }
        } while (!validInput);

        return retVal;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retString = "";
        boolean validInput = false;

        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();

            if (retString.matches(regEx)) {
                validInput = true;
            } else {
                System.out.println("Invalid input.");
            }
        } while (!validInput);

        return retString;
    }
}
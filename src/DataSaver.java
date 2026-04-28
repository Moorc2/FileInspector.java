import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();

        boolean keepGoing = true;

        while (keepGoing) {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter first name");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter last name");
            String idNumber = SafeInput.getRegExString(in, "Enter ID number as 6 digits", "\\d{6}");
            String email = SafeInput.getNonZeroLenString(in, "Enter email");
            int yearOfBirth = SafeInput.getRangedInt(in, "Enter year of birth", 1000, 2026);

            String record = firstName + ", " + lastName + ", " + idNumber + ", " + email + ", " + yearOfBirth;
            records.add(record);

            keepGoing = SafeInput.getYNConfirm(in, "Do you want to add another record");
        }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter file name without .csv");
        String filePath = "src/" + fileName + ".csv";

        try {
            FileWriter writer = new FileWriter(filePath);

            for (int i = 0; i < records.size(); i++) {
                writer.write(records.get(i) + "\n");
            }

            writer.close();

            System.out.println();
            System.out.println("File saved successfully.");
            System.out.println("Saved to: " + filePath);

        } catch (IOException e) {
            System.out.println("There was an error writing the file.");
            System.out.println(e.getMessage());
        }

        in.close();
    }
}
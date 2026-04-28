import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser("src");

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            System.out.println("File chosen: " + selectedFile.getName());
            System.out.println();

            try {
                BufferedReader reader = new BufferedReader(new FileReader(selectedFile));

                String line = reader.readLine();

                while (line != null) {
                    System.out.println(line);

                    lineCount++;
                    charCount = charCount + line.length();

                    if (!line.trim().isEmpty()) {
                        String[] words = line.trim().split("\\s+");
                        wordCount = wordCount + words.length;
                    }

                    line = reader.readLine();
                }

                reader.close();

                System.out.println();
                System.out.println("Summary Report");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);

            } catch (IOException e) {
                System.out.println("There was an error reading the file.");
                System.out.println(e.getMessage());
            }

        } else {
            System.out.println("No file was selected.");
        }
    }
}
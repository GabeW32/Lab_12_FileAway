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

            String first = SafeInput.getNonZeroLenString(in, "Enter First Name");
            String last = SafeInput.getNonZeroLenString(in, "Enter Last Name");

            int idNum = SafeInput.getRangedInt(in, "Enter ID Number (1–999999)", 1, 999999);
            String idFormatted = String.format("%06d", idNum);

            String email = SafeInput.getNonZeroLenString(in, "Enter Email");

            int yob = SafeInput.getRangedInt(in, "Enter Year of Birth (1900–2030)", 1900, 2030);

            String csvLine = first + ", " + last + ", " + idFormatted + ", " + email + ", " + yob;
            records.add(csvLine);

            keepGoing = SafeInput.getYNConfirm(in, "Add another record?");
        }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter file name (no extension)");
        fileName += ".csv";

        try {
            FileWriter writer = new FileWriter("src/" + fileName);

            for (String rec : records) {
                writer.write(rec + "\n");
            }

            writer.close();
            System.out.println("File saved to src/" + fileName);

        } catch (IOException e) {
            System.out.println("Error writing file.");
            e.printStackTrace();
        }

        in.close();
    }
}
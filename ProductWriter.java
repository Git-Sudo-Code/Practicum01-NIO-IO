import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;
import static java.nio.file.StandardOpenOption.CREATE;

public class ProductWriter {
    public static void main(String[] args) {
        ArrayList<String> products = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath(), "src", "ProductTestData.txt");

        boolean done = false;

        do {
            String ID = SafeInput.getNonZeroLenString(in, "Enter the Product ID: ");
            String name = SafeInput.getNonZeroLenString(in, "Enter the Product Name: ");
            String description = SafeInput.getNonZeroLenString(in, "Enter the Description: ");
            double cost = SafeInput.getRangedDouble(in, "Enter the Cost: ", 0, 10000);

            String productRec = ID + ", " + name + ", " + description + ", " + cost;
            products.add(productRec);

            done = SafeInput.getYNConfirm(in, "Are you done?");
        } while (!done);

        try (OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out))) {

            for (String p : products) {
                writer.write(p, 0, p.length());
                writer.newLine();
            }
            System.out.println("Product data file written successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
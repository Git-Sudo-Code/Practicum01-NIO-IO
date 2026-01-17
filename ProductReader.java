import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import static java.nio.file.StandardOpenOption.CREATE;

public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec = "";
        ArrayList<String> lines = new ArrayList<>();

        try {
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();
                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                while (reader.ready()) {
                    rec = reader.readLine();
                    lines.add(rec);
                }
                reader.close();
                System.out.println("Product file read successfully!\n");

                // --- Product Table Header ---
                System.out.printf("%-8s %-15s %-30s %-10s\n", "ID#", "Name", "Description", "Cost");
                System.out.println("======================================================================");

                for (String l : lines) {
                    String[] fields = l.split(",");
                    if (fields.length == 4) {
                        String id = fields[0].trim();
                        String name = fields[1].trim();
                        String desc = fields[2].trim();
                        double cost = Double.parseDouble(fields[3].trim());

                        // Using printf to line everything up nicely
                        System.out.printf("%-8s %-15s %-30s %-10.2f\n", id, name, desc, cost);
                    }
                }
            } else {
                System.out.println("No file selected. Run again.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
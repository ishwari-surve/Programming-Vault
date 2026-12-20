/*
===============================================================================
Program Name    : File Copy Using FileInputStream and FileOutputStream
Program Number  : 031
Description     : Copies the contents of a source file into a destination file
                  using byte streams.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class program003 {

    public static void main(String[] args) {
      String sourceFile = "source.txt";
        String destinationFile = "destination.txt";

        // Create a source file with sample content
        try (FileOutputStream writer = new FileOutputStream(sourceFile)) {

            String content = "Java File Handling\n"
                    + "File copying using byte streams.\n"
                    + "Learning FileInputStream and FileOutputStream.";

            writer.write(content.getBytes());

        } catch (IOException e) {
            System.out.println("Error creating source file: " + e.getMessage());
            return;
        }

      // Copy data from source file to destination file
        try (
            FileInputStream reader = new FileInputStream(sourceFile);
            FileOutputStream writer = new FileOutputStream(destinationFile)
        ) {

            int data;

            while ((data = reader.read()) != -1) {
                writer.write(data);
            }
          System.out.println("File copied successfully.");
            System.out.println("Source File      : " + sourceFile);
            System.out.println("Destination File : " + destinationFile);

        } catch (IOException e) {
            System.out.println("Error copying file: " + e.getMessage());
        }
    }
}

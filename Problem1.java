import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Problem1 {

    public static List<String> getNextLinesUntilTwoBlanks(Scanner scanner) {

        // Create an array list to hold all the lines.
        ArrayList<String> lines = new ArrayList<>();

        // Read lines until two blank lines are submitted.
        int blankCount = 0;
        while (blankCount < 2) {

            // Read and put the next line in our list.
            String nextLine = scanner.nextLine().strip();
            lines.add(nextLine);

            // Increment or reset our blank line counter.
            if (nextLine.equals("")) {
                blankCount += 1;
            } else {
                blankCount = 0;
            }
        }

        // Remove the extra blank lines at the end.
        lines.removeLast();
        lines.removeLast();

        return lines;
    }

    public static void main(String[] args) throws FileNotFoundException {
        Readme readme = new Readme();
        String filename; //defining variable for filename
        try (Scanner scanner = new Scanner(System.in)) {

            // Read the filename.
            System.out.print("Enter a filename: ");
            readme.setTitle(scanner.nextLine());

            // Read the description.
            System.out.println("Enter a project description, with two blank" +
                    " lines to signify you're done at the end:");

            List<String> descriptionLines = getNextLinesUntilTwoBlanks(scanner);
            readme.setDescription(descriptionLines);

            // Read the requirements.
            System.out.println("Enter the requirements to build the project," +
                    " with two blank lines at the end.");
            List<String> requirements = getNextLinesUntilTwoBlanks(scanner);
            readme.setRequirements(requirements);

            // Read the command to run the project.
            System.out.println("Type the command to run the project: ");
            String command = scanner.nextLine().strip();
            readme.setCommand(command);

            // Sets the file name for the README file
            System.out.print("Type a file name for the README file: ");
            filename = scanner.nextLine().strip();
   
        }

        File readmeFile = new File(filename + ".md");
        try (PrintWriter printWriter = new PrintWriter(readmeFile)) {
            printWriter.print(readme);
            System.out.println("Saved to " + readmeFile.getName());
        }
    }
}

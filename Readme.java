import java.util.List;

/**
 * Class that represents a readme file.
 *
 * @author Dasker <dtmasker@mtu.edu>
 */
public class Readme {
    
<<<<<<< HEAD
    private String title;
=======
    private String filename;
>>>>>>> c46eda83280ed441838d4a42dab0cd030df8559b
    private String description;
    private List<String> requirements;
    private String command;

    /**
     * Get the title of the readme.
     *
     * @return the title
     */
    public String getTitle() {
<<<<<<< HEAD
        return title;
=======
        return filename;
>>>>>>> c46eda83280ed441838d4a42dab0cd030df8559b
    }

    /**
     * Set the title of the readme.
     *
     * @param title the new title
     */
<<<<<<< HEAD
    public void setTitle(String title) {
        this.title = title;
=======
    public void setTitle(String filename) {
        this.filename = filename;
>>>>>>> c46eda83280ed441838d4a42dab0cd030df8559b
    }

    /**
     * Get the description of the readme
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set the description of the readme
     *
     * @param description the new description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Set the description of the readme using a list of lines
     *
     * @param descriptionLines the list of lines for the description
     */
    public void setDescription(List<String> descriptionLines) {
        String description = null;
        for (String line : descriptionLines) {
            if (description == null) {
                description = line;
            } else {
                description = String.format("%s\n%s", description, line);
            }
        }
        if (description == null) {
            description = "";
        }
        this.description = description;
    }

    /**
     * Set the requirements of the readme.
     *
     * @param requirements the new list of requirements
     */
    public void setRequirements(List<String> requirements) {
        this.requirements = requirements;
    }

    /**
     * Get the requirements of the readme
     *
     * @return the requirements
     */
    public List<String> getRequirements() {
        return requirements;
    }

    /**
     * Set the command to run the project of the readme.
     *
     * @param command the new command
     */
    public void setCommand(String command) {
        this.command = command;
    }

    /**
     * Get the run command of the readme
     *
     * @return the command
     */
    public String getCommand() {
        return command;
    }

    @Override
    public String toString() {
        String output = "";
<<<<<<< HEAD
        output += String.format("# %s\n\n", title);
=======
        output += String.format("# %s\n\n", filename);
>>>>>>> c46eda83280ed441838d4a42dab0cd030df8559b
        output += String.format("%s\n\n", description);
        output += String.format("## Requirements:\n\n");
        for (String requirement : requirements) {
            output += String.format("- %s\n", requirement);
        }
        output += String.format("\n## Running:\n\nRun with the command `%s`",
                                        command);
        return output;
    }
}

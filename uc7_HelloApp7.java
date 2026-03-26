public class uc7_HelloApp7 {

    public static void main(String[] args) {

        String message;

        // Check if no arguments are provided
        if (args.length == 0) {
            message = "World";
        } else {
            // Join all names with ", "
            message = String.join(", ", args);
        }

        // Print greeting
        System.out.println("Hello, " + message + "!");
    }
}
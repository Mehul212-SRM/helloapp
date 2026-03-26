public class uc4_HelloApp4 {

    public static void main(String[] args) {

        String message;

        // Check if arguments are provided
        if (args.length > 0) {

            // Join all names with comma and space
            StringBuilder nameBuilder = new StringBuilder();

            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);

                // Add comma only between names
                if (i < args.length - 1) {
                    nameBuilder.append(", ");
                }
            }

            message = nameBuilder.toString();

        } else {
            // Default value
            message = "World";
        }

        // Print greeting
        System.out.println("Hello, " + message + "!");
    }
}
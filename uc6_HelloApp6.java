public class uc6_HelloApp6 {

    public static void main(String[] args) {

        String message;

        // Case 1: No arguments
        if (args.length == 0) {
            message = "World";
        } else {

            StringBuilder nameBuilder = new StringBuilder();

            // Enhanced for loop
            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }

            // Remove trailing ", "
            if (nameBuilder.length() > 0) {
                message = nameBuilder.substring(0, nameBuilder.length() - 2);
            } else {
                message = "World";
            }
        }

        // Print greeting
        System.out.println("Hello, " + message + "!");
    }
}
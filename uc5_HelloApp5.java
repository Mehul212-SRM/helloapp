public class uc5_HelloApp5 {

    public static void main(String[] args) {

        String message;

        // Check if no arguments are provided
        if (args.length == 0) {
            message = "World";
        } else {

            StringBuilder nameBuilder = new StringBuilder();
            int count = 0;

            // Enhanced for loop
            for (String name : args) {
                nameBuilder.append(name);

                // Avoid trailing comma
                if (count < args.length - 1) {
                    nameBuilder.append(", ");
                }
                count++;
            }

            message = nameBuilder.toString();
        }

        // Print final greeting
        System.out.println("Hello, " + message + "!");
    }
}
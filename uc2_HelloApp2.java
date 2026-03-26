public class uc2_HelloApp2 {
    public static void main(String[] args) {
        
        // Check if at least one argument is passed
        if (args.length > 0) {
            String name = args[0];
            System.out.println("Hello, " + name + "!");
        } else {
            // Default message
            System.out.println("Hello, World!");
        }
    }
}
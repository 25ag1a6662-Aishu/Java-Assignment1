import java.util.Scanner;

public class TextNormalizer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input: ");
        String str = sc.nextLine();

        str = str.trim();

        if (str.isEmpty()) {
            System.out.println("Output: EMPTY_STRING");
            return;
        }

        if (str.equalsIgnoreCase("admin")) {
            System.out.println("Output: RESERVED_WORD");
            return;
        }
        str = str.replace("_", " ");
        if (str.toLowerCase().startsWith("temp") &&
            str.toLowerCase().endsWith("user")) {

            str = str.concat("_FLAGGED");
        }
        System.out.println("Output: " + str);
    }
}

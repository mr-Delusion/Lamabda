import java.util.ArrayList;
import java.util.Scanner;

public class L {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Initialize a String ArrayList
        ArrayList<String> names = new ArrayList<>();

        // 2. Take few name inputs from user
        System.out.print("How many names do you want to enter? ");
        int count = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < count; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names.add(sc.nextLine());
        }

        // Name to search
        System.out.print("Enter the name to search: ");
        String target = sc.nextLine();

        // 3. Use forEach + lambda with a conditional
        names.forEach(name -> {
            if (name.equalsIgnoreCase(target)) {
                System.out.println("Eureka");
            }
        });

        sc.close();
    }
}

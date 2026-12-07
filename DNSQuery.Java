import java.net.InetAddress;
import java.util.Scanner;

public class DNSQuery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== SIMPLE DNS QUERY TERMINAL ===");
        System.out.println("Type a domain (google.com) or IP (8.8.8.8)");
        System.out.println("Type 'exit' to quit");
        System.out.println("-----------------------------------");

        while (true) {
            System.out.print("\nEnter domain / IP > ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }
            if (input.isEmpty()) continue;

            try {
                // This is the DNS Query - Java asks the DNS Server
                InetAddress[] addresses = InetAddress.getAllByName(input);

                System.out.println("DNS Query for: " + input);
                for (InetAddress addr : addresses) {
                    System.out.println("  Host Name: " + addr.getHostName());
                    System.out.println("  IP Address: " + addr.getHostAddress());
                    System.out.println("  --------------------");
                }
            } catch (Exception e) {
                System.out.println("ERROR: Cannot resolve " + input + " - Check spelling or internet");
            }
        }
        sc.close();
    }
}

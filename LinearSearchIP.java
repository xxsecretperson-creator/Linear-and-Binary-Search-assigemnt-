import java.util.Scanner;

public class LinearSearchIP {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] ipAddresses = {
                "192.168.1.15",
                "192.168.1.10",
                "192.168.1.25",
                "192.168.1.12",
                "192.168.1.20"
        };

        System.out.print("Enter IP address: ");
        String searchIP = sc.nextLine();

        int position = -1;

        for (int i = 0; i < ipAddresses.length; i++) {
            if (ipAddresses[i].equals(searchIP)) {
                position = i;
                break;
            }
        }

        if (position != -1) {
            System.out.println("Device found!");
            System.out.println("IP Address: " + searchIP);
            System.out.println("Position: " + (position + 1));
        } else {
            System.out.println("Device not found in the network");
        }

        sc.close();
    }
}
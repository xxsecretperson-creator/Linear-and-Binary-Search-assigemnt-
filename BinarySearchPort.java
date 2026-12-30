import java.util.Scanner;

public class BinarySearchPort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] ports = {21, 22, 25, 53, 80, 110, 143, 443, 3306};

        System.out.print("Enter port number: ");
        int searchPort = sc.nextInt();

        int low = 0;
        int high = ports.length - 1;
        int position = -1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (ports[mid] == searchPort) {
                position = mid;
                break;
            } else if (searchPort > ports[mid]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (position != -1) {
            System.out.println("Port found!");
            System.out.println("Port Number: " + ports[position]);
            System.out.println("Position: " + (position + 1));
        } else {
            System.out.println("Port not found");
        }

        sc.close();
    }
}
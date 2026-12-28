import java.util.Scanner;
 public class ParkingFee { static int
calculateParkingFee(int hours) { if (hours <= 2) { return hours * 20; }
else if (hours <= 5) { return 2 * 20 + (hours - 2) * 15; } else { return
2 * 20 + 3 * 15 + (hours - 5) * 10; } }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hours = sc.nextInt();
        System.out.println("Parking Fee: " + calculateParkingFee(hours));
        sc.close();
    }

}

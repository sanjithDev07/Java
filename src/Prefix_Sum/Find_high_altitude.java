package Prefix_Sum;

import java.util.Scanner;

    public class Find_high_altitude {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter array size: ");
            int n = sc.nextInt();

            int[] gain = new int[n];

            System.out.println("Enter array elements:");
            for (int i = 0; i < n; i++) {
                gain[i] = sc.nextInt();
            }

            int altitude = 0;
            int maxAltitude = 0;

            for (int i = 0; i < n; i++) {
                altitude += gain[i];
                maxAltitude = Math.max(maxAltitude, altitude);
            }

            System.out.println("Highest Altitude: " + maxAltitude);

            sc.close();
        }
    }


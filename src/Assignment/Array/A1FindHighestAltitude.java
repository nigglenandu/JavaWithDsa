package Assignment.Array;

import static java.lang.Math.max;

class A1FindHighestAltitude {

    public int largestAltitude(int[] gain) {
        int altitude = 0;
        int highest = 0;

        for (int i = 0; i < gain.length; i++) {
            altitude = altitude + gain[i];

            if (altitude > highest) {
                highest = altitude;
            }
        }

//        for (int i = 0; i < gain.length; i++) {
//            altitude += gain[i];
//            highest = Math.max(highest, altitude);
//        }

        return highest;
    }

    public static void main(String[] args) {

        A1FindHighestAltitude obj = new A1FindHighestAltitude();

        int[] gain = {-5, 1, 5, 0, -7};

        int result = obj.largestAltitude(gain);

        System.out.println("Highest Altitude: " + result);
    }
}

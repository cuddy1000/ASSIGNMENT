// Cis/csc/23/113
// Lado Collins Nanchip
//computing and Information System

/**
 * A simple class to convert a total number of seconds into hours, minutes, and seconds.
 */

public class Time {
    public static void main(String[] args) {
        int totalSeconds = 10000;

        int hours   = totalSeconds / 3600;            // whole hours
        int minutes = (totalSeconds % 3600) / 60;     // leftover → whole minutes
        int seconds = totalSeconds % 60;              // leftover seconds

        System.out.println(totalSeconds + " seconds = "
                + hours + " h " + minutes + " min " + seconds + " s");
    }
}

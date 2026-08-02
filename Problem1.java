/*class Program1 {

    static void checkDuplicateSeats(int[] seatNumbers) {

        boolean found = false;

        for (int i = 0; i < seatNumbers.length; i++) {
            for (int j = i + 1; j < seatNumbers.length; j++) {
                if (seatNumbers[i] == seatNumbers[j]) {
                    System.out.println("Duplicate Seat Number Found: " + seatNumbers[i]);
                    found = true;
                }
            }
        }

        if (found == false) {
            System.out.println("No Duplicate Seats Found");
        }
    }

    public static void main(String[] args) {

        int[] seats = {101, 102, 103, 102, 105};

        checkDuplicateSeats(seats);
    }
}*/
public class Problem2{

    static void checkTypingAccuracy(String original, String typed) {

        int match = 0;
        int first = -1;

        for (int i = 0; i < original.length(); i++) {

            if (original.charAt(i) == typed.charAt(i)) {
                match++;
            } else if (first == -1) {
                first = i;
            }
        }

        double accuracy = (match * 100.0) / original.length();

        System.out.println("Matched = " + match);
        System.out.println("Accuracy = " + accuracy + "%");

        if (first == -1)
            System.out.println("No Mismatch");
        else
            System.out.println("First Mismatch at Position " + (first + 1));
    }

    public static void main(String[] args) {

        checkTypingAccuracy("hello world", "hello worlt");
    }
}
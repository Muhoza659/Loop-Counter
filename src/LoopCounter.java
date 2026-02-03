import java.util.Scanner;

public class LoopCounter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter start number: ");
        int start = scanner.nextInt();

        System.out.print("Enter end number: ");
        int end = scanner.nextInt();

        System.out.println("Choose option:");
        System.out.println("1 - Count Up");
        System.out.println("2 - Count Down");
        System.out.println("3 - Count Even Numbers");

        int option = scanner.nextInt();

       loopSelector(option, start, end);

        scanner.close();
    }

    public static void countUp(int start, int end) {
        if (start > end) {
            System.out.println("Invalid range");
            return;
        }

        for (int i = start; i <= end; i++) {
            System.out.println(i);
        }
    }

    public static void countDown(int start, int end) {
        if (start < end) {
            System.out.println("Invalid range");
            return;
        }

        int i = start;
        while (i >= end) {
            System.out.println(i);
            i--;
        }
    }

    public static int countEvenNumbers(int start, int end) {
        int count = 0;

        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static void loopSelector(int option, int start, int end) {
        switch (option) {
            case 1:
                countUp(start, end);
                break;

            case 2:
                countDown(start, end);
                break;

            case 3:
                int result = countEvenNumbers(start, end);
                System.out.println("Number of even numbers: " + result);
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}

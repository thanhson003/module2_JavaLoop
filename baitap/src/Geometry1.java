import java.util.Scanner;

public class Geometry1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1. Print the rectangle");
        System.out.println("2. Print the square triangle");
        System.out.println("3. Print an inverted right triangle");
        System.out.println("4. Print isosceles triangle ");
        System.out.println("5. Exit");
        System.out.println("Enter your choice: ");
        int choice = input.nextInt();
        System.out.println("-----------------------------");

        switch (choice) {
            case 1:
                System.out.println("hình chữ nhật");
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 7; j++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
                break;
            case 2:
                System.out.println("tam giác vuông");
                for (int i = 1; i <= 5; i++) {
                    for (int j = 1; j <= i; j++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
                break;
            case 3:
                System.out.println("tam giác vuông ngược");
                for (int i = 5; i >= 1; i--) {
                    for (int j = 1; j <= i; j++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
                break;
            case 4:
                System.out.println("tam giác cân");
                int height = 5;

                for (int i = 1; i <= height; i++) {
                    for (int j = height; j > i; j--) {
                        System.out.print("  ");
                    }
                    for (int k = 1; k <= (2 * i - 1); k++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
                break;
            case 5:
                System.exit(0);
            default:
                System.out.println("No choice");
        }
    }
}

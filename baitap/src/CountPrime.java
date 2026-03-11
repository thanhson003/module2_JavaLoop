import java.util.Scanner;

public class CountPrime {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = input.nextInt();

        int count = 0;
        int N=2;
        while(count < number) {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(N); i++) {
                if(N % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if(isPrime) {
                count++;
                System.out.print(N + " ");
            }
            N++;
        }
    }
}

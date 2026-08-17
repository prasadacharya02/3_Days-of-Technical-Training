import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of elements:");
        int N = sc.nextInt();
        int[] arr = new int[N];
        System.out.println("Enter the elements:");
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        int max = arr[0];
        int min = arr[0];
        for (int i = 0; i < N; i++) {
            sum = sum + arr[i];
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Sum = " + sum);
        System.out.println("Max = " + max);
        System.out.println("Min = " + min);
        System.out.print("Reversed = [");
        for (int i = N - 1; i >= 0; i--) {
            System.out.print(arr[i]+ " ");
        }
        System.out.println("]");
    }
}
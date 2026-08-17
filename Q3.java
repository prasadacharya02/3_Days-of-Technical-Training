import java.util.Scanner;
class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size: ");
        int n = sc.nextInt();
        String[] names = new String[n];
        double[] marks = new double[n];
        double total = 0;
        double highest = 0;34
        String topper = "";
        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            names[i] = sc.next();
            System.out.print("Enter marks: ");
            marks[i] = sc.nextDouble();
            total = total + marks[i];
            if (marks[i] > highest) {
                highest = marks[i];
                topper = names[i];
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.printf("Student name: %s, Marks: %.2f%n",
                    names[i], marks[i]);
        }
        double avg = total / n;
        System.out.println("\nTopper: " + topper);
        System.out.printf("Average: %.2f%n", avg);
        sc.close();
    }
}
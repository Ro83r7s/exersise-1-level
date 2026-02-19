import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);
        System.out.println("Please enter values a b c to calculate sum, average" +
                " and subtraction:");
        System.out.print("Enter value a: ");
        int a = input.nextInt();
        System.out.print("Enter value b: ");
        int b = input.nextInt();
        System.out.print("Enter value c: ");
        int c = input.nextInt();

        double avgResult = avg(a, b, c);
        System.out.println("Avg is " + avgResult);

        input.close();
    }
    public static int sum(int a, int b, int c){
        return a + b + c;
    }
    public static double avg(int a, int b, int c){
        int total = sum(a, b, c);
        return total / 3.0;
    }
}

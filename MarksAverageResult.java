import java.util.Scanner;

public class MarksAverageResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int mark1, mark2, mark3;
        int total;
        double average;

        
        mark1 = sc.nextInt();
        mark2 = sc.nextInt();
        mark3 = sc.nextInt();

        
        total = mark1 + mark2 + mark3;
        average = total / 3.0;

        
        System.out.println("Mark1:" + mark1);
        System.out.println("Mark2:" + mark2);
        System.out.println("Mark3:" + mark3);

        System.out.println("Total :" + total);
        System.out.println("Average:" + average);

        // Check result
        if(mark1 >= 35 && mark2 >= 35 && mark3 >= 35) {
            System.out.println("Result:Pass");
        } else {
            System.out.println("Result:Fail");
        }

        sc.close();
    }
}
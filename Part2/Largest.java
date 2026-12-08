package Part2;

import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number : ");
        int n = sc.nextInt();

        int largest = 0;

        while(n > 0)
        {
            int digit = n%10;
        if(digit > largest)
        {
            largest =digit;
        }
        n=n/10;
        }
        System.out.println(largest);
    }
}

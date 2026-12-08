package Part2;

import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a digit : ");
        int num = sc.nextInt();

        int count =0;
        while(num>0)
        {
            count++;
            num=num/10;
        }
        System.out.println(count);
    }
}

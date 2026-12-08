package W3D2T4C_A.Part1;

import java.util.Scanner;

public class PrimeOpt {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter  number : ");
        int n = sc.nextInt();

        boolean prime = true;

            if(n <= 1)
            {
                prime = false;
            }
            else
            {
                for(int i=2; i<=Math.sqrt(n); i++)
                {
                    if(n%i==0)
                    {
                        prime=true;
                        break;
                    }
                }
            }
            if(prime)
            {
                System.out.println("prime");
            }
            else
            {
                System.out.println("Not a Prime");
            }
        
    }
}

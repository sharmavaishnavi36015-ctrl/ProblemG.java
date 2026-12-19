package Sheet1;

import java.util.Scanner;
public class ProblemG {
     public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
 
        long N = sc.nextLong();
 
        System.out.print(N * (N + 1) / 2);
    }
}

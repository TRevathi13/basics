package problems;

import java.util.Scanner;

public class chefanddolls {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int res=0;
            for(int i=0;i<n;i++){
                int doll=sc.nextInt();
                res=res^doll;
            }
            System.out.println(res);
        }
    }
}

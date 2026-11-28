package Arrays;

import java.util.Scanner;

public class FindUniqueElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();

            for(int i=0;i<n;i++){
                int count=1;
                for(int j=0;j<n;j++){
                    if(a[i]==a[j]){
                        count++;
                    }
                }
                if(count==1){
                    System.out.println(a[i]);
                }
            }
        }
    }
}

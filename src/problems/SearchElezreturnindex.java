package problems;

import java.util.Scanner;

public class SearchElezreturnindex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int index=-1;
            int key=sc.nextInt();
            for(int i=0;i<n;i++){
                if(a[i]==key){
                    index=i;
                    break;
                }
            }
            System.out.println(index);

        }
    }
}

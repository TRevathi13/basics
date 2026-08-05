package problems;

import java.util.Scanner;

public class ArrayFirstOccurance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int key = sc.nextInt();

            int low=0;
            int high=n-1;
            int ans=-1;

            while(low<=high){
                int mid=low+(high-low)/2;

                if(a[mid]==key){
                    ans=mid;
                    high=mid-1;
                }else if(key>a[mid]){
                    low=mid+1;
                }else{
                    high=mid-1;
                }
            }
            System.out.println(ans);

        }
    }
}

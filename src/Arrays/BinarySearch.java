package Arrays;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int key=sc.nextInt();
            int low=0;
            int high=n-1;
            int index=-1;
            while(low<=high){
                int mid=(low+high)/2;
                if(a[mid]==key){
                    index=mid;
                    break;
                }else if(a[mid]<key){
                    low=mid+1;
                }else{
                    high=mid-1;
                }

            }
            System.out.println(index);

        }
    }
}

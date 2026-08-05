package problems;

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

            int left=0;
            int right=n-1;
            int index=-1;
            while(left<=right){
                int mid=left+(right-left)/2;

                if(a[mid]==key) {
                    index = mid;
                    break;
                }
                else if(key>a[mid]){
                    left=mid+1;
                }else{
                    right=mid-1;
                }
            }
            System.out.println(index);
        }
    }
}

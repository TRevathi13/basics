package Arrays;

import java.util.Scanner;
import java.util.Arrays;

public class move_negative_and_positive {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int[] a=new int[n];

            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            int left=0;
            int right=n-1;

            while(left<=right){
                if(a[left]<0){
                    left++;
                }else if(a[right]>=0){
                    right--;
                }else{
                    int temp=a[left];
                    a[left]=a[right];
                    a[right]=temp;

                    left++;
                    right--;
                }
            }
            System.out.println(Arrays.toString(a));
        }
    }
}

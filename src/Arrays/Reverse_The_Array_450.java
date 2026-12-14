package Arrays;
import java.util.* ;
import java.io.*;
import java.util.ArrayList;
public class Reverse_The_Array_450 {
    public static void reverseArray(ArrayList<Integer> arr, int m){
        int left=m+1;
        int right=arr.size()-1;
        while(left<right){
            int temp=arr.get(left);
            arr.set(left,arr.get(right));
            arr.set(right, temp);
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int m=sc.nextInt();

            ArrayList<Integer> arr=new ArrayList<>();
            for(int i=0;i<n;i++){
                arr.add(sc.nextInt());
            }
            reverseArray(arr,m);
            System.out.println(arr);
        }
    }

}



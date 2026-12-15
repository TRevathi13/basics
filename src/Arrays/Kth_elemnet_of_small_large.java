package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Kth_elemnet_of_small_large {
    public static ArrayList<Integer> kthSmallLarge(ArrayList<Integer> arr, int n, int k) {
        Collections.sort(arr);

        int small=arr.get(k-1);
        int large=arr.get(n-k);
        ArrayList<Integer> res=new ArrayList<>();
        res.add(small);
        res.add(large);
        return res;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }

        System.out.println(kthSmallLarge(arr,n,k));

    }
}

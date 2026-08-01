package problems;

import java.util.HashSet;
import java.util.Scanner;

public class devuandhisfriendship {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int[] a=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            HashSet<Integer> st=new HashSet<>();
            for(int i=0;i<n;i++){
                st.add(a[i]);
            }
            System.out.println(st.size());
        }

    }
}

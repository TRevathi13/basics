package Arrays;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class count_union_and_intersection_elements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int m=sc.nextInt();

            int[] a=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            int[] b=new int[m];
            for(int i=0;i<m;i++){
                b[i]=sc.nextInt();
            }

            HashSet<Integer> set=new HashSet<>();

            int common=0;
            for(int num: a){
                set.add(num);
            }

            for(int num: b){
                if(set.contains(num)){
                    common++;
                }
                set.add(num);
            }
            ArrayList<Integer> res=new ArrayList<>();
            res.add(common);
            res.add(set.size());

            System.out.println(res.get(0)+" "+res.get(1));
        }
    }
}

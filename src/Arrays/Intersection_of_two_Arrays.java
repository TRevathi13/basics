package Arrays;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;

public class Intersection_of_two_Arrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[] a=new int[n];
        int[] b=new int[m];

        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }

        for(int j=0;j<m;j++){
            b[j]=sc.nextInt();
        }

        ArrayList<Integer> res=new ArrayList<>();

        Arrays.sort(a);
        Arrays.sort(b);

        int i=0, j=0, k=0;
        while(i<n && j<m){
            if(a[i]==a[j]){
                res.add(a[i]);
                i++;
                j++;
                k++;
            }
            else if(a[i]<b[j]){
                i++;
            }else{
                j++;
            }
        }
        int[] ans=new int[res.size()];
        for(int x=0;x<res.size();x++){
            ans[x]=res.get(x);
            System.out.print(ans[x]+" ");
        }

    }
}

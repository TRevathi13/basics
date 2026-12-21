package Arrays;

import java.util.*;

public class Minimize_the_difference {
    public static int minimize(int[] a,int k){
        int n=a.length;
        if(n==1){
            return 0;
        }
        Arrays.sort(a);
        int ans=a[n-1]-a[0];

        int small=a[0]+k;
        int large=a[n-1]-k;

        for(int i=1;i<n;i++){
            if(a[i]-k<0){
                continue;
            }
            int min=Math.min(small, a[i]-k);
            int max=Math.max(large,a[i-1]+k);
            ans=Math.min(ans,max-min);
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();

            int[] a=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            System.out.println(minimize(a, k));
        }
    }
}

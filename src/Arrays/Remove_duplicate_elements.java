package Arrays;

import java.util.Scanner;

public class Remove_duplicate_elements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n=sc.nextInt();
            int[] a=new int[n];

            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }

            int j=0;
            for(int i=1;i<n;i++){
                if(a[i]!=a[j]){
                    j++;
                    a[j]=a[i];

                }
            }
            for(int k=0;k<j;k++){
                System.out.print(a[k]+" ");
            }
            System.out.println(j+1);
        }
    }
}

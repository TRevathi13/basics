package Arrays;

import java.util.Scanner;

public class Alternative_pos_and_neg_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];

        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int[] res=new int[n];
        int p=0, q=1;
        for(int i=0;i<n;i++){
            if(a[i]>=0) {
                if (p < n) {
                    res[p] = a[i];
                    p += 2;
                }
            }else{
                    if(q<n){
                        res[q]=a[i];
                        q+=2;
                    }
                }
            }
        for(int i=0;i<n;i++) {
            System.out.print(res[i] + " ");
        }
    }
}

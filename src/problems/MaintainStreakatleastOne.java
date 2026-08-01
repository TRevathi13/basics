package problems;

import java.util.Scanner;

public class MaintainStreakatleastOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];
            int[] b=new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for(int i=0;i<n;i++){
                b[i]=sc.nextInt();
            }

            int omcount=0, ommaxcount=0;
            for(int i=0;i<n;i++){
                if(a[i]>0){
                    omcount++;
                    ommaxcount=Math.max(omcount, ommaxcount);
                }else{
                    omcount=0;
                }
            }

            int addycount=0, addymaxcount=0;
            for(int i=0;i<n;i++){
                if(b[i]>0){
                    addycount++;
                    addymaxcount=Math.max(addycount, addymaxcount);
                }else{
                    addycount=0;
                }
            }

            if(ommaxcount>addymaxcount){
                System.out.println("Om");
            }else if(addymaxcount>ommaxcount){
                System.out.println("Addy");
            }else{
                System.out.println("Draw");
            }


        }
    }

}

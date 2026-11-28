package Arrays;

import java.util.Scanner;
public class CheckEleExist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();

            int ele=sc.nextInt();
            boolean isfound=false;
            for(int i=0;i<n;i++){
                if(a[i]==ele){
                    isfound=true;
                    break;
                }
            }
            if(isfound){
                System.out.println("ele found");
            }else{
                System.out.println("ele not found");
            }
        }
    }

}

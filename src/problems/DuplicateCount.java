package problems;

import java.util.HashSet;
import java.util.Scanner;

public class DuplicateCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            /*
            Arrays.sort(a);
            int duplicate=-1;
            for(int i=1;i<n;i++){
                if(a[i-1]==a[i]){
                    duplicate=a[i];
                    break;
                }
            }
            System.out.println(duplicate);*/

            HashSet<Integer> set= new HashSet<>();
            int duplicate=-1;
            for(int i=0;i<n;i++){
                if(set.contains(a[i])){
                    duplicate=a[i];
                    break;
                }
                set.add(a[i]);
            }
            System.out.println(duplicate);
        }
    }
}

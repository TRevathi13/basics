package Strings;

import java.util.Scanner;

public class Rotate_String {
    static boolean canRoate(String s, String g){
        String res=s+s;

        if(res.contains(g)){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            String g=sc.nextLine();
            System.out.println(canRoate(s,g));
        }
    }
}

package Strings;

import java.util.Scanner;

public class check_whether_string_only_digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();

            boolean isdigit=true;
            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                if(ch < '0' && ch >'9'){
                    isdigit=false;
                    break;
                }
            }
            if(isdigit){
                System.out.println("string contain only digits");
            }else{
                System.out.println("not only digits");
            }

        }
    }
}

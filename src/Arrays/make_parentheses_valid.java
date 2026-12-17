package Arrays;

import java.util.Scanner;

public class make_parentheses_valid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s=sc.next();
            int open=0;
            int intersection=0;
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)=='('){
                    open++;
                }else{
                    if(open>0){
                        open--;
                    }else{
                        intersection++;
                    }
                }
            }
            System.out.println(open+intersection);
        }
    }
}

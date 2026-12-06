package Strings;

import java.util.Scanner;

public class Happy_and_String {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s=sc.nextLine();
            int count=0;
            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);

                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                    count++;
                    if(count>2){
                        System.out.println("Happy");
                        break;
                    }
                }
                else{
                    count=0;
                }
            }
            if(count<3){
                System.out.println("Sad");
            }
        }
    }
}

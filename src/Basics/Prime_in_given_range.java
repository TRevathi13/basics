package Basics;

import java.util.Scanner;

public class Prime_in_given_range {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int s=sc.nextInt();
        int e=sc.nextInt();



        for(int n=s;n<e;n++){
            boolean isprime=true;

            if(n<2){
                isprime=false;
            }
            for(int i=2;i<Math.sqrt(n);i++){
                if(n%i==0){
                    isprime=false;
                    break;
                }
            }
            if(isprime){
                System.out.print(n+" ");
            }
        }


    }

}

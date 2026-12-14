package Arrays;

import java.util.Scanner;

public class Prefix_sum {
    int[] prefixsum;
    public Prefix_sum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i - 1];
        }
        prefixsum = nums;
    }
    public int sumRange(int l, int r){
        if(l==0){
            return prefixsum[r];
        }else{
            return prefixsum[r]-prefixsum[l-1];
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n=sc.nextInt();
        System.out.print("Enter Array elemets: ");
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        Prefix_sum obj=new Prefix_sum(nums);
        System.out.println("Enter queries: ");
        int q=sc.nextInt();
        for(int i=0;i<q;i++){
            System.out.println("Enter left and right: ");
            int l=sc.nextInt();
            int r=sc.nextInt();
            System.out.println(obj.sumRange(l,r));
        }
    }
}

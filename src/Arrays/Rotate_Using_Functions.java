package Arrays;

import java.util.Scanner;

public class Rotate_Using_Functions {
    static void rotate(int nums[],int k){
        int n=nums.length; //using ArrayList use size()
        k=k%n;

        reverse(nums,0,k-1);
        reverse(nums, k,n-1);
        reverse(nums,0,n-1);

    }
    static void reverse(int nums[], int start,int end){

        while(start<end){
            int temp=nums[start]; //arr.get(left)
            nums[start]=nums[end];//arr.set(left, arr.get(right))
            nums[end]=temp;       // arr.set(left,right)
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] nums=new int[n];

        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        rotate(nums ,k);

        for(int i=0;i<n;i++){
            System.out.print(nums[i]+" ");
        }

    }
}

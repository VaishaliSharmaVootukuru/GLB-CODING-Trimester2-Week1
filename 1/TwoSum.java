import java.util.Scanner;
class TwoSum {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int nums[]=new int [size];

        for (int i=0;i<size;i++){
            nums[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        for (int i=0;i<size;i++){
            for (int j=0;j<size;j++){
                if (nums[i]+nums[j]==target){
                    System.out.println("The indices: nums["+i+" "+j+"]");
                }
            }
        }

        sc.close();
    }
}

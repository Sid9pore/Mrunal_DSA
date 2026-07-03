import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        for (int i=0;i<nums.length; i++){
            int result= target-nums[i];
            for(int j=i+1;j<nums.length;j++){
                if(result==nums[j]){
                    return new int[] {i,j};
                }
            }
        }
        return new int[] {};
    }
    public static void main(String[] args){
        int[] c={2,7,11,9};
       TwoSum t= new TwoSum();
       int[] result= t.twoSum(c,9);
       for(int n:result){
           System.out.print(n+ " ");
       }
    }
}

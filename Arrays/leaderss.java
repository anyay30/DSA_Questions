import java.util.ArrayList;
import java.util.Collections;

 public class leaderss {
    public static ArrayList<Integer> leaders(int[] nums) {
        ArrayList<Integer> ans=new ArrayList<>();
        int max=nums[nums.length-1];
        ans.add(nums[nums.length-1]);
        for(int i=nums.length-2;i>=0;i--){
            if(nums[i]>max){
                ans.add(nums[i]);
                max=nums[i];
            }
        }
        return ans;
    }
    public static void main(String args[]){
        //int n=nums.size;
        int []nums={16, 17, 4, 3, 5, 2};
        ArrayList<Integer> ans= leaders(nums);

        Collections.sort(ans,Collections.reverseOrder());
        for(int i=0;i<ans.size();i++){
            System.out.println(ans.get(i)+" ");
        }
    }
}
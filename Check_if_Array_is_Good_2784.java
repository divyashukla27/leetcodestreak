public class Check_if_Array_is_Good_2784 {
    class Solution {
        public boolean isGood(int[] nums) {
            int sizenums=nums.length;
            sort(nums);
            for(int i=0;i<sizenums-1;i++){
                if(nums[i]!=i+1){
                    return false;
                }
            }
            if(nums[sizenums-1]!=sizenums-1){
                return false;
            }
            return true;
        }
        public void sort(int[]nums){
            boolean swapped;
            for(int i=0;i<nums.length-1;i++){
                swapped=false;
                for(int j=0;j<nums.length-i-1;j++){
                    if(nums[j]>nums[j+1]){
                        int temp=nums[j];
                        nums[j]=nums[j+1];
                        nums[j+1]=temp;
                        swapped=true;
                    }
                }
                if(swapped==false)break;
            }
        }
    }
}

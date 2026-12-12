class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int check = nums[0] + nums[1] + nums[2];
        int k = nums.length;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            int l = i+1;
            int r = k-1;

            while(l < r){
                int sum = nums[i] + nums[l] + nums[r];
                int diff = Math.abs(target - sum);
                if(sum == target){
                    return sum;
                }
                if(diff < Math.abs(target - check)){
                    check = sum;
                }
                if(sum < target){
                    l++;
                }
                else{
                    r--;
                }
            }
        }
        return check;
    }
}
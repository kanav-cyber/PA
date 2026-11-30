class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int l = 0;
        int len = 0;
        int mx_len = 0;
        int sum = 0;
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            if(nums[i] == 0){
                nums[i] = -1;
            }
        }
        for(int r = 0;r<nums.length;r++){
            sum += nums[r];
            if(map.containsKey(sum)){
                len = r - map.get(sum);
                mx_len = Math.max(mx_len,len);
            }else{
                map.put(sum,r);
            }
        }
        return mx_len;
    }
}
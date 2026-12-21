class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int jumps =0;
        int curEnd =0;
        for(int i =0;i<n-1;i++){
             if (i + nums[i] >= n - 1) {
                jumps++;
                break;
            }
            int j =1;
            int curMax=0;
            while(i+j<n && j <= nums[i]){
                if(i+j+nums[i+j]>curMax){
                    curEnd=j+i;
                    curMax=nums[i+j]+i+j;
                }
                j++;
            }
            i=curEnd-1;
            jumps++;
        }
        return jumps;
    }
}

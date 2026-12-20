class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int i =n-1,j=0;
        for(j=n-2;j>=0;j--){
            int curvalue = nums[j];
            if(j+curvalue>=i){
                i=j;
            }
        }
        return i==0;
    }
}

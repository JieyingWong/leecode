class Solution {
    public int removeElement(int[] nums, int val) {
        // 暴力解法
        int validLength = nums.length;
        for (int i = 0 ; i < validLength ; i++) {
            if ( nums[i] == val ) {
                for ( int j = i+1 ; j < nums.length ; j++ ) {
                    nums[j-1] = nums[j];
                }
                validLength--;
                i--;
            }
        }
        return validLength;
    }
}  

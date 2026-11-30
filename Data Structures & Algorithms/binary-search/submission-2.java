class Solution {
    public int search(int[] nums, int target) {
        int res = -1;       

        if (nums.length == 0)
            return res;
        
        int l = 0, r = nums.length - 1;        

        int mid = nums.length / 2;

        while (l <= r) {            
            if (target < nums[mid]) {
                r = mid - 1;       
            } else if (target > nums[mid]) {
                l = mid + 1;
            }

            if (nums[mid] == target) {
                return mid;
            }

            mid = l + ((r - l) / 2);            
        }
        
        return res;
    }
}

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0, r = numbers.length - 1;

        int[] res = new int[2];

        while(l < r) {
            if ((numbers[l] + numbers[r]) == target){
                return new int[]{l + 1, r + 1}; 
            }
            
            if (numbers[l] + numbers[r] > target) {
                r--;
            } else {
                l++;
            }
        }
        return res;
    }
}

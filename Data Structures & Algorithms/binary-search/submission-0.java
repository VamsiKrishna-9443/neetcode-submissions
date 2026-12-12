class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length;
        int mid =   0;

        while(left < right)
        {
            mid = (left + (right - left)) / 2;

            if(nums[mid] == target)
            {
                return mid;
            }
            else if(nums[mid] < target)
            {
                left++;
            }
            else
            {
                right--;
            }
        }
        return -1;
    }
}

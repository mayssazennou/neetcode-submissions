class Solution {
    public int longestConsecutive(int[] nums) {
        
        int max = 0;
        Set<Integer> uniqueNums = new HashSet<>();

        for (int i=0; i<nums.length; i++) {
            uniqueNums.add(nums[i]);
        }

        for (int num: uniqueNums) {
            int len = 1;
            if (!uniqueNums.contains(num-1)) {
                while (uniqueNums.contains(++num)) {
                    len++;
                }
                max = Math.max(max, len);
            }
        }
        return max;
    }
}

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> numToIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            numToIndex.put(nums[i], i);
        }

        for (int[] op : operations) {
            int original = op[0];
            int replaced = op[1];
            int index = numToIndex.get(original);

            nums[index] = replaced;
            numToIndex.remove(original);
            numToIndex.put(replaced, index);
        }

        return nums;
    }
}

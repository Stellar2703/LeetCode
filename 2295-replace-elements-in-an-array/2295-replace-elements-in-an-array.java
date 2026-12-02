class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> mp = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            mp.put(nums[i], i);
        }

        for (int[] ops : operations) {
            int index = mp.get(ops[0]);

            nums[index] = ops[1];

            mp.remove(ops[0]);
            mp.put(ops[1], index);
        }

        return nums;
    }
}
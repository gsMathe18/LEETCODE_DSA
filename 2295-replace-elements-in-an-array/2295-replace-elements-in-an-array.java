class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < operations.length; i++) {
            int x = operations[i][0];
            int y = operations[i][1];

            int idx = map.get(x);
            nums[idx] = y;
            map.put(y, idx);
        }
        return nums;









        // for (int i = 0; i < operations.length; i++) {
        //     int x = operations[i][0];
        //     int y = operations[i][1];

        //     for (int j = 0; j < nums.length; j++) {
        //         if (nums[j] == x) {
        //             nums[j] = y;
        //             break;
        //         }
        //     }
        // }
        // return nums;
    }
}
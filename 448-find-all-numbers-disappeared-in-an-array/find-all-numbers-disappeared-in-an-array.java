class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<Integer> list = new ArrayList<>();

        for (int j = 1; j < nums[0]; j++) {
            list.add(j);
        }

        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                continue;
            }
            for (int j = nums[i] + 1; j < nums[i + 1]; j++) {
                list.add(j);
            }
        }

        for (int j = nums[n - 1] + 1; j <= n; j++) {
            list.add(j);
        }

        return list;
    }
}
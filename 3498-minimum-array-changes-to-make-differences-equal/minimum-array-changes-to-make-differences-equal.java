class Solution {
    public int minChanges(int[] nums, int k) {
        int n = nums.length;
        int[] diff = new int[k + 2];

        for (int i = 0; i < n / 2; i++) {
            int a = nums[i];
            int b = nums[n - 1 - i];

            int low = Math.min(a, b);
            int high = Math.max(a, b);

            int d = high - low;
            int maxDiff = Math.max(high, k - low);

            diff[0]++;
            diff[maxDiff + 1]++;
            diff[d]--;
            diff[d + 1]++;
        }

        int changes = 0;
        int answer = n;

        for (int x = 0; x <= k; x++) {
            changes += diff[x];
            answer = Math.min(answer, changes);
        }

        return answer;
    }
}
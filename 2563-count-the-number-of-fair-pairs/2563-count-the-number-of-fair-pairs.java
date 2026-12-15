
class Solution {

    long ans = 0;

    public long countFairPairs(int[] nums, int lower, int upper) {
        ans = 0;
        mergesort(nums, 0, nums.length - 1, lower, upper);
        return ans;
    }

    public void mergesort(int[] nums, int s, int e, int lower, int upper) {

        if (s >= e)
            return;

        int m = s + (e - s) / 2;

        mergesort(nums, s, m, lower, upper);
        mergesort(nums, m + 1, e, lower, upper);

        int j = m + 1;
        int k = m + 1;

        for (int i = m; i >= s; i--) {
            while (j <= e && (long) nums[j] + nums[i] < lower)
                j++;
            while (k <= e && (long) nums[k] + nums[i] <= upper)
                k++;
            ans += k - j;
        }

        merge(nums, s, m, e);
    }

    void merge(int[] nums, int s, int m, int e) {

        int[] temp = new int[e - s + 1];

        int l = s;
        int r = m + 1;
        int ind = 0;

        while (l <= m && r <= e) {
            if (nums[l] <= nums[r]) {
                temp[ind++] = nums[l++];
            } else {
                temp[ind++] = nums[r++];
            }
        }

        while (l <= m)
            temp[ind++] = nums[l++];
        while (r <= e)
            temp[ind++] = nums[r++];

        for (int i = 0; i < temp.length; i++) {
            nums[s + i] = temp[i];
        }
    }
}

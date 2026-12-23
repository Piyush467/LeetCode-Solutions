class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;
        int[] minLen = new int[n + 1];
        Arrays.fill(minLen, n + 1);

        int curSum = 0;
        int left = 0;
        int result = n + 1;
        for (int right = 0; right < n; right++) {
            curSum += arr[right];
            while (curSum > target) {
                curSum -= arr[left++];
            }
            minLen[right + 1] = minLen[right];
            if (curSum == target) {
                int curLen = right - left + 1;
                minLen[right + 1] = Math.min(minLen[right], curLen);
                result = Math.min(result, minLen[left] + curLen);
            }
        }
        return result == n + 1 ? -1 : result;
    }
}
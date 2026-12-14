class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        int n = nums.length;
        int[] stack = new int[n];
        int top = -1;
        int remove = n - k;
        for (int num : nums) {
            while (top >= 0 && stack[top] > num && remove > 0) {
                top--;
                remove--;
            }
            stack[++top] = num;
        }
        return Arrays.copyOf(stack, k);
    }
}
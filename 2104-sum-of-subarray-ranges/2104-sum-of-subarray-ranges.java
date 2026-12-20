import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0;
        long sumMin = 0;

        Deque<Integer> maxStack = new ArrayDeque<>();
        Deque<Integer> minStack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MAX_VALUE : nums[i];
            int currMin = (i == n) ? Integer.MIN_VALUE : nums[i];

            while (!maxStack.isEmpty() && (i == n || nums[maxStack.peek()] <= curr)) {
                int mid = maxStack.pop();
                int left = maxStack.isEmpty() ? -1 : maxStack.peek();
                long count = (long) (mid - left) * (i - mid);
                sumMax += (long) nums[mid] * count;
            }
            maxStack.push(i);

            while (!minStack.isEmpty() && (i == n || nums[minStack.peek()] >= currMin)) {
                int mid = minStack.pop();
                int left = minStack.isEmpty() ? -1 : minStack.peek();
                long count = (long) (mid - left) * (i - mid);
                sumMin += (long) nums[mid] * count;
            }
            minStack.push(i);
        }

        return sumMax - sumMin;
    }
}
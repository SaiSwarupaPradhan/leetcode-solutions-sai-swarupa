class Solution {
    public int largestRectangleArea(int[] heights) 
    {

        int n = heights.length;
        int maxArea = 0;
        
        // Monotonic increasing stack storing INDICES of bars (not heights).
        // Using ArrayDeque is faster in Java than the legacy Stack class.
        Deque<Integer> stack = new ArrayDeque<>();

        // Loop up to n (inclusive). When i == n, we treat currentHeight as 0
        // to force all remaining bars in the stack to pop and be calculated.
        for (int i = 0; i <= n; i++) {
            int currentHeight = (i == n) ? 0 : heights[i];

            // While the current bar is shorter than the bar at the top of the stack,
            // we have found the "right boundary" (Next Smaller Element) for the stack's top bar.
            while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
                // Pop the index of the bar whose rectangle area we are computing now
                int height = heights[stack.pop()];

                // Right boundary is 'i' (first bar strictly shorter on the right).
                // Left boundary is the new stack.peek() (first bar strictly shorter on the left).
                // If stack is empty, no bar on the left is shorter, so width extends all the way to index 0.
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;

                // Update the global maximum area
                maxArea = Math.max(maxArea, height * width);
            }

            // Push the current bar's index onto the stack, maintaining increasing height order
            stack.push(i);
        }

        return maxArea;
    }
}
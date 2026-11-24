class Solution {
    public int[] canSeePersonsCount(int[] heights) 
    {
        int n = heights.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            int visible = 0;

            // Count and remove all people shorter than the current person
            while (!stack.isEmpty() && stack.peek() < heights[i]) {
                stack.pop();
                visible++;
            }

            // If someone taller remains on the stack, they are the last visible person
            if (!stack.isEmpty()) {
                visible++;
            }

            answer[i] = visible;
            stack.push(heights[i]);
        }

        return answer;
        
    }
}
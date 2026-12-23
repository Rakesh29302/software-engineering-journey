
import java.util.*;

public class Main {

    public static void main(String[] args) {

        int[] heights = {2, 1, 5, 6, 2, 3};

        Main res = new Main();

        System.out.println(res.maxArea(heights));
    }

    public int maxArea(int[] heights) {

        int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>();

        int maxArea = 0;

        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty() &&
                   heights[i] < heights[stack.peek()]) {

                int height = heights[stack.pop()];

                int rightIndex = i;
                int leftIndex = stack.isEmpty() ? -1 : stack.peek();

                int width = rightIndex - leftIndex - 1;

                maxArea = Math.max(maxArea, height * width);
            }

            stack.push(i);
        }

        while (!stack.isEmpty()) {

            int height = heights[stack.pop()];

            int rightIndex = n;
            int leftIndex = stack.isEmpty() ? -1 : stack.peek();

            int width = rightIndex - leftIndex - 1;

            maxArea = Math.max(maxArea, height * width);
        }

        return maxArea;
    }
}

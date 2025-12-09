package org.neetcode.problems.twopointers;

public class ContainerWithMostWater {
    public static int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int response = 0;

        while (l < r) {
            int vol = Math.min(heights[l],heights[r]) * (r-l);
            response = Math.max(response,vol);

            if (heights[l] < heights[r]) {
                l++;
            }
            else {
                r--;
            }
        }

        return response;
    }
}

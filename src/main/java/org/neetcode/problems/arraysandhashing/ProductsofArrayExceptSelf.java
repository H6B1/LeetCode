package org.neetcode.problems.arraysandhashing;

public class ProductsofArrayExceptSelf {

    // | FINAL PRODUCT    | LEFT        |  RIGHT       |
    // -------------------------------------------------
    // | 0 -> 1,2,3       | 0 ->        |  0 -> 1,2,3  |
    // | 1 -> 0,2,3       | 1 -> 0      |  1 -> 2,3    |
    // | 2 -> 0,1,3       | 2 -> 0,1    |  2 -> 3      |
    // | 3 -> 0,1,2       | 3 -> 0,1,2  |  3 ->        |

    public static int[] productExceptSelf_v0(int[] nums) {

        int[] left = new int[nums.length];
        int[] right = new int[nums.length];

        int[] result = new int[nums.length];

        int subLeftProduct = 1;
        for (int i = 0; i < nums.length; i++) {
            left[i] = subLeftProduct;
            subLeftProduct *= nums[i];
        }

        int subRightProduct = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            right[i] = subRightProduct;
            subRightProduct *= nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            result[i] = left[i] * right[i];
        }

        return result;
    }

    public static int[] productExceptSelf_v1(int[] nums) {
        int[] result = new int[nums.length];

        int subLeftProduct = 1;
        for (int i = 0; i < nums.length; i++) {
            result[i] = subLeftProduct;
            subLeftProduct *= nums[i];
        }
        int subRightProduct = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            result[i] = subRightProduct * result[i];
            subRightProduct *= nums[i];
        }
        return result;
    }

    public static int[] productExceptSelf_v2(int[] nums) {
        int[] result = new int[nums.length];
        result[0] = result[nums.length - 1] = 1;

        for (int i = 1; i < nums.length; i++) {
            result[i] = result[i-1] * nums[i - 1];
        }

        int subRightProduct = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            result[i] = subRightProduct * result[i];
            subRightProduct *= nums[i];
        }
        return result;
    }
}

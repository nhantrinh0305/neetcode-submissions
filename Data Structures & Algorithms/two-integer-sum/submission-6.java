class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result = twoPointer(nums.clone(), target);
        int idx1 = -1;
        int idx2 = -1;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == result[0]) {
                idx1 = i;
                break;
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == result[1] && i != idx1) {
                idx2 = i;
                break;
            }
        }

        if (idx1 < idx2) {
            return new int[]{idx1, idx2};
        }

        return new int[]{idx2, idx1};
    }

    int[] twoPointer(int[] nums, int target) {
        Arrays.sort(nums);

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int sum = nums[left] + nums[right];

            if (sum == target) {
                return new int[]{nums[left], nums[right]};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[0];
    }
}
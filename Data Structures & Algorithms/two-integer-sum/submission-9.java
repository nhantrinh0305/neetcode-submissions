class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++){
            map.put(nums[i],i);
        }

        int idx1 = -1;
        int idx2 = -1;
        int comp = 0;

        for (int i = 0; i < nums.length; i++){
            comp = target - nums[i];
            if (map.containsKey(comp) && map.get(comp) != i){
                idx1 = i;
                idx2 = map.get(comp);
                break;
            }
        }
        if (idx1 < idx2) {
            return new int[]{idx1, idx2};
        }

        return new int[]{idx2, idx1};
        
    }
}

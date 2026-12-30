class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;
        if (nums.length == 1) return 1;


        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }
        int max = 1;
        int count = 1;
        for(int num: set){
            if(!set.contains(num-1)){
                int temp = num+1;
                while(set.contains(temp)){
                    count++;
                    temp++;
                }
                if (count > max){
                    max = count;
                }
                count = 1;
            }
        }


        return max;
        
    }
}
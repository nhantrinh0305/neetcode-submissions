class Solution {
    public int[] productExceptSelf(int[] nums) {
        int count = 0;
        int product = 1;
        int length = nums.length;
        int[] result = new int[length];

        for (int i = 0; i < length; i++){
            if(nums[i] == 0) {
                count++;
                continue;
            } 
            product = product * nums[i];
        }
        if(count >= 2){
            Arrays.fill(result,0);
            return result;
        }
        if (count == 1){
            for(int i = 0; i < length; i++){
                if(nums[i] == 0) result[i] = product;
                else result[i] = 0;
            }
        }
        else {
            for(int i = 0; i < length; i++){
                result[i] = product/nums[i];
            }
        }

        return result;
    }
}  

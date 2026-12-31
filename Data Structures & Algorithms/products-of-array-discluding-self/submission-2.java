class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] prefix = new int[nums.length];
        int [] suffix = new int[nums.length];
        int [] result = new int[nums.length];

        int count = nums.length - 1; //index based

        prefix[0] = nums[0];
        suffix[0] = nums[count];

        //calculate prefix and suffix
       for (int i = 1; i < nums.length; i++){
        prefix[i] = prefix[i-1] * nums[i];
       }
       for (int i = 1; i < nums.length ; i++){
        suffix[i] = suffix[i-1] * nums[count - i];
       }

       //calculate first,last value, avoid indexOutOfBound
       result[0] = suffix[count - 1]; 
       result[nums.length - 1] = prefix[count - 1];


       for (int i = 1; i < nums.length - 1; i++){
        result[i] = prefix[i-1] * suffix[count-i-1];
       }

       return result;
    }
}  

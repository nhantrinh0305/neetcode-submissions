class Solution {
    int buckets;
    List<LinkedList<Integer>> table;

    public int getHashIndex(int key) {
        return Math.floorMod(key, buckets);
    }

    public void insert(int key) {
        int index = getHashIndex(key);
        table.get(index).add(key);
    }

    public void remove(int key) {
        int index = getHashIndex(key);
        table.get(index).remove(Integer.valueOf(key));
    }

    public boolean hasDuplicate(int[] nums) {
        if (nums.length == 0){
            return false;
        }
        buckets = nums.length; 
        table = new ArrayList<>();

        for (int i = 0; i < buckets; i++) {
            table.add(new LinkedList<>());
        }

       for (int j = 0; j < buckets; j++){
            int index = getHashIndex(nums[j]);
            if (table.get(index).contains(nums[j])){
                return true;
            }
            else {
                table.get(index).add(nums[j]);
            }
       }
       return false;
    }
}
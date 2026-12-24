class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        //đếm tần suất của từng số
        for (int num: nums){
            if(!map.containsKey(num)){
                map.put(num,1);
            }
            else {
                int temp = map.get(num) + 1;
                map.put(num,temp);
            }
        }

        //sort key-value trong map = copy key-value vào list và sort 
        List<Map.Entry<Integer, Integer>> arr = new ArrayList<>(map.entrySet());
        arr.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

       int[] result = new int[k];
        for (int i = 0; i < k; i++){
            result[i] =  arr.get(i).getKey();
        }

        return result;
    }
}

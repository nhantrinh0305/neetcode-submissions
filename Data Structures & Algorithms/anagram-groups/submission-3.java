public class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<List<Integer>, List<String>> res = new HashMap<>();


        for (String s : strs) {
            List<Integer> count = new ArrayList<>(Collections.nCopies(26, 0));
             for (int i = 0; i < s.length(); i++){
               int index = s.charAt(i) - 'a';
               count.set(index, count.get(index) + 1);
            }
            res.putIfAbsent(count, new ArrayList<>());
            res.get(count).add(s);
        }


        return new ArrayList<>(res.values());
    }
}
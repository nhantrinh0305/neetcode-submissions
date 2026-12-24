class Solution {
    int buckets = 10;
    List<LinkedList<Integer>> table = new ArrayList<>();

    public Solution() {
        for (int i = 0; i < buckets; i++) {
            table.add(new LinkedList<>());
        }
    }

    public int getHashIndex(int key) {
        return key % buckets;
    }

    public void insert(int key) {
        int index = getHashIndex(key);
        table.get(index).add(key);
    }

    public void remove(int key) {
        int index = getHashIndex(key);
        table.get(index).remove(Integer.valueOf(key));
    }

    public boolean isAnagram(String s, String t) {
        StringBuilder sb1 = new StringBuilder(s);
        StringBuilder sb2 = new StringBuilder(t);

        if (sb1.length() != sb2.length()) {
            return false;
        }

        for (int i = 0; i < sb1.length(); i++) {
            insert((int) sb1.charAt(i));
        }

        for (int j = 0; j < sb2.length(); j++) {
            remove((int) sb2.charAt(j));
        }

        for (int k = 0; k < buckets; k++){
            if (!table.get(k).isEmpty()){
                return false;
            }
        }
        return true;
    }
}
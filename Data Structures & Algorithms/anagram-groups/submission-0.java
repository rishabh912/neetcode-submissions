class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            int[] arr = new int['z'-'a'+1];
            for (char c: s.toCharArray()) {
                arr[c-'a']++;
            }
            String key = Arrays.toString(arr);
            if (!map.containsKey(key)) {
                List<String> val = new ArrayList<String>();
                val.add(s);
                map.put(key, val);
            } else {
                map.get(key).add(s);
            }
        }
        return new ArrayList<>(map.values());
    }
}

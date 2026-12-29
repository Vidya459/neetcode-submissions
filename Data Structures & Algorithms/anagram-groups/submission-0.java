class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();
        Map<String, List<String>> seen = new HashMap<>();

        for (String i: strs) {
            char[] c = i.toCharArray();
            Arrays.sort(c);
            String sorted = new String(c);
            if (seen.get(sorted) == null) {
                seen.put(sorted, new ArrayList<>());
            }
            seen.get(sorted).add(i);
        }

        for (List<String> l: seen.values()){
            list.add(l);
        }
        return list;
        
    }
}

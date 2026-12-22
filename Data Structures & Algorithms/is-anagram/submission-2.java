class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        return getCount(s).equals(getCount(t));
    }

    private Map<Character, Integer> getCount(String s) {
        Map<Character, Integer> result = new HashMap<>();

        for(Character i : s.toCharArray()) {
            result.put(i, result.getOrDefault(i, 0) + 1);
        }
        return result;
    }
}

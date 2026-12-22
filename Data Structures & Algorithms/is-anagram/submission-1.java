class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        if (getCount(s).equals(getCount(t))) {
            return true;
        }
        return false;
    }

    private Map<Character, Integer> getCount(String s) {
        Map<Character, Integer> result = new HashMap<>();

        for(Character i : s.toCharArray()) {
            if (result.containsKey(i)) {
                Integer count = result.get(i);
                count += 1;
                result.put(i, count);
            } else {
                result.put(i, 1);
            }
        }
        return result;
    }
}

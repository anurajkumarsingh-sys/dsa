class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        int size = strs[0].length();
        for (int i = 1; i < strs.length; i++) {
            size = Math.min(size, strs[i].length());
        }

        for (int i = 1; i < strs.length; i++) {
            int j = 0;
            while (j < size && strs[i].charAt(j) == strs[0].charAt(j)) {
                j++;
            }
            size = j; // Shrink the valid prefix length
            if (size == 0) {
                return "";
            }
        }

        return strs[0].substring(0, size);
    }
}

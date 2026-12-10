
class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder word = new StringBuilder();

        int l1 = word1.length();
        int l2 = word2.length();

        int i = 0;

        while (i < l1 || i < l2) {
            if (i < l1) {
                word.append(word1.charAt(i));
            }

            if (i < l2) {
                word.append(word2.charAt(i));
            }

            i++;
        }

        return word.toString();
    }
}

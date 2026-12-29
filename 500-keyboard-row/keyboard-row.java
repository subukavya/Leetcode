class Solution {
    public String[] findWords(String[] words) {
        int[] row = {
            2, 3, 3, 2, 1, 2, 2, 2, 1, 2, 2, 2, 3,
            3, 1, 1, 1, 1, 2, 1, 1, 3, 1, 3, 1, 3
        };

        List<String> result = new ArrayList<>();

        for (String word : words) {
            int targetRow = row[Character.toLowerCase(word.charAt(0)) - 'a'];
            boolean sameRow = true;

            for (int i = 1; i < word.length(); i++) {
                if (row[Character.toLowerCase(word.charAt(i)) - 'a'] != targetRow) {
                    sameRow = false;
                    break;
                }
            }

            if (sameRow) {
                result.add(word);
            }
        }

        return result.toArray(new String[0]);
    }
}
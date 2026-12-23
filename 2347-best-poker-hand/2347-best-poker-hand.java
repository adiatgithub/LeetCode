class Solution {
    public String bestHand(int[] ranks, char[] suits) {
        Map<Character, Integer> x = new HashMap<>();
        Map<Integer, Integer> y = new HashMap<>();
        int n = suits.length;
        for (int i = 0; i < n; i++) {
            x.merge(suits[i], 1, Integer::sum);
            y.merge(ranks[i], 1, Integer::sum);
        }
        if (x.size() == 1) return "Flush";
        int mx2 = 0;
        for (int c : y.values()) {
            mx2 = Math.max(mx2, c);
        }
        if (mx2 >= 3) return "Three of a Kind";
        if (mx2 == 2) return "Pair";
        return "High Card";
    }
}
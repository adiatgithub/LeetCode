class Solution {
    public long numOfSubsequences(String s) {
        int origLength = s.length();
        // If too short, no possible "LCT" return 0
        if(origLength == 1)
            return 0;

        // 1. Filter to only 'L', 'C', 'T'
        List<Character> list = new ArrayList<>();
        for(int i = 0; i < origLength; i++){
            char ch = s.charAt(i);
            if(ch == 'L' || ch == 'C' || ch == 'T')
                list.add(ch);
        }
        int n = list.size();
        // If too short, after filtering return 0
        if(n == 1) 
            return 0;

        // 2. Build suffix info: t[i] = # of 'T' in (i+1..end), 
        //    ct[i] = # of "CT" subseqs in (i+1..end)
        int t[] = new int[n];
        int ct[] = new int[n];
        t[n - 1] = 0;
        ct[n - 1] = 0;
        for(int i = n - 2; i >= 0 ; i--){
            ct[i] = ct[i + 1];
            t[i] = t[i + 1];
            char next = list.get(i + 1);
            if(next == 'T')
            {
                t[i]++;
            }
            else if(next == 'C')
            {
                // every 'C' forms new "CT" with all suffix 'T's
                ct[i] += t[i];
            }
        }

        // 3. Build prefix info: l[i] = # of 'L' in (0..i-1),
        //    lc[i] = # of "LC" subseqs in (0..i-1)
        int l[] = new int[n];
        int lc[] = new int[n];
        l[0] = 0;
        lc[0] = 0;
        for(int i = 1; i < n ; i++){
            l[i] = l[i - 1];
            lc[i] = lc[i - 1];
            char prev = list.get(i - 1);
            if(prev == 'L')
            {
                l[i] = l[i - 1] + 1;
            }
            else if(prev == 'C')
            {
                // every 'C' pairs with all prefix 'L's
                lc[i] =lc[i - 1] + l[i];
            }
        }

        // 4. Count existing "LCT" subsequences
        long existing = 0;
        long lCountSoFar = 0;
        for (int i = 0; i < n; ++i) {
            char ch = list.get(i);
            if (ch == 'L') {
                // each 'L' at i can pair with all "CT" in suffix
                existing += ct[i];
                lCountSoFar++;
            }
        }

        // 5. Compute maximum extra gain by a single insertion
        long bestGain = 0;

        // 5a. Try inserting 'C' at each position
        lCountSoFar = 0;
        for (int i = 0; i < n; ++i) {
            char ch = list.get(i);
            if (ch == 'L') {
                lCountSoFar++;
            }
            bestGain = Math.max(bestGain, (long)lCountSoFar * (t[i]));
        }

        // 5b. Try inserting 'L' at very beginning:
        //     gains = # of existing "CT" subseqs = ct[0],
        //     plus one more for C at index 0 pairing with suffix T's
        long gainInsertL = ct[0];
        if (list.get(0) == 'C') {
            gainInsertL += t[0];
        }
        bestGain = Math.max(bestGain, gainInsertL);

        // 5c. Try inserting 'T' at very end:
        //     gains = # of existing "LC" subseqs = lc[n-1],
        //     plus one more for C at last index pairing with prefix L's
        long gainInsertT = lc[n - 1];
        if (list.get(n - 1) == 'C') {
            gainInsertT += l[n - 1];
        }
        bestGain = Math.max(bestGain, gainInsertT);

        // Final answer = existing subseqs + best extra gain
        return existing + bestGain;

    }
}
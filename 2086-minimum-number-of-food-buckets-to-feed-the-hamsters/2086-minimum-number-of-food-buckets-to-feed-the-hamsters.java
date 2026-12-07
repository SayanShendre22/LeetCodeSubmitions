class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();

        int prev = -1;
        int res = 0;
        int ph = -10;
        for (int i = 0; i < n; i++) {
            char ch = hamsters.charAt(i);
            if (ch == 'H') {
                if ((i > 0 && hamsters.charAt(i - 1) == '.')
                        || (i < n - 1 && hamsters.charAt(i + 1) == '.')) {

                    if (i - ph == 2 && prev == -1) {
                        prev = 1;
                    } else {
                        res++;
                        prev = -1;
                    }
                    ph = i;
                } else {
                    return -1;
                }
            }
        }

        // int m = hst.size();
        // if (m <= 1)
        //     return m;

        // int prev = -1;
        // int res = 1;
        // for (int i = 1; i < m; i++) {
        //     if (hst.get(i) - hst.get(i - 1) == 2 && prev == -1) {
        //         prev = 1;
        //     } else {
        //         res++;
        //         prev = -1;
        //     }
        // }

        return res;
    }
}
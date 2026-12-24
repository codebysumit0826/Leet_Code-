class Solution {
    public int bulbSwitch(int n) {
       /*/ boolean[] bulbs = new boolean[n + 1];

        for (int r = 1; r <= n; r++) {
            for (int i = r; i <= n; i += r) {
                bulbs[i] = !bulbs[i];
            }
        }

        int count = 0;
        for (boolean on : bulbs) {
            if (on) count++;
        }
        return count;*/
         return (int) Math.sqrt(n);

        
    }
}
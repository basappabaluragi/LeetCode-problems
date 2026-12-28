class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Record intervals of existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Sweep left-to-right and greedily place additional bulbs
        int activeBulbs = 0;
        int addedBulbs = 0;
        int i = 0;

        while (i < n) {
            activeBulbs += diff[i];

            if (activeBulbs > 0) {
                // Position i is already illuminated
                i++;
            } else {
                // Position i is dark: place a bulb at i + 1 to cover [i, i + 1, i + 2]
                addedBulbs++;
                
                // Accumulate diff changes for the skipped positions before jumping
                if (i + 1 < n) activeBulbs += diff[i + 1];
                if (i + 2 < n) activeBulbs += diff[i + 2];
                
                i += 3;
            }
        }

        return addedBulbs;
    }
}

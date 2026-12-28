class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] right = new int[n];
        Arrays.fill(right, -1);
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                right[left] = Math.max(right[left], r);
            }
        }
        int count = 0;
        int reach = -1;

        for (int i = 0; i < n; i++) {
            reach = Math.max(reach, right[i]);

            if (i > reach) {
                count++;
                reach = Math.min(n - 1, i + 2);
            }
        }

        return count;
    }
}
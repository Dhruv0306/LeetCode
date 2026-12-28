class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] max_reach = new int[n];
        boolean[] illuminated = new boolean[n];
        Arrays.fill(max_reach, -1);

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                max_reach[left] = Math.max(max_reach[left], right);
            }
        }

        int reach = -1;
        for (int i = 0; i < n; i++) {
            reach = Math.max(reach, max_reach[i]);
            if (reach >= i) {
                illuminated[i] = true;
            }
        }

        int additional = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!illuminated[i]) {
                count++;
            } else {
                if (count > 0) {
                    additional += (count + 2) / 3;
                    count = 0;
                }
            }
        }

        if (count > 0) {
            additional += (count + 2) / 3;
            count = 0;
        }

        return additional;
    }
}
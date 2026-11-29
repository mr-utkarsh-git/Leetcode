class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int ru = find(parent, u);
            int rv = find(parent, v);

            if (ru == rv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] restriction : restrictions) {
                int rx = find(parent, restriction[0]);
                int ry = find(parent, restriction[1]);

                if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(parent, size, ru, rv);
                result[i] = true;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int[] size, int a, int b) {
        if (size[a] < size[b]) {
            int temp = a;
            a = b;
            b = temp;
        }

        parent[b] = a;
        size[a] += size[b];
    }
}
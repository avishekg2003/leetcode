class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++)
        {
            parent[i] = i;
        }
        boolean[] result = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int pu = find(parent, u);
            int pv = find(parent, v);
            if (pu == pv)
            {
                result[i] = true;
                continue;
            }
            boolean canBecomeFriends = true;
            for (int[] r : restrictions)
            {
                int a = find(parent, r[0]);
                int b = find(parent, r[1]);
                if ((a == pu && b == pv) ||
                    (a == pv && b == pu))
                    {
                    canBecomeFriends = false;
                    break;
                }
            }
            result[i] = canBecomeFriends;
            if (canBecomeFriends)
            {
                parent[pu] = pv;
            }
        }
        return result;
    }
    private int find(int[] parent, int x){
        if (parent[x] != x)
        {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}

package HWI;
import java.io.*;
import java.util.*;

public class Solution {
    static final long INF = Long.MAX_VALUE / 4;

    public static int GetMinimumCost(int N, List<Integer> A) {
        int maxA = Collections.max(A) + 1;  // we may use A[i]+1
        // build positions list: value -> list of indices where A[idx] == value
        List<List<Integer>> pos = new ArrayList<>(maxA + 1);
        for (int v = 0; v <= maxA; v++) pos.add(new ArrayList<>());
        for (int i = 0; i < N; i++) {
            pos.get(A.get(i)).add(i);
        }
        // for each list, ensure sorted (they are by construction)
        // distances: dist[i][s], s=0 means normal, s=1 means value was incremented upon arrival
        long[][] dist = new long[N][2];
        for (int i = 0; i < N; i++) Arrays.fill(dist[i], INF);
        // min-heap over (cost, index, state)
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(o -> o[0]));
        // start at index 0, state 0, cost 0
        dist[0][0] = 0;
        pq.offer(new long[]{0, 0, 0});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long cd = cur[0];
            int i = (int) cur[1];
            int s = (int) cur[2];
            if (cd != dist[i][s]) continue;
            if (i == N - 1) {
                // reached end
                return (int) cd;
            }
            // 1) move to i+1 with cost 1, state resets to 0
            if (i + 1 < N && cd + 1 < dist[i + 1][0]) {
                dist[i + 1][0] = cd + 1;
                pq.offer(new long[]{cd + 1, i + 1, 0});
            }
            // 2) jump to any j>i where A[j] % x == 0, cost x, and arrive with state 1
            int x = A.get(i) + s;
            // iterate multiples of x up to maxA
            for (int m = x; m <= maxA; m += x) {
                List<Integer> lst = pos.get(m);
                if (lst.isEmpty()) continue;
                // binary search first index > i
                int idx = Collections.binarySearch(lst, i + 1);
                if (idx < 0) idx = -idx - 1; 
                for (int k = idx; k < lst.size(); k++) {
                    int j = lst.get(k);
                    long nd = cd + x;
                    if (nd < dist[j][1]) {
                        dist[j][1] = nd;
                        pq.offer(new long[]{nd, j, 1});
                    }
                }
            }
        }
        // if unreachable
        return -1;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine().trim());
        List<Integer> A = new ArrayList<>(N);
        for (int i = 0; i < N; i++) {
            A.add(Integer.parseInt(br.readLine().trim()));
        }
        System.out.println(GetMinimumCost(N, A));
    }
}

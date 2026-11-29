package cses.sortingandsearching;

import java.io.IOException;
import java.util.Arrays;

public class NestedRangesCount {
    static byte[] buf = new byte[1 << 16];
    static int len, pos;

    public static void main(String[] args) throws IOException {
        int n = nextInt();

        int[][] ranges = new int[n][3];
        for (int i = 0; i < n; i++) {
            int left = nextInt();
            int right = nextInt();
            ranges[i] = new int[]{left, right, i};
        }

        // Compress the ends to 1..n by packing (end, index) into one long, sorting, and assigning ranks.
        long[] compressionHelper = new long[n];
        for (int i = 0; i < n; i++) {
            compressionHelper[i] = (long) ranges[i][1] * 1_000_000 + i;
        }
        Arrays.sort(compressionHelper);

        int rank = 0;
        long lastEnd = -1;
        for (int j = 0; j < n; j++) {
            long end = compressionHelper[j] / 1_000_000;
            int index = (int) (compressionHelper[j] % 1_000_000);
            if (end != lastEnd) {
                rank++;
                lastEnd = end;
            }
            ranges[index][1] = rank;
        }

        // Sort by start ascending, then end descending, by packing both into one long key (faster than a comparator).
        long[] keys = new long[n];
        for (int i = 0; i < n; i++) {
            keys[i] = ranges[i][0] * 1_000_000L + (999_999 - ranges[i][1]);
        }
        long[] sortedKeys = keys.clone();
        Arrays.sort(sortedKeys);

        int[][] sorted = new int[n][];
        for (int i = 0; i < n; i++) {
            sorted[Arrays.binarySearch(sortedKeys, keys[i])] = ranges[i];
        }
        ranges = sorted;

        int[] contains = new int[n];
        int[] contained = new int[n];

        int size = Math.max(Integer.highestOneBit(n - 1) << 1, 1);
        int[] tree = new int[size * 2];

        for (int i = n - 1; i >= 0; i--) {
            contains[ranges[i][2]] = query(tree, size, ranges[i][1]);
            add(tree, size, ranges[i][1]);
        }

        Arrays.fill(tree, 0);

        for (int i = 0; i < ranges.length; i++) {
            contained[ranges[i][2]] = i - query(tree, size, ranges[i][1] - 1);
            add(tree, size, ranges[i][1]);
        }

        StringBuilder sb = new StringBuilder(4 * n + 2);
        for (int x : contains) sb.append(x).append(' ');
        sb.append('\n');
        for (int x : contained) sb.append(x).append(' ');
        System.out.println(sb);
    }

    static void add(int[] tree, int size, int y) {
        int i = size + y - 1;
        while (i >= 1) {
            tree[i]++;
            i /= 2;
        }
    }

    static int query(int[] tree, int size, int y) {
        if (y == 0) return 0;
        int i = size + y - 1;
        int res = tree[i];
        while (i > 1) {
            if (i % 2 == 1) {
                res += tree[i - 1];
            }
            i /= 2;
        }
        return res;
    }

    static int read() throws IOException {
        if (pos == len) {
            len = System.in.read(buf, 0, buf.length);
            pos = 0;
            if (len <= 0) {
                return -1;
            }
        }
        return buf[pos++];
    }

    static int nextInt() throws IOException {
        int c = read();
        while (c < '0') {
            c = read();
        }
        int r = 0;
        while (c >= '0') {
            r = r * 10 + (c - '0');
            c = read();
        }
        return r;
    }
}
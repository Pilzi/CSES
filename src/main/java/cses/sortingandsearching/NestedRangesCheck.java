package cses.sortingandsearching;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class NestedRangesCheck  {
    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedInputStream(System.in, 1 << 16));
        in.nextToken();
        int n = (int) in.nval;

        int[][] ranges = new int[n][];
        for (int i = 0; i < n; i++) {
            in.nextToken(); int left = (int) in.nval;
            in.nextToken(); int right = (int) in.nval;
            ranges[i] = new int[]{left, right, i};
        }

        Arrays.sort(ranges, (a, b) -> a[0] != b[0]
                ? Integer.compare(a[0], b[0])
                : Integer.compare(b[1], a[1]));

        int[] contains = new int[n];
        int[] contained = new int[n];

        int minEnd = Integer.MAX_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            if (ranges[i][1] >= minEnd) contains[ranges[i][2]] = 1;
            minEnd = Math.min(minEnd, ranges[i][1]);
        }

        int maxEnd = 0;
        for (int[] r : ranges) {
            if (r[1] <= maxEnd) contained[r[2]] = 1;
            maxEnd = Math.max(maxEnd, r[1]);
        }

        StringBuilder sb = new StringBuilder(4 * n + 2);
        for (int x : contains) sb.append(x).append(' ');
        sb.append('\n');
        for (int x : contained) sb.append(x).append(' ');
        System.out.println(sb);
    }
}
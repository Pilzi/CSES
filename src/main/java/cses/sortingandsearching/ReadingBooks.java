package cses.sortingandsearching;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.StringTokenizer;

public class ReadingBooks {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int inputLength = Integer.parseInt(br.readLine());
        int[] input = new int[inputLength];

        StringTokenizer st = new StringTokenizer(br.readLine());

        BigDecimal sum = new BigDecimal(0);
        long high = 0;

        int index = 0;
        while (st.hasMoreTokens()) {
            input[index] = Integer.parseInt(st.nextToken());
            sum = sum.add(BigDecimal.valueOf(input[index]));
            high = Math.max(input[index], high);
            index++;
        }

        BigDecimal bigDecimalHigh = BigDecimal.valueOf(high);
        sum = sum.subtract(bigDecimalHigh);

        if (sum.compareTo(bigDecimalHigh) <= 0) {
            System.out.println(high * 2);
        } else {
            sum = sum.subtract(bigDecimalHigh);

            System.out.println((high * 2) + sum.longValue());
        }
    }
}

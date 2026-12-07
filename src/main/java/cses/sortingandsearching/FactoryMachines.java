package cses.sortingandsearching;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class FactoryMachines {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] firstInputLine = br.readLine().split(" ");

        int machineCount = Integer.parseInt(firstInputLine[0]);
        int targetProducts = Integer.parseInt(firstInputLine[1]);

        int[] machines = new int[machineCount];

        StringTokenizer st = new StringTokenizer(br.readLine());

        int index = 0;
        while (st.hasMoreTokens()) {
            machines[index] = Integer.parseInt(st.nextToken());
            index++;
        }

        long min = 0;
        long max = Arrays.stream(machines).asLongStream().min().getAsLong() * targetProducts;

        long solution = 0;

        while (min <= max) {
            long mid = min + (max - min) / 2;

            if (!check(machines, mid, targetProducts)) {
                min = mid + 1;
            } else {
                solution = mid;
                max = mid - 1;
            }
        }

        System.out.println(solution);
    }

    private static boolean check(int[] machines, long mid, long targetProducts) {
        long products = 0;
        for (int machine : machines) {
            products += mid / machine;
            if (products >= targetProducts) {
                return true;
            }
        }
        return false;
    }
}

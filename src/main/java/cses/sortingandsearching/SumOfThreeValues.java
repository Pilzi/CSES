package cses.sortingandsearching;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

public class SumOfThreeValues {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] firstLine = br.readLine().split(" ");
        int inputLength = Integer.parseInt(firstLine[0]);
        int target = Integer.parseInt(firstLine[1]);

        int[][] input = new int[inputLength][2];

        StringTokenizer st = new StringTokenizer(br.readLine());

        int index = 0;
        while (st.hasMoreTokens()) {
            input[index][0] = Integer.parseInt(st.nextToken());
            input[index][1] = index;
            index++;
        }

        Arrays.sort(input, Comparator.comparingInt(a -> a[0]));

        String solution = "IMPOSSIBLE";
        boolean solutionFound = false;

        for (int i = 0; i < input.length - 2 && !solutionFound; i++) {
            int j = i + 1;
            int k = input.length - 1;

            int searchedSum = target - input[i][0];
            while (j < k) {
                int sumOfTwo = input[j][0] + input[k][0];
                if (searchedSum == sumOfTwo) {
                    solution = String.format("%s %s %s", input[i][1] + 1, input[j][1] + 1, input[k][1] + 1);
                    solutionFound = true;
                    break;
                } else if (searchedSum < sumOfTwo) {
                    k--;
                } else {
                    j++;
                }
            }
        }

        System.out.println(solution);
    }
}

package cses.sortingandsearching;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

public class SumOfFourValues {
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

        for (int i = 0; i < input.length - 3 && !solutionFound; i++) {
            for (int j = i + 1; j < input.length - 2 && !solutionFound; j++) {
                int k = j + 1;
                int l = input.length - 1;
                long searchedSum = target - input[i][0] - input[j][0];

                while (k < l) {
                    int sumOfTwo = input[k][0] + input[l][0];
                    if (searchedSum == sumOfTwo) {
                        solution = String.format("%s %s %s %s", input[i][1] + 1, input[j][1] + 1, input[k][1] + 1, input[l][1] + 1);
                        solutionFound = true;
                        break;
                    } else if (searchedSum < sumOfTwo) {
                        l--;
                    } else {
                        k++;
                    }
                }
            }
        }

        System.out.println(solution);
    }
}

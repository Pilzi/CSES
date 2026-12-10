package cses.sortingandsearching;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class TasksAndDeadlines {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int inputLength = Integer.parseInt(br.readLine());
        int[][] input = new int[inputLength][2];
        for (int i = 0; i < inputLength; i++) {
            String[] lineParts = br.readLine().split(" ");

            input[i] = new int[]{Integer.parseInt(lineParts[0]), Integer.parseInt(lineParts[1])};
        }

        Arrays.sort(input, (a, b) -> a[0] != b[0]
                ? Integer.compare(a[0], b[0])
                : Integer.compare(a[1], b[1]));

        long currentTime = 0;
        long solution = 0;
        for (int i = 0; i < inputLength; i++) {

            int start = input[i][0];
            int end = input[i][1];

            currentTime += start;

            solution += end - currentTime;
        }

        System.out.println(solution);
    }
}
package cses.sortingandsearching;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class NearestSmallerValues {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int inputLength = Integer.parseInt(br.readLine());

        int[] input = new int[inputLength];

        StringTokenizer st = new StringTokenizer(br.readLine());

        int index = 0;
        StringBuilder sb = new StringBuilder();

        Stack<Integer> memory = new Stack<>();
        while (st.hasMoreTokens()) {
            input[index] = Integer.parseInt(st.nextToken());
            int nearestSmallerValue = getNearestSmallerValue(index, input, memory);
            sb.append(nearestSmallerValue).append(" ");

            memory.push(index);
            index++;
        }

        System.out.println(sb);
    }

    private static int getNearestSmallerValue(int index, int[] input, Stack<Integer> memory) {
        while (!memory.isEmpty()) {
            Integer i = memory.peek();
            if (input[i] < input[index]) {
                return i + 1;
            } else {
                memory.pop();
            }
        }

        return 0;
    }
}

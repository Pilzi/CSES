package cses.sortingandsearching;

import java.io.*;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class RoomAllocation {
    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader(System.in);

        int customerAmount = in.nextInt();

        int[][] customerVisits = new int[customerAmount][3];

        for (int i = 0; i < customerAmount; i++) {
            customerVisits[i][0] = in.nextInt();
            customerVisits[i][1] = in.nextInt();
            customerVisits[i][2] = i;
        }

        Arrays.sort(customerVisits, Comparator.comparingInt(o -> o[0]));

        PriorityQueue<int[]> allocatedRooms =
                new PriorityQueue<>(customerAmount, Comparator.comparingInt(a -> a[0]));

        int roomNumber = 0;
        int[] solution = new int[customerVisits.length];
        for (int[] currentRoom : customerVisits) {
            int[] topElement = allocatedRooms.peek();
            int customer = currentRoom[2];

            if (topElement != null && currentRoom[0] > topElement[0]) {
                int[] room = allocatedRooms.poll();
                room[0] = currentRoom[1];
                allocatedRooms.add(room);
                solution[customer] = room[1];

            } else {
                roomNumber += 1;
                allocatedRooms.add(new int[]{currentRoom[1], roomNumber});
                solution[customer] = roomNumber;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(roomNumber).append("\n");
        for (int i : solution) {
            sb.append(i).append(" ");
        }
        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        pw.println(sb);
        pw.flush();
    }

    static final class FastReader {
        private final InputStream in;
        private final byte[] buf = new byte[1 << 16];
        private int len = 0, ptr = 0;

        FastReader(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (ptr == len) {
                len = in.read(buf, 0, buf.length);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buf[ptr++];
        }

        int nextInt() throws IOException {
            int c = read();
            while (c <= ' ') c = read();
            boolean neg = c == '-';
            if (neg) c = read();
            int r = 0;
            while (c >= '0' && c <= '9') {
                r = r * 10 + (c - '0');
                c = read();
            }
            return neg ? -r : r;
        }
    }
}

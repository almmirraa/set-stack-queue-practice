package queue;

import java.util.LinkedList;
import java.util.Queue;

public class HotPotatoGame {
    public static void main(String[] args) {
        Queue<String> players = new LinkedList<>();
        players.add("Ali");
        players.add("Sara");
        players.add("John");
        players.add("Mira");

        int k = 3; // number of passes

        while (players.size() > 1) {
            for (int i = 1; i < k; i++) {
                players.add(players.poll()); // move front to back
            }
            String out = players.poll(); // eliminated
            System.out.println("Out: " + out + " | Remaining: " + players);
        }

        System.out.println("Winner: " + players.peek());
    }
}

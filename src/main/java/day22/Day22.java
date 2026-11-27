package day22;

import utils.FileReader;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Day22 {

    final List<String> lines;
    final Deque<Integer> player1Hand = new ArrayDeque<>();
    final Deque<Integer> player2Hand = new ArrayDeque<>();

    public Day22(String filename) {
        lines = FileReader.readFileToString(filename);

        boolean p1 = true;
        for (String line : lines) {
            if (line.isEmpty()) {
                p1 = false;
            }
            if (!line.matches("\\d+")) {
                continue;
            }
            if (p1) {
                player1Hand.add(Integer.parseInt(line));
            } else {
                player2Hand.add(Integer.parseInt(line));
            }
        }

        System.out.println(player1Hand);
        System.out.println(player2Hand);

    }

    public long playCards(Deque<Integer> player1Hand, Deque<Integer> player2Hand, boolean recursive) {
        int winner = playGame(player1Hand, player2Hand, recursive);
        Deque<Integer> winningHand = winner == 1 ? player1Hand : player2Hand;

        long score = 0;
        for (int i = winningHand.size(); i > 0; i--) {
            score += winningHand.pop() * i;
        }
        return score;
    }

    private int playGame(Deque<Integer> player1Hand, Deque<Integer> player2Hand, boolean recursive) {
        Set<String> seen = new HashSet<>();

        while (!player1Hand.isEmpty() && !player2Hand.isEmpty()) {
            if (recursive && !seen.add(handsToStrings(player1Hand, player2Hand))) {
                return 1;
            }

            int p1 = player1Hand.pop();
            int p2 = player2Hand.pop();

            int winner;
            if (recursive && p1 <= player1Hand.size() && p2 <= player2Hand.size()) {
                winner = playGame(copyTop(player1Hand, p1), copyTop(player2Hand, p2), true);
            } else {
                winner = p1 > p2 ? 1 : 2;
            }

            if (winner == 1) {
                player1Hand.add(p1);
                player1Hand.add(p2);
            } else {
                player2Hand.add(p2);
                player2Hand.add(p1);
            }
        }
        return player1Hand.isEmpty() ? 2 : 1;
    }

    private Deque<Integer> copyTop(Deque<Integer> hand, int n) {
        return hand.stream().limit(n).collect(Collectors.toCollection(ArrayDeque::new));
    }

    public String handsToStrings(Deque<Integer> player1Hand, Deque<Integer> player2Hand) {
        return "Player1: " + player1Hand.toString() + ", Player2: " + player2Hand.toString();
    }

}

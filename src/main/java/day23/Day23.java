package day23;

import utils.FileReader;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day23 {

    final List<String> lines;
    int[] cups;
    int[] nextCup;
    int[] nextBigCircleOfCups;
    int currentCup;
    List<Integer> bigCircle;

    public Day23(String filename) {
        lines = FileReader.readFileToString(filename);
        cups = Arrays.stream(lines.getFirst().split(""))
                .mapToInt(Integer::parseInt).toArray();
        nextCup = new int[cups.length + 1];

        bigCircle = new ArrayList<>(Arrays.stream(cups).boxed().toList());

        for (int i = 10; i <= 1000000; i++) {
            bigCircle.add(i);
        }

        int max = bigCircle.getLast();

        // for each cup, insert the next cup into the array at that position
        for (int i = 0; i < cups.length; i++) {
            nextCup[cups[i]] = cups[(i + 1) % cups.length];
        }

        nextBigCircleOfCups = new int[max + 1];
        // for each cup, insert the next cup into the array at that position
        for (int i = 0; i < bigCircle.size(); i++) {
            nextBigCircleOfCups[bigCircle.get(i)] = bigCircle.get((i + 1) % (bigCircle.size()));
        }

        System.out.println("Starting with: " + cups[0]);
        currentCup = cups[0];
    }

    public String makeMove(int numberOfMoves) {

        for (int i = 0; i < numberOfMoves; i++) {
            int cup1 = nextCup[currentCup];
            int cup2 = nextCup[cup1];
            int cup3 = nextCup[cup2];

            int destination = currentCup - 1;
            while (true) {
                if (destination == 0) {
                    destination = cups.length;
                }
                if (cup1 == destination || cup2 == destination || cup3 == destination) {
                    destination--;
                } else {
                    break;
                }
            }

            nextCup[currentCup] = nextCup[cup3];

            // cup3 -> nextCup[destination]
            nextCup[cup3] = nextCup[destination];

            // destination -> cup1
            nextCup[destination] = cup1;

            currentCup = nextCup[currentCup];
        }

        StringBuilder stringBuilder = new StringBuilder();
        int c = 1;
        for (int x = 1; x < cups.length; x++) {
            c = nextCup[c];
            stringBuilder.append(c);
        }
        return stringBuilder.toString();

    }

    public long makeBigMoves(int numberOfMoves) {

        for (int i = 0; i < numberOfMoves; i++) {
            int cup1 = nextBigCircleOfCups[currentCup];
            int cup2 = nextBigCircleOfCups[cup1];
            int cup3 = nextBigCircleOfCups[cup2];

            int destination = currentCup - 1;
            while (true) {
                if (destination == 0) {
                    destination = bigCircle.size();
                }
                if (cup1 == destination || cup2 == destination || cup3 == destination) {
                    destination--;
                } else {
                    break;
                }
            }

            nextBigCircleOfCups[currentCup] = nextBigCircleOfCups[cup3];

            // cup3 -> nextCup[destination]
            nextBigCircleOfCups[cup3] = nextBigCircleOfCups[destination];

            // destination -> cup1
            nextBigCircleOfCups[destination] = cup1;

            currentCup = nextBigCircleOfCups[currentCup];
        }

        int a = nextBigCircleOfCups[1];
        int b = nextBigCircleOfCups[a];

        return (long) a * b;

    }


}

package day25;

import utils.FileReader;

import java.util.HashMap;
import java.util.List;

public class Day25 {

    final List<String> lines;
    final HashMap<Long, Integer> keys = new HashMap<>();

    public Day25(String filename) {
        lines = FileReader.readFileToString(filename);
        long value = 1;
        for (int i = 1; i < 10000000; i++) {
            value = (7 * value) % 20201227;
            keys.put(value, i);
        }
        long cardPublicKey = Long.parseLong(lines.getFirst());
        long doorPublicKey = Long.parseLong(lines.getLast());
        int cardLoops = keys.get(cardPublicKey);
        int doorLoops = keys.get(doorPublicKey);

        System.out.println(cardLoops + " " + doorLoops);

        System.out.println(loopTimes(doorPublicKey, cardLoops));
        System.out.println(loopTimes(cardPublicKey, doorLoops));
    }

    public static long loopTimes(long subjectNumber, int times) {
        long value = 1;
        for (int i = 0; i < times; i++) {
            value = (subjectNumber * value) % 20201227;
        }
        return value;
    }


}

package day25;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class Day25Test {

    @Test
    void testExample() {
        Day25 day25 = new Day25("day25/example.txt");
        assertEquals(5764801, day25.loopTimes(7, 8));
        assertEquals(17807724, day25.loopTimes(7, 11));
        assertEquals(14897079, day25.loopTimes(17807724, 8));
        assertEquals(14897079, day25.loopTimes(5764801, 11));
    }

    @Test
    void testActual() {
        Day25 day25 = new Day25("day25/actual.txt");

    }

}

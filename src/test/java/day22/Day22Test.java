package day22;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day22Test {

    @Test
    void testExamplePart1() {
        Day22 day22 = new Day22("day22/example.txt");
        assertEquals(306, day22.playCards(day22.player1Hand, day22.player2Hand, false));
    }

    @Test
    void testActualPart1() {
        Day22 day22 = new Day22("day22/actual.txt");
        System.out.println("Part 1: " + day22.playCards(day22.player1Hand, day22.player2Hand, false));
    }

    @Test
    void testExamplePart2() {
        Day22 day22 = new Day22("day22/example.txt");
        assertEquals(291, day22.playCards(day22.player1Hand, day22.player2Hand, true));
    }

    @Test
    void testActualPart2() {
        Day22 day22 = new Day22("day22/actual.txt");
        System.out.println("Part 2: " + day22.playCards(day22.player1Hand, day22.player2Hand, true));
    }

}

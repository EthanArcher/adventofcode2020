package day24;

import org.junit.jupiter.api.Test;

import static day24.Day24.flipTile;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day24Test {

    @Test
    void testExample() {
        Day24 day24 = new Day24("day24/example.txt");
        assertEquals(new Coordinate(1, 1), flipTile("esew"));
        assertEquals(new Coordinate(0, 0), flipTile("nwwswee"));
        assertEquals(10, day24.countFlippedTiles());
        assertEquals(2208, day24.livingArtForDays(100));
    }

    @Test
    void testActual() {
        Day24 day24 = new Day24("day24/actual.txt");
        System.out.println(day24.countFlippedTiles());
        System.out.println(day24.livingArtForDays(100));

    }

}

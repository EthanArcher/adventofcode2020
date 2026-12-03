package day23;

import org.junit.jupiter.api.Test;

public class Day23Test {

    @Test
    void testExample() {
        Day23 day23 = new Day23("day23/example.txt");
        //System.out.println(day23.makeMove(100));
        System.out.println(day23.makeBigMoves(10000000));

    }

    @Test
    void testActual() {
        Day23 day23 = new Day23("day23/actual.txt");
        //System.out.println(day23.makeMove(100));
        System.out.println(day23.makeBigMoves(10000000));


    }

}

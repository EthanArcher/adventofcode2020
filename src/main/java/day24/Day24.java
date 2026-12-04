package day24;

import utils.FileReader;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day24 {

    final List<String> lines;
    Set<Coordinate> flippedTiles = new HashSet<>();

    final Coordinate e = new Coordinate(0, 2);
    final Coordinate w = new Coordinate(0, -2);
    final Coordinate ne = new Coordinate(-1, 1);
    final Coordinate nw = new Coordinate(-1, -1);
    final Coordinate se = new Coordinate(1, 1);
    final Coordinate sw = new Coordinate(1, -1);

    final List<Coordinate> adjacentTiles = List.of(e, w, ne, nw, se, sw);

    public Day24(String filename) {
        lines = FileReader.readFileToString(filename);
    }

    public int countFlippedTiles() {
        for (String line : lines) {
            Coordinate tile = flipTile(line);
            if (flippedTiles.contains(tile)) {
                flippedTiles.remove(tile);
            } else {
                flippedTiles.add(tile);
            }
        }
        return flippedTiles.size();
    }

    public static Coordinate flipTile(String d) {
        char[] directions = d.toCharArray();
        int moveNorth = 0;
        int moveEast = 0;

        for (int i = 0; i < directions.length; i++) {
            if (directions[i] == 'n' || directions[i] == 's') {
                moveNorth += directions[i] == 'n' ? -1 : 1;
                moveEast += directions[i + 1] == 'e' ? 1 : -1;
                i++;
            } else {
                moveEast += directions[i] == 'e' ? 2 : -2;
            }
        }
        return new Coordinate(moveNorth, moveEast);
    }

    public int livingArtForDays(int days) {
        for (int d = 0; d < days; d++) {
            livingArt();
        }
        return flippedTiles.size();
    }

    public void livingArt() {
        Set<Coordinate> result = new HashSet<>();

        // black tiles first, any black tile with zero or more than 2 black tiles immediately adjacent to it is flipped to white.
        for (Coordinate blackTile : flippedTiles) {
            int adj = 0;

            for (Coordinate adjacent : adjacentTiles) {
                Coordinate adjTile = new Coordinate(blackTile.x() + adjacent.x(), blackTile.y() + adjacent.y());
                if (flippedTiles.contains(adjTile)) {
                    // it's a black tile
                    adj++;
                } else {
                    // it's a white tile
                    // Any white tile with exactly 2 black tiles immediately adjacent to it is flipped to black.
                    if (countAdjBlackTiles(adjTile) == 2) {
                        result.add(adjTile);
                    }

                }
            }
            if (adj == 1 || adj == 2) {
                result.add(blackTile);
            }
        }
        flippedTiles = result;
    }

    public int countAdjBlackTiles(Coordinate tile) {
        int adj = 0;
        for (Coordinate adjacent : adjacentTiles) {
            if (flippedTiles.contains(new Coordinate(tile.x() + adjacent.x(), tile.y() + adjacent.y()))) {
                adj++;
            }
        }
        return adj;
    }
}

record Coordinate(int x, int y) {
}

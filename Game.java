package adventure;

import java.util.Scanner;
import java.util.Random;

public class Game {

    public static final int SIZE = 10;
    private final Random random = new Random();
    private final Player player = new Player(random);

    
    private Room[][] rooms = new Room[SIZE][SIZE];

    private int row = 5;
    private int column = 5;

    public Game() {

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {

                boolean blocked = isBlockedLocation(r, c);

                rooms[r][c] = new Room(r, c, blocked);
                if (!blocked && random.nextBoolean()) {
    rooms[r][c].setNpc(new NPC(random));
}
            }
        }
    }

    private boolean isBlockedLocation(int r, int c) {

        return (r == 2 && c >= 2 && c <= 4)
            || (r == 7 && c >= 5 && c <= 7)
            || (c == 8 && r >= 3 && r <= 5)
            || (r == 4 && c == 1);
    }
public Player getPlayer() {
    return player;
}
    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public Room getRoom(int r, int c) {
        return rooms[r][c];
    }

    public Room getCurrentRoom() {
        return rooms[row][column];
    }

    private boolean isOpen(int r, int c) {

        return r >= 0 && r < SIZE
            && c >= 0 && c < SIZE
            && !rooms[r][c].isBlocked();
    }

    public boolean canMove(int dr, int dc) {

        return Math.abs(dr) + Math.abs(dc) == 1
            && isOpen(row + dr, column + dc);
    }

    public String move(int dr, int dc) {

        if (!canMove(dr, dc)) {
            return "You cannot move in that direction.";
        }

        row = row + dr;
        column = column + dc;

        return "Moved to " + getLocation();
    }

    public String getLocation() {

        return "room (" + (row + 1)
            + ", " + (column + 1) + ")";
    }

    public String describeRoom() {

    NPC npc = getCurrentRoom().getNpc();

    if (npc == null) {
        return "The path is clear.";
    }

    return "A monster is here! HP: " + npc.getHitPoints()
        + " STR: " + npc.getStrength()
        + " DEX: " + npc.getDexterity()
        + " INT: " + npc.getIntelligence();
}

    public void printMap() {

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {

                if (r == row && c == column) {
                    System.out.print("P ");
                }
                else if (rooms[r][c].isBlocked()) {
                    System.out.print("X ");
                }
                else {
                    System.out.print(". ");
                }
            }

            System.out.println();
        }
    }

    // Temporary test for player movement.

    public static void main(String[] args) {

        Game game = new Game();
        Scanner input = new Scanner(System.in);

        System.out.println("Dungeon Adventure");

        while (true) {

            game.printMap();

            System.out.println(game.getLocation());
            System.out.println(game.describeRoom());

            System.out.println("HP: " + game.getPlayer().getHitPoints()
    + " STR: " + game.getPlayer().getStrength()
    + " DEX: " + game.getPlayer().getDexterity()
    + " INT: " + game.getPlayer().getIntelligence());
            
            System.out.println("N = North");
            System.out.println("S = South");
            System.out.println("E = East");
            System.out.println("W = West");
            System.out.println("Q = Quit");

            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("N")) {
                System.out.println(game.move(-1, 0));
            }
            else if (choice.equalsIgnoreCase("S")) {
                System.out.println(game.move(1, 0));
            }
            else if (choice.equalsIgnoreCase("E")) {
                System.out.println(game.move(0, 1));
            }
            else if (choice.equalsIgnoreCase("W")) {
                System.out.println(game.move(0, -1));
            }
            else if (choice.equalsIgnoreCase("Q")) {
                break;
            }
            else {
                System.out.println("Invalid direction.");
            }
        }

        input.close();
    }
}

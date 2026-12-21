package adventure;

import java.util.Scanner;

public class Game {

    public static final int SIZE = 10;
    private final Player player = new Player();

    
    private Room[][] rooms = new Room[SIZE][SIZE];

    private int row = 5;
    private int column = 5;
    private int previousRow = -1;
    private int previousColumn = -1;

    public Game() {

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {

                boolean blocked = isBlockedLocation(r, c);

                rooms[r][c] = new Room(r, c, blocked);
               if (!blocked && Math.random() < 0.5) {
    rooms[r][c].setNpc(new NPC());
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
    
public boolean hasMonster() {

    return getCurrentRoom().getNpc() != null;
}

public boolean isGameOver() {

    return player.getHitPoints() <= 0;
}

private int rollDie(int sides) {

    return (int)(Math.random() * sides) + 1;
}

    
    public boolean canMove(int dr, int dc) {

    return !isGameOver() && !hasMonster()
        && Math.abs(dr) + Math.abs(dc) == 1
        && isOpen(row + dr, column + dc);
}

    
private void moveTo(int r, int c) {

    previousRow = row;
    previousColumn = column;

    row = r;
    column = c;
}

public String move(int dr, int dc) {

    if (!canMove(dr, dc)) {
        return "You cannot move in that direction.";
    }

    moveTo(row + dr, column + dc);

    return "Moved to " + getLocation();
}

    public String getLocation() {

        return "room (" + (row + 1)
            + ", " + (column + 1) + ")";
    }

    
public String describeRoom() {

    if (isGameOver()) {
        return "Game over! Your character has died.";
    }

    NPC npc = getCurrentRoom().getNpc();

    if (npc == null) {

        if (getCurrentRoom().getGold() == 0) {
            return "The room is clear. No gold remains.";
        }

        return "The room is clear. You can search or sleep.";
    }

    return "A monster is here! HP: " + npc.getHitPoints()
        + " STR: " + npc.getStrength()
        + " DEX: " + npc.getDexterity()
        + " INT: " + npc.getIntelligence();
}

    return "A monster is here! HP: " + npc.getHitPoints()
        + " STR: " + npc.getStrength()
        + " DEX: " + npc.getDexterity()
        + " INT: " + npc.getIntelligence();
}

    public String fight() {

    if (isGameOver()) {
        return "Game over!";
    }

    if (!hasMonster()) {
        return "There is no monster to fight.";
    }

    NPC npc = getCurrentRoom().getNpc();

    int roll = rollDie(20);

    String result = "You rolled " + roll + ". ";

    if (roll >= npc.getDexterity()) {

        int damage = player.getStrength() / 3;

        npc.takeDamage(damage);

        result = result + "You dealt "
            + damage + " damage. ";
    }
    else {

        result = result + "You missed. ";
    }

    if (npc.getHitPoints() <= 0) {

        getCurrentRoom().setNpc(null);

        return result + "You defeated the monster!";
    }

    return result + monsterAttack(npc);
}

    private String monsterAttack(NPC npc) {

    int roll = rollDie(20);

    if (roll >= player.getDexterity()) {

        int damage = npc.getStrength() / 3;

        if (damage < 1) {
            damage = 1;
        }

        player.takeDamage(damage);

        return "Monster rolled " + roll
            + " and dealt " + damage + " damage.";
    }

    return "Monster rolled " + roll + " and missed.";
}

    
public String runAway() {

    if (isGameOver()) {
        return "Game over!";
    }

    if (!hasMonster()) {
        return "There is no monster to run away from.";
    }

    int escapeRow = row;
    int escapeColumn = column;

    if (isOpen(previousRow, previousColumn)) {

        escapeRow = previousRow;
        escapeColumn = previousColumn;
    }
    else if (isOpen(row - 1, column)) {

        escapeRow = row - 1;
    }
    else if (isOpen(row + 1, column)) {

        escapeRow = row + 1;
    }
    else if (isOpen(row, column - 1)) {

        escapeColumn = column - 1;
    }
    else if (isOpen(row, column + 1)) {

        escapeColumn = column + 1;
    }
    else {

        return "There is nowhere to run.";
    }

    NPC npc = getCurrentRoom().getNpc();

    String result;

    if (rollDie(20) < npc.getIntelligence()) {

        result = "The monster saw you! "
            + monsterAttack(npc);
    }
    else {

        result = "You slipped away unnoticed.";
    }

    if (isGameOver()) {
        return result + " You did not escape.";
    }

    moveTo(escapeRow, escapeColumn);

    return result + " You escaped to "
        + getLocation() + ".";
}


    public String searchRoom() {

    if (isGameOver()) {
        return "Game over!";
    }

    if (hasMonster()) {
        return "You cannot search while a monster is here.";
    }

    Room room = getCurrentRoom();

    if (room.getGold() == 0) {
        return "There is no gold left in this room.";
    }

    int roll = rollDie(20);

    if (roll < player.getIntelligence()) {

        int found = room.getGold();

        player.addGold(found);
        room.setGold(0);

        return "You rolled " + roll + ". You found "
            + found + " gold!";
    }

    return "You rolled " + roll
        + ". You did not find any gold.";
}

    public String sleep() {
    
        if (isGameOver()) {
            return "Game over!";
        }
    
        if (hasMonster()) {
            return "You cannot sleep while a monster is here.";
        }
    
        player.restoreHealth();
    
        if (rollDie(6) == 1) {
    
            NPC npc = new NPC();
    
            getCurrentRoom().setNpc(npc);
    
            return "You recovered your health, but a monster found you! "
                + monsterAttack(npc);
        }
    
        return "You slept safely and restored all 20 hit points.";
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

        while (!game.isGameOver()) {

            game.printMap();

            System.out.println(game.getLocation());
            System.out.println(game.describeRoom());

            System.out.println("HP: " + game.getPlayer().getHitPoints()
    + " STR: " + game.getPlayer().getStrength()
    + " DEX: " + game.getPlayer().getDexterity()
    + " INT: " + game.getPlayer().getIntelligence()
    + " Gold: " + game.getPlayer().getTotalGold());
            
            System.out.println("N = North");
            System.out.println("S = South");
            System.out.println("E = East");
            System.out.println("W = West");
            System.out.println("F = Fight");
            System.out.println("R = Run away");
            System.out.println("G = Search for gold");
            System.out.println("Z = Sleep");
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
            else if (choice.equalsIgnoreCase("F")) {

                System.out.println(game.fight());
            }
            else if (choice.equalsIgnoreCase("R")) {

                System.out.println(game.runAway());
            }

            else if (choice.equalsIgnoreCase("G")) {
            
                System.out.println(game.searchRoom());
            }
            else if (choice.equalsIgnoreCase("Z")) {
            
                System.out.println(game.sleep());
            }
            else if (choice.equalsIgnoreCase("Q")) {
                break;
            }
            else {
                System.out.println("Invalid direction.");
            }
        }
    if (game.isGameOver()) {

    System.out.println("Game over! Your character has died.");
}
        input.close();
    }
}

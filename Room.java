
package adventure;

public class Room {

    private int row;
    private int column;
    private boolean blocked;
    private NPC npc;
    private int gold;

    public Room(int row, int column, boolean blocked) {

        this.row = row;
        this.column = column;
        this.blocked = blocked;

        if (blocked) {
            gold = 0;
        }
        else {
            gold = (int)(Math.random() * 20) + 1;
        }
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public NPC getNpc() {
        return npc;
    }

    public void setNpc(NPC npc) {
        this.npc = npc;
    }

    public int getGold() {
        return gold;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }
}

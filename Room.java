package adventure;

public class Room {

    private int row;
    private int column;
    private boolean blocked;
    private NPC npc;

    public Room(int row, int column, boolean blocked) {
        this.row = row;
        this.column = column;
        this.blocked = blocked;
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
}

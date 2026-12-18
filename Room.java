package adventure;

public class Room {
    private int row;
    private int column;
    private boolean blocked;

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
}

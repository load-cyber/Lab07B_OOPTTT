public class TTTBoard {
    private String[][] grid;

    public TTTBoard() {
        grid = new String[3][3];
        resetBoard();
    }

    public void resetBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                grid[row][col] = "";
            }
        }
    }

    public boolean isFull() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (grid[row][col].equals("")) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkWin(String player) {
        for (int i = 0; i < 3; i++) {
            if ((grid[i][0].equals(player) && grid[i][1].equals(player) && grid[i][2].equals(player)) ||
                    (grid[0][i].equals(player) && grid[1][i].equals(player) && grid[2][i].equals(player))) {
                return true;
            }
        }
        return (grid[0][0].equals(player) && grid[1][1].equals(player) && grid[2][2].equals(player)) ||
                (grid[0][2].equals(player) && grid[1][1].equals(player) && grid[2][0].equals(player));
    }

    public void setTile(int row, int col, String player) {
        grid[row][col] = player;
    }

    public String getTile(int row, int col) {
        return grid[row][col];
    }
}

import javax.swing.JButton;

public class TTTTileButton extends JButton {
    private int row;
    private int col;
    private String player;

    public TTTTileButton(int row, int col) {
        this.row = row;
        this.col = col;
        this.player = "";
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String getPlayer() {
        return player;
    }

    public void setPlayer(String player) {
        this.player = player;
        setText(player);
    }

    public void reset() {
        this.player = "";
        setText("");
    }
}

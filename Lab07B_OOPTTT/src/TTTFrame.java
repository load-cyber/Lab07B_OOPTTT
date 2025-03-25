import javax.swing.*;
import java.awt.*;

public class TTTFrame extends JFrame {
    private TTTBoard board;
    private Game game;
    private TTTTileButton[][] buttons;

    public TTTFrame() {
        board = new TTTBoard();
        game = new Game();
        buttons = new TTTTileButton[3][3];

        setTitle("Tic Tac Toe");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 3));

        initializeBoard();
    }

    private void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col] = new TTTTileButton(row, col);
                buttons[row][col].addActionListener(e -> {
                    TTTTileButton btn = (TTTTileButton) e.getSource();
                    board.setTile(btn.getRow(), btn.getCol(), game.getCurrentPlayer());
                    btn.setPlayer(game.getCurrentPlayer());
                    game.switchPlayer();
                });
                add(buttons[row][col]);
            }
        }
    }
}

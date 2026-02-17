import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Point;

public class GamePanel extends JPanel {

    public GamePanel() {
        setPreferredSize(
                new java.awt.Dimension(
                        IsoBoard.SCREEN_WIDTH,
                        IsoBoard.SCREEN_HEIGHT
                )
        );
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawGrid(g);
        drawShips(g);
    }

    private void drawGrid(Graphics g) {
        g.setColor(Color.DARK_GRAY);

        for (int col = 0; col < 10; col++) {
            for (int row = 0; row < 10; row++) {

                Point p = IsoUtils.tileToScreen(col, row);

                int[] x = {
                        p.x,
                        p.x + IsoBoard.TILE_WIDTH / 2,
                        p.x,
                        p.x - IsoBoard.TILE_WIDTH / 2
                };

                int[] y = {
                        p.y - IsoBoard.TILE_HEIGHT / 2,
                        p.y,
                        p.y + IsoBoard.TILE_HEIGHT / 2,
                        p.y
                };

                g.drawPolygon(x, y, 4);
            }
        }
    }

    private void drawShips(Graphics g) {

        // BARCO 1 → J8 (78x49)
        drawShip(g, 'J', 8, 78, 49, Color.RED);

        // BARCO 2 → B4 (81x40)
        drawShip(g, 'B', 4, 81, 40, Color.GREEN);

        // BARCO 3 → F5 (110x72)
        drawShip(g, 'F', 5, 110, 72, Color.BLUE);
    }

    private void drawShip(
            Graphics g,
            char letter,
            int number,
            int width,
            int height,
            Color color
    ) {
        int col = BoardPosition.columnFromLetter(letter);
        int row = BoardPosition.rowFromNumber(number);

        Point pos = ShipUtils.getShipDrawPosition(
                col, row, width, height
        );

        g.setColor(color);
        g.fillRect(pos.x, pos.y, width, height);
    }
}
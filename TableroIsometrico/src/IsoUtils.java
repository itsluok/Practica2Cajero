import java.awt.Point;

public class IsoUtils {

    public static Point tileToScreen(int col, int row) {

        int x = IsoBoard.ORIGIN_X
                + (col - row) * IsoBoard.TILE_WIDTH / 2;

        int y = IsoBoard.ORIGIN_Y
                + (col + row) * IsoBoard.TILE_HEIGHT / 2;

        return new Point(x, y);
    }
}

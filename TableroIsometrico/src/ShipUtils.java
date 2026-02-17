import java.awt.Point;

public class ShipUtils {

    public static Point getShipDrawPosition(
            int col,
            int row,
            int shipWidth,
            int shipHeight
    ) {
        Point tile = IsoUtils.tileToScreen(col, row);

        int drawX = tile.x - shipWidth / 2;
        int drawY = tile.y - shipHeight + IsoBoard.TILE_HEIGHT;

        return new Point(drawX, drawY);
    }
}
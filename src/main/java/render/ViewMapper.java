package render;

public class ViewMapper {

    private final double viewMinX;
    private final double viewMinY;
    private final double viewMaxX;
    private final double viewMaxY;

    public ViewMapper(double viewMinX, double viewMinY, double viewMaxX, double viewMaxY) {
        this.viewMinX = viewMinX;
        this.viewMinY = viewMinY;
        this.viewMaxX = viewMaxX;
        this.viewMaxY = viewMaxY;
    }

    boolean isPointInView(double x, double y) {
        return x > viewMinX && x < viewMaxX && y > viewMinY && y < viewMaxY;
    }

    int[] getPixelCoordinates(double x, double y, int width, int height) {
        double normalizedX = (x - viewMinX) / (viewMaxX - viewMinX);
        double normalizedY = (viewMaxY - y) / (viewMaxY - viewMinY);

        int nx = (int) Math.floor(normalizedX * width);
        int ny = (int) Math.floor(normalizedY * height);

        nx = Math.max(0, Math.min(width - 1, nx));
        ny = Math.max(0, Math.min(height - 1, ny));

        return new int[]{nx, ny};
    }
}

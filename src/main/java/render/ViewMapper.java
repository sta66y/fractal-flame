package render;

/**
 * Преобразователь мировых координат в пиксельные. Выполняет отображение
 * прямоугольной области мировых координат (view) в целочисленные координаты
 * изображения с проверкой попадания точки в область видимости.
 */
public class ViewMapper {
    private final double viewMinX;
    private final double viewMinY;
    private final double viewMaxX;
    private final double viewMaxY;

    /**
     * @param viewMinX минимальная X мировая координата
     * @param viewMinY минимальная Y мировая координата
     * @param viewMaxX максимальная X мировая координата
     * @param viewMaxY максимальная Y мировая координата
     */
    public ViewMapper(double viewMinX, double viewMinY, double viewMaxX, double viewMaxY) {
        this.viewMinX = viewMinX;
        this.viewMinY = viewMinY;
        this.viewMaxX = viewMaxX;
        this.viewMaxY = viewMaxY;
    }

    /**
     * Проверяет попадание точки в область видимости.
     *
     * @param x X мировая координата
     * @param y Y мировая координата
     * @return true если точка внутри view
     */
    boolean isPointInView(double x, double y) {
        return x > viewMinX && x < viewMaxX && y > viewMinY && y < viewMaxY;
    }

    /**
     * Преобразует мировые координаты в пиксельные координаты изображения.
     *
     * @param x X мировая координата
     * @param y Y мировая координата
     * @param width ширина изображения в пикселях
     * @param height высота изображения в пикселях
     * @return массив [pixelX, pixelY] с учетом границ изображения
     */
    int[] getPixelCoordinates(double x, double y, int width, int height) {
        double normalizedX = (x - viewMinX) / (viewMaxX - viewMinX);
        double normalizedY = (viewMaxY - y) / (viewMaxY - viewMinY); // Инвертируем Y

        int nx = (int) Math.floor(normalizedX * width);
        int ny = (int) Math.floor(normalizedY * height);

        nx = Math.clamp(nx, 0, width - 1);
        ny = Math.clamp(ny, 0, height - 1);

        return new int[] {nx, ny};
    }
}

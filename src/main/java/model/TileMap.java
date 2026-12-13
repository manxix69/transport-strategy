package model;

/**
 * Класс TileMap для хранения карты 20x20 клеток и метода строительства дороги.
 */
public class TileMap {
    private static final int MAP_WIDTH = 20;
    private static final int MAP_HEIGHT = 20;
    private int[][] map;

    /**
     * Конструктор TileMap, инициализирует карту и заполняет её травой (0).
     */
    public TileMap() {
        map = new int[MAP_WIDTH][MAP_HEIGHT];
        for (int x = 0; x < MAP_WIDTH; x++) {
            for (int y = 0; y < MAP_HEIGHT; y++) {
                map[x][y] = 0; // трава
            }
        }
    }

    /**
     * Метод для получения типа клетки по координатам.
     * @param x X-координата клетки.
     * @param y Y-координата клетки.
     * @return Тип клетки (0 - трава, 1 - вода, 2 - дорога).
     */
    public int getTile(int x, int y) {
        if (x >= 0 && x < MAP_WIDTH && y >= 0 && y < MAP_HEIGHT) {
            return map[x][y];
        }
        return -1; // координаты за пределами карты
    }

    /**
     * Метод для установки типа клетки по координатам.
     * @param x X-координата клетки.
     * @param y Y-координата клетки.
     * @param type Тип клетки (0 - трава, 1 - вода, 2 - дорога).
     */
    public void setTile(int x, int y, int type) {
        if (x >= 0 && x < MAP_WIDTH && y >= 0 && y < MAP_HEIGHT) {
            map[x][y] = type;
        }
    }

    /**
     * Метод для строительства дороги по координатам.
     * @param x X-координата клетки.
     * @param y Y-координата клетки.
     */
    public void buildRoad(int x, int y) {
        setTile(x, y, 2); // дорога
    }
}

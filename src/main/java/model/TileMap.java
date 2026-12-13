package model;

/**
 * Класс TileMap для хранения карты 20x20 клеток и метода строительства дороги.
 */
public class TileMap {
    public static final int GRASS = 0;
    public static final int WATER = 1;
    public static final int ROAD = 2;
    public static final int SAWMILL = 3;
    public static final int FACTORY = 4;
    public static final int CITY = 5;

    private static final int MAP_WIDTH = 20;
    private static final int MAP_HEIGHT = 20;
    private int[][] map;
    private int money = 10000;

    /**
     * Конструктор TileMap, инициализирует карту и заполняет её травой (0).
     */
    public TileMap() {
        map = new int[MAP_WIDTH][MAP_HEIGHT];
        for (int x = 0; x < MAP_WIDTH; x++) {
            for (int y = 0; y < MAP_HEIGHT; y++) {
                map[x][y] = GRASS; // трава
            }
        }

        // Размещение зданий
        setTile(2, 2, SAWMILL);
        setTile(15, 4, FACTORY);
        setTile(14, 15, CITY);
    }

    /**
     * Метод для получения типа клетки по координатам.
     * @param x X-координата клетки.
     * @param y Y-координата клетки.
     * @return Тип клетки (0 - трава, 1 - вода, 2 - дорога, 3 - лесопилка, 4 - завод, 5 - город).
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
     * @param type Тип клетки (0 - трава, 1 - вода, 2 - дорога, 3 - лесопилка, 4 - завод, 5 - город).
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
        int tileType = getTile(x, y);
        if (tileType == GRASS && money >= 100) {
            setTile(x, y, ROAD);
            money -= 100;
        }
    }

    /**
     * Метод для получения текущего баланса.
     * @return Текущий баланс.
     */
    public int getMoney() {
        return money;
    }
}

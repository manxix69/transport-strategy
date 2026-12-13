package view;

import model.TileMap;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Класс GamePanel для отрисовки карты и обработки событий мыши.
 */
public class GamePanel extends JPanel {
    public static final int GRID_SIZE = 32;
    public static final int MAP_WIDTH = 20;
    public static final int MAP_HEIGHT = 20;
    private TileMap tileMap;

    /**
     * Конструктор GamePanel, инициализирует TileMap и добавляет обработчики событий мыши.
     */
    public GamePanel() {
        tileMap = new TileMap();
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX() / GRID_SIZE;
                int y = e.getY() / GRID_SIZE;
                tileMap.buildRoad(x, y);
                repaint();
            }
        });
        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                int x = e.getX() / GRID_SIZE;
                int y = e.getY() / GRID_SIZE;
                tileMap.buildRoad(x, y);
                repaint();
            }
        });
    }

    /**
     * Метод для отрисовки компонента.
     * @param g Объект Graphics для рисования.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Отрисовка сетки клеток
        for (int x = 0; x < MAP_WIDTH; x++) {
            for (int y = 0; y < MAP_HEIGHT; y++) {
                int tileType = tileMap.getTile(x, y);
                switch (tileType) {
                    case TileMap.GRASS:
                        g2d.setColor(Color.GREEN);
                        break;
                    case TileMap.WATER:
                        g2d.setColor(Color.BLUE);
                        break;
                    case TileMap.ROAD:
                        g2d.setColor(Color.DARK_GRAY);
                        break;
                    case TileMap.SAWMILL:
                        g2d.setColor(Color.ORANGE);
                        break;
                    case TileMap.FACTORY:
                        g2d.setColor(Color.MAGENTA);
                        break;
                    case TileMap.CITY:
                        g2d.setColor(Color.YELLOW);
                        break;
                    default:
                        g2d.setColor(Color.WHITE);
                        break;
                }
                g2d.fillRect(x * GRID_SIZE, y * GRID_SIZE, GRID_SIZE, GRID_SIZE);
            }
        }

        // Отрисовка тонкой серой сетки
        g2d.setColor(Color.GRAY);
        for (int x = 0; x <= MAP_WIDTH * GRID_SIZE; x += GRID_SIZE) {
            g2d.drawLine(x, 0, x, MAP_HEIGHT * GRID_SIZE);
        }
        for (int y = 0; y <= MAP_HEIGHT * GRID_SIZE; y += GRID_SIZE) {
            g2d.drawLine(0, y, MAP_WIDTH * GRID_SIZE, y);
        }

        // Отрисовка зданий
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        for (int x = 0; x < MAP_WIDTH; x++) {
            for (int y = 0; y < MAP_HEIGHT; y++) {
                int tileType = tileMap.getTile(x, y);
                switch (tileType) {
                    case TileMap.SAWMILL:
                        g2d.drawString("L", x * GRID_SIZE + 10, y * GRID_SIZE + 20);
                        break;
                    case TileMap.FACTORY:
                        g2d.drawString("Z", x * GRID_SIZE + 10, y * GRID_SIZE + 20);
                        break;
                    case TileMap.CITY:
                        g2d.drawString("C", x * GRID_SIZE + 10, y * GRID_SIZE + 20);
                        break;
                }
            }
        }

        // Отрисовка баланса
        g2d.drawString("Баланс: " + tileMap.getMoney() + " $", 10, 30);
    }

    /**
     * Метод для получения размера клетки.
     * @return Размер клетки в пикселях.
     */
    public int getGridSize() {
        return GRID_SIZE;
    }
}

import view.GamePanel;

import javax.swing.*;
import java.awt.*;

/**
 * Класс Main для запуска игры.
 */
public class Main {

    public static void main(String[] args) {
        // Создание и настройка окна JFrame
        JFrame frame = new JFrame("Transport Tycoon Clone");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setResizable(false);

        // Создание GamePanel и добавление его в окно
        GamePanel gamePanel = new GamePanel();
        frame.add(gamePanel, BorderLayout.CENTER);

        // Установка размеров GamePanel
        int panelWidth = gamePanel.getGridSize() * GamePanel.MAP_WIDTH;
        int panelHeight = gamePanel.getGridSize() * GamePanel.MAP_HEIGHT;
        frame.getContentPane().setPreferredSize(new Dimension(panelWidth, panelHeight));

        // Установка центрирования содержимого окна
        frame.pack();
        frame.setLocationRelativeTo(null);

        // Отображение окна
        frame.setVisible(true);
    }

}

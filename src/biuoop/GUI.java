package biuoop;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * A small Swing-backed implementation of the biuoop GUI API.
 */
public class GUI {
    private final int width;
    private final int height;
    private final Keyboard keyboard;
    private JFrame frame;
    private ImagePanel panel;

    /**
     * Create a game window.
     *
     * @param title the window title
     * @param width the window width
     * @param height the window height
     */
    public GUI(String title, int width, int height) {
        this.width = width;
        this.height = height;
        this.keyboard = new Keyboard();
        runOnEdtAndWait(() -> createWindow(title));
    }

    /**
     * Return a fresh draw surface.
     *
     * @return draw surface
     */
    public DrawSurface getDrawSurface() {
        return new SwingDrawSurface(width, height);
    }

    /**
     * Show the given surface in the window.
     *
     * @param surface the surface to show
     */
    public void show(DrawSurface surface) {
        if (!(surface instanceof SwingDrawSurface)) {
            throw new IllegalArgumentException("Unsupported DrawSurface implementation");
        }
        SwingDrawSurface swingSurface = (SwingDrawSurface) surface;
        runOnEdtAndWait(() -> panel.setImage(swingSurface.getImage()));
    }

    /**
     * Return the keyboard sensor.
     *
     * @return keyboard sensor
     */
    public KeyboardSensor getKeyboardSensor() {
        return keyboard;
    }

    /**
     * Close the game window.
     */
    public void close() {
        runOnEdtAndWait(() -> frame.dispose());
    }

    private void createWindow(String title) {
        frame = new JFrame(title);
        panel = new ImagePanel(width, height);
        panel.setFocusable(true);
        panel.addKeyListener(keyboard);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        panel.requestFocusInWindow();
    }

    private static void runOnEdtAndWait(Runnable runnable) {
        if (SwingUtilities.isEventDispatchThread()) {
            runnable.run();
            return;
        }
        try {
            SwingUtilities.invokeAndWait(runnable);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e.getCause());
        }
    }

    private static class ImagePanel extends JPanel {
        private BufferedImage image;

        ImagePanel(int width, int height) {
            setPreferredSize(new Dimension(width, height));
            setBackground(Color.WHITE);
        }

        void setImage(BufferedImage image) {
            this.image = image;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            if (image != null) {
                graphics.drawImage(image, 0, 0, null);
            }
        }
    }

    private static class Keyboard extends KeyAdapter implements KeyboardSensor {
        private final Set<String> pressed = Collections.synchronizedSet(new HashSet<>());

        @Override
        public void keyPressed(KeyEvent event) {
            pressed.add(keyName(event));
        }

        @Override
        public void keyReleased(KeyEvent event) {
            pressed.remove(keyName(event));
        }

        @Override
        public boolean isPressed(String key) {
            return pressed.contains(key);
        }

        private String keyName(KeyEvent event) {
            switch (event.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    return LEFT_KEY;
                case KeyEvent.VK_RIGHT:
                    return RIGHT_KEY;
                case KeyEvent.VK_UP:
                    return UP_KEY;
                case KeyEvent.VK_DOWN:
                    return DOWN_KEY;
                case KeyEvent.VK_SPACE:
                    return SPACE_KEY;
                case KeyEvent.VK_ENTER:
                    return ENTER_KEY;
                default:
                    return KeyEvent.getKeyText(event.getKeyCode()).toLowerCase();
            }
        }
    }

    private static class SwingDrawSurface implements DrawSurface {
        private final BufferedImage image;
        private final Graphics2D graphics;

        SwingDrawSurface(int width, int height) {
            image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            graphics = image.createGraphics();
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics.setColor(Color.WHITE);
            graphics.fillRect(0, 0, width, height);
            graphics.setColor(Color.BLACK);
        }

        BufferedImage getImage() {
            return image;
        }

        @Override
        public int getWidth() {
            return image.getWidth();
        }

        @Override
        public int getHeight() {
            return image.getHeight();
        }

        @Override
        public void setColor(Color color) {
            graphics.setColor(color);
        }

        @Override
        public void drawLine(int x1, int y1, int x2, int y2) {
            graphics.drawLine(x1, y1, x2, y2);
        }

        @Override
        public void drawOval(int x, int y, int width, int height) {
            graphics.drawOval(x, y, width, height);
        }

        @Override
        public void fillOval(int x, int y, int width, int height) {
            graphics.fillOval(x, y, width, height);
        }

        @Override
        public void drawRectangle(int x, int y, int width, int height) {
            graphics.drawRect(x, y, width, height);
        }

        @Override
        public void fillRectangle(int x, int y, int width, int height) {
            graphics.fillRect(x, y, width, height);
        }

        @Override
        public void drawImage(int x, int y, Image drawImage) {
            graphics.drawImage(drawImage, x, y, null);
        }

        @Override
        public void drawCircle(int x, int y, int radius) {
            graphics.drawOval(x - radius, y - radius, radius * 2, radius * 2);
        }

        @Override
        public void fillCircle(int x, int y, int radius) {
            graphics.fillOval(x - radius, y - radius, radius * 2, radius * 2);
        }

        @Override
        public void drawText(int x, int y, String text, int fontSize) {
            graphics.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, fontSize));
            graphics.drawString(text, x, y);
        }

        @Override
        public void drawPolygon(Polygon polygon) {
            graphics.drawPolygon(polygon);
        }

        @Override
        public void fillPolygon(Polygon polygon) {
            graphics.fillPolygon(polygon);
        }
    }
}

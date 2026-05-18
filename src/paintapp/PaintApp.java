package paintapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class PaintApp extends JFrame {

    private BufferedImage canvas;
    private Graphics2D g2;
    private int oldX, oldY;

    private Color currentColor = Color.BLACK;
    private int brushSize = 5;

    public PaintApp() {

        setTitle("Advanced Paint Application");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create canvas
        canvas = new BufferedImage(1000, 700, BufferedImage.TYPE_INT_RGB);
        g2 = canvas.createGraphics();
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, 1000, 700);
        g2.setColor(currentColor);

        // Drawing Panel
        JPanel drawPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(canvas, 0, 0, null);
            }
        };

        drawPanel.setPreferredSize(new Dimension(1000, 700));
        drawPanel.setBackground(Color.WHITE);

        // Mouse Press
        drawPanel.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                oldX = e.getX();
                oldY = e.getY();
            }
        });

        // Mouse Drag
        drawPanel.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {

                int currentX = e.getX();
                int currentY = e.getY();

                g2.setColor(currentColor);
                g2.setStroke(new BasicStroke(brushSize,
                        BasicStroke.CAP_ROUND,
                        BasicStroke.JOIN_ROUND));

                g2.drawLine(oldX, oldY, currentX, currentY);

                repaint();

                oldX = currentX;
                oldY = currentY;
            }
        });

        // Top Toolbar
        JPanel topPanel = new JPanel();

        JButton blackBtn = new JButton("Black");
        JButton redBtn = new JButton("Red");
        JButton blueBtn = new JButton("Blue");
        JButton greenBtn = new JButton("Green");
        JButton yellowBtn = new JButton("Yellow");
        JButton pinkBtn = new JButton("Pink");
        JButton clearBtn = new JButton("Clear");
        JButton eraserBtn = new JButton("Eraser");

        // Brush Sizes
        String[] sizes = {"2", "5", "10", "20", "30"};
        JComboBox<String> brushBox = new JComboBox<>(sizes);

        // Color Buttons
        blackBtn.addActionListener(e -> currentColor = Color.BLACK);
        redBtn.addActionListener(e -> currentColor = Color.RED);
        blueBtn.addActionListener(e -> currentColor = Color.BLUE);
        greenBtn.addActionListener(e -> currentColor = Color.GREEN);
        yellowBtn.addActionListener(e -> currentColor = Color.YELLOW);
        pinkBtn.addActionListener(e -> currentColor = Color.PINK);

        // Eraser
        eraserBtn.addActionListener(e -> currentColor = Color.WHITE);

        // Brush Size
        brushBox.addActionListener(e -> {
            brushSize = Integer.parseInt((String) brushBox.getSelectedItem());
        });

        // Clear Screen
        clearBtn.addActionListener(e -> {
            g2.setColor(Color.WHITE);
            g2.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
            g2.setColor(currentColor);
            repaint();
        });

        topPanel.add(new JLabel("Colors:"));
        topPanel.add(blackBtn);
        topPanel.add(redBtn);
        topPanel.add(blueBtn);
        topPanel.add(greenBtn);
        topPanel.add(yellowBtn);
        topPanel.add(pinkBtn);

        topPanel.add(new JLabel("Brush Size:"));
        topPanel.add(brushBox);

        topPanel.add(eraserBtn);
        topPanel.add(clearBtn);

        add(topPanel, BorderLayout.NORTH);
        add(drawPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new PaintApp();
        });
    }
}



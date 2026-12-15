import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.function.Consumer;
import javax.swing.*;

/** The search box in the top right. Calls onSearch with the typed text every time a key is released. */
public class SearchBar extends JPanel {

    public SearchBar(Consumer<String> onSearch) {
        setLayout(new BorderLayout(Theme.px(10), 0));
        setBackground(Theme.BUTTON_GRAY);
        setBorder(Theme.padding(8, 12, 8, 12));
        setPreferredSize(new Dimension(Theme.px(400), Theme.px(50)));

        // Text field that draws the word "Search" in gray while it is empty
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty()) {
                    g.setColor(Color.GRAY);
                    g.setFont(getFont());
                    FontMetrics fm = g.getFontMetrics();
                    g.drawString("Search", 2, (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                }
            }
        };
        field.setOpaque(false);
        field.setBorder(null);
        field.setFont(Theme.textFont(22, false));
        field.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                onSearch.accept(field.getText());
            }
        });

        add(new JLabel(new SearchIcon(Theme.px(28))), BorderLayout.WEST);
        add(field, BorderLayout.CENTER);
    }

    /** Small magnifying glass drawn with code (no image file needed). */
    private static class SearchIcon implements Icon {
        private final int size;

        SearchIcon(int size) {
            this.size = size;
        }

        public int getIconWidth()  { return size; }
        public int getIconHeight() { return size; }

        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(Math.max(2f, size / 10f)));
            int circle = size * 2 / 3;
            g2.drawOval(x + 1, y + 1, circle, circle);                       // glass
            g2.drawLine(x + circle, y + circle, x + size - 2, y + size - 2); // handle
            g2.dispose();
        }
    }
}

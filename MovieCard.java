import java.awt.*;
import java.io.File;
import javax.swing.*;

/** One movie card: the poster on top and a "Play Trailer" button below. */
public class MovieCard extends JPanel {

    private final Movie movie;

    public MovieCard(Movie movie) {
        this.movie = movie;

        setOpaque(false);
        setLayout(new BorderLayout(0, Theme.px(15)));

        // Poster takes all the free space; button keeps its own size at the bottom
        add(new ImagePanel(movie.posterPath, movie.title, false), BorderLayout.CENTER);
        add(buildButtonRow(), BorderLayout.SOUTH);
    }

    /** The gray "Play Trailer" button, centered under the poster. */
    private JPanel buildButtonRow() {
        JButton button = new JButton("<html>Play</html>", new PlayIcon(Theme.px(34)));
        button.setFont(Theme.textFont(18, false));
        button.setForeground(Color.BLACK);
        button.setBackground(Theme.BUTTON_GRAY);
        button.setContentAreaFilled(false); // stops Windows from painting its own button style
        button.setOpaque(true);             // then we paint our gray color ourselves (order matters!)
        button.setFocusPainted(false);
        button.setBorder(Theme.padding(6, 12, 6, 12));
        button.setPreferredSize(new Dimension(Theme.px(170), Theme.px(64)));
        button.addActionListener(e -> playVideo());

        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        row.setOpaque(false);
        row.add(button);
        return row;
    }

    /** Opens the video window for this movie (or explains what is wrong with the path). */
    private void playVideo() {
        File video = new File(movie.videoPath);
        if (!video.exists()) {
            JOptionPane.showMessageDialog(this,
                    "Video file not found:\n" + video.getAbsolutePath()
                            + "\n\nChange the path in MediaConfig.java");
            return;
        }
        try {
            Window owner = SwingUtilities.getWindowAncestor(this);
            new VideoPlayerDialog(owner, movie.title, movie.videoPath).setVisible(true);
        } catch (Throwable error) {
            // Usually means JavaFX was not set up when the program was started
            error.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Could not open the video player.\n\n" + error + "\n\n"
                            + "Check that the program is started with the JavaFX settings\n"
                            + "(--module-path and --add-modules ... javafx.media).");
        }
    }

    /** Circle with a play triangle inside, drawn with code. */
    private static class PlayIcon implements Icon {
        private final int size;

        PlayIcon(int size) {
            this.size = size;
        }

        public int getIconWidth()  { return size; }
        public int getIconHeight() { return size; }

        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(Math.max(2f, size / 12f)));
            g2.drawOval(x + 1, y + 1, size - 2, size - 2);
            int[] triX = {x + size * 38 / 100, x + size * 38 / 100, x + size * 72 / 100};
            int[] triY = {y + size * 28 / 100, y + size * 72 / 100, y + size / 2};
            g2.fillPolygon(triX, triY, 3);
            g2.dispose();
        }
    }
}
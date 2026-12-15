import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;
import javax.swing.JPanel;

/**
 * A simple progress bar for the video.
 * It shows how far the video is, and you can click or drag it to jump to another time.
 * When you let go of the mouse, onSeek is called with a number from 0.0 (start) to 1.0 (end).
 */
public class SeekBar extends JPanel {

    private double progress = 0;     // 0.0 = start of the video, 1.0 = end
    private boolean dragging = false; // true while the user is holding the mouse down on the bar

    public SeekBar(Consumer<Double> onSeek) {
        setOpaque(false);
        setPreferredSize(new Dimension(Theme.px(400), Theme.px(30)));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                dragging = true;
                moveTo(e.getX());
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (dragging) moveTo(e.getX());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (!dragging) return;
                moveTo(e.getX());
                dragging = false;
                onSeek.accept(progress); // tell the video player where to jump
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    /** Called by the video player to move the bar as the video plays (ignored while dragging). */
    public void setProgress(double newProgress) {
        if (dragging) return;
        progress = Math.max(0, Math.min(1, newProgress));
        repaint();
    }

    public boolean isDragging() {
        return dragging;
    }

    /** Turns a mouse x position into a progress number and redraws. */
    private void moveTo(int mouseX) {
        int margin = Theme.px(9); // half the size of the round knob
        double fraction = (mouseX - margin) / (double) (getWidth() - 2 * margin);
        progress = Math.max(0, Math.min(1, fraction));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int knob = Theme.px(18);                  // knob diameter
        int margin = knob / 2;
        int trackHeight = Theme.px(6);
        int trackWidth = getWidth() - 2 * margin;
        int trackY = (getHeight() - trackHeight) / 2;
        int filled = (int) (trackWidth * progress);

        // Gray track (the whole video length)
        g2.setColor(new Color(150, 150, 150, 180));
        g2.fillRoundRect(margin, trackY, trackWidth, trackHeight, trackHeight, trackHeight);

        // Yellow part (how much was already watched)
        g2.setColor(Theme.YELLOW);
        g2.fillRoundRect(margin, trackY, filled, trackHeight, trackHeight, trackHeight);

        // Round knob at the current position
        g2.setColor(Color.WHITE);
        g2.fillOval(margin + filled - knob / 2, (getHeight() - knob) / 2, knob, knob);

        g2.dispose();
    }
}
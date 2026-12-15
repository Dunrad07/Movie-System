import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

/**
 * Draws a picture that stretches with its box (so nothing is left empty).
 * fillBox = true  -> picture fills the whole box (extra edges are cropped), used for the banner.
 * fillBox = false -> whole picture is shown, centered, keeping its shape, used for posters and ads.
 * If the file is missing, a gray box with text is shown instead.
 */
public class ImagePanel extends JPanel {

    private final BufferedImage image;
    private final String placeholderText;
    private final boolean fillBox;

    public ImagePanel(String imagePath, String placeholderText, boolean fillBox) {
        this.image = loadImage(imagePath);
        this.placeholderText = placeholderText;
        this.fillBox = fillBox;
        setOpaque(false);
    }

    /** Reads the picture file. Returns null if it can't be found or read. */
    private static BufferedImage loadImage(String path) {
        try {
            File file = new File(path);
            return file.exists() ? ImageIO.read(file) : null;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        if (image == null) {
            drawPlaceholder(g2);
        } else {
            drawPicture(g2);
        }
        g2.dispose();
    }

    /** Scales the picture to the current box size and centers it. */
    private void drawPicture(Graphics2D g2) {
        double scaleX = getWidth() / (double) image.getWidth();
        double scaleY = getHeight() / (double) image.getHeight();
        double scale = fillBox ? Math.max(scaleX, scaleY) : Math.min(scaleX, scaleY);

        int w = (int) (image.getWidth() * scale);
        int h = (int) (image.getHeight() * scale);
        g2.drawImage(image, (getWidth() - w) / 2, (getHeight() - h) / 2, w, h, null);
    }

    /** Gray box with centered text, shown when the picture file is missing. */
    private void drawPlaceholder(Graphics2D g2) {
        g2.setPaint(new GradientPaint(0, 0, new Color(70, 70, 70), 0, getHeight(), new Color(30, 30, 30)));
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setColor(new Color(200, 200, 200));
        g2.setFont(Theme.textFont(20, true));
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(placeholderText)) / 2;
        int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
        g2.drawString(placeholderText, x, y);
    }
}

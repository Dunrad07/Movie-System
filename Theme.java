import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

/**
 * Shared colors, fonts and sizes.
 * Sizes are written for a 1080p screen and shrink/grow with the user's real screen,
 * that is how the whole app adjusts to any resolution.
 */
public class Theme {

    public static final Color YELLOW = new Color(255, 215, 0);
    public static final Color SIDEBAR_GRAY = new Color(90, 90, 90);
    public static final Color BUTTON_GRAY = new Color(220, 220, 220);

    private static final Dimension SCREEN = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double SCALE = SCREEN.height / 1080.0; // 1.0 on a 1080p screen

    public static int screenWidth() {
        return SCREEN.width;
    }

    public static int screenHeight() {
        return SCREEN.height;
    }

    /** Converts a "1080p design size" into the right size for this screen. */
    public static int px(int designSize) {
        return (int) Math.round(designSize * SCALE);
    }

    /** Big condensed font used for titles (Impact comes with Windows). */
    public static Font titleFont(int size) {
        return new Font("Impact", Font.PLAIN, px(size));
    }

    /** Normal font used for buttons and small text. */
    public static Font textFont(int size, boolean bold) {
        return new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, px(size));
    }

    /** Empty space around a component (also scaled). */
    public static Border padding(int top, int left, int bottom, int right) {
        return BorderFactory.createEmptyBorder(px(top), px(left), px(bottom), px(right));
    }
}

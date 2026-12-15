import java.awt.*;
import java.awt.event.KeyEvent;
import javax.swing.*;

/** The main window. It covers the whole screen, whatever the screen's resolution is. */
public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("The Kirkies");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // No title bar + same size as the screen = full screen
        setUndecorated(false);
        setBounds(GraphicsEnvironment.getLocalGraphicsEnvironment()
                .getDefaultScreenDevice().getDefaultConfiguration().getBounds());

        getContentPane().setBackground(Color.BLACK);
        setLayout(new BorderLayout());
        add(new SidebarPanel(), BorderLayout.WEST);  // logo + ads
        add(new MoviesPanel(), BorderLayout.CENTER); // title, search, banner, movie cards

        // Press ESC to close the app (there is no title bar with an X button)
        getRootPane().registerKeyboardAction(
                e -> System.exit(0),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
    }
}

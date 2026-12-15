import java.awt.*;
import javax.swing.*;

/** Gray left column: logo + app name on top, then the ads. */
public class SidebarPanel extends JPanel {

    public SidebarPanel() {
        setBackground(Theme.SIDEBAR_GRAY);
        setLayout(new BorderLayout());
        setBorder(Theme.padding(20, 20, 20, 20));

        // Sidebar takes 22% of the screen width, so it fits any resolution
        setPreferredSize(new Dimension(Theme.screenWidth() * 22 / 100, 0));

        add(buildLogo(), BorderLayout.NORTH);
        add(buildAds(), BorderLayout.CENTER);
    }

    /** Logo picture on the left, "THE KIRKIES" text beside it. */
    private JPanel buildLogo() {
        JPanel logoRow = new JPanel(new BorderLayout(Theme.px(12), 0));
        logoRow.setOpaque(false);

        ImagePanel logo = new ImagePanel(MediaConfig.LOGO, "LOGO", false);
        logo.setPreferredSize(new Dimension(Theme.px(80), Theme.px(80)));

        JLabel name = new JLabel("THE KIRKIES");
        name.setFont(Theme.titleFont(40));
        name.setForeground(Theme.YELLOW);

        logoRow.add(logo, BorderLayout.WEST);
        logoRow.add(name, BorderLayout.CENTER);
        return logoRow;
    }

    /** One equal-height slot per ad, so the column is always filled. */
    private JPanel buildAds() {
        JPanel adColumn = new JPanel(new GridLayout(0, 1, 0, Theme.px(25)));
        adColumn.setOpaque(false);
        adColumn.setBorder(Theme.padding(30, 0, 0, 0));

        for (int i = 0; i < MediaConfig.ADS.length; i++) {
            adColumn.add(new ImagePanel(MediaConfig.ADS[i], "AD " + (i + 1), false));
        }
        return adColumn;
    }
}

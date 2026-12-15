import java.awt.*;
import javax.swing.*;

/**
 * The "Logout" button of the homepage.
 * When clicked it first asks "Are you sure?". If the user confirms,
 * the homepage closes and the login page opens again.
 */
public class LogoutButton extends JButton {

    public LogoutButton() {
        super("Logout");

        // Same gray look as the other buttons of the homepage
        setFont(Theme.textFont(20, true));
        setForeground(Color.BLACK);
        setBackground(Theme.BUTTON_GRAY);
        setContentAreaFilled(false); // stops Windows from painting its own button style
        setOpaque(true);             // then we paint our gray color ourselves
        setFocusPainted(false);
        setBorder(Theme.padding(6, 12, 6, 12));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension(Theme.px(130), Theme.px(50)));

        addActionListener(e -> confirmAndLogout());
    }

    /** Shows the confirmation popup, then logs out only if the user chose "Log out". */
    private void confirmAndLogout() {
        String[] options = {"Log out", "Cancel"};
        int choice = JOptionPane.showOptionDialog(
                this,
                "Are you sure you want to log out?",
                "Logout",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[1]); // "Cancel" is the pre-selected button, to avoid logging out by accident

        if (choice != 0) {
            return; // user pressed Cancel (or closed the popup), so stay on the homepage
        }

        // Open the login page first, then close the homepage window this button is in
        Window homepage = SwingUtilities.getWindowAncestor(this);
        new KirkiesLoginForm().setVisible(true);
        homepage.dispose();
    }
}

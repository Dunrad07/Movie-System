import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;

/**
 * The "Create Account" pop-up window.
 * The user types a username and a password (twice), and we save it with AccountStore.
 * The colors and fonts are borrowed from KirkiesLoginForm so it looks the same.
 */
public class RegisterDialog extends JDialog {

    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JPasswordField confirmField = new JPasswordField();
    private final JLabel messageLabel = new JLabel("", SwingConstants.CENTER); // shows errors

    public RegisterDialog(JFrame owner) {
        super(owner, "Register", true); // true = the login window waits until this one is closed
        setResizable(false);

        // Dark background panel, positions are set by hand (x, y, width, height)
        JPanel root = new JPanel(null);
        root.setPreferredSize(new Dimension(420, 460));
        root.setBackground(KirkiesLoginForm.RIGHT_BG);
        setContentPane(root);

        // Title
        JLabel title = new JLabel("CREATE ACCOUNT", SwingConstants.CENTER);
        title.setFont(KirkiesLoginForm.CONDENSED.deriveFont(Font.PLAIN, 30f));
        title.setForeground(KirkiesLoginForm.CYAN);
        title.setBounds(0, 25, 420, 40);
        root.add(title);

        // The three input boxes, each with a small label above it
        addInput(root, "Username", usernameField, 85);
        addInput(root, "Password", passwordField, 155);
        addInput(root, "Confirm Password", confirmField, 225);

        // Red message area (errors appear here)
        messageLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        messageLabel.setForeground(new Color(0xFF5555));
        messageLabel.setBounds(20, 295, 380, 40); // wide enough for a message on two lines
        root.add(messageLabel);

        // Register button
        JButton registerBtn = new JButton("Register");
        registerBtn.setFont(new Font("SansSerif", Font.BOLD, 18));
        registerBtn.setBackground(KirkiesLoginForm.CYAN);
        registerBtn.setForeground(Color.BLACK);
        registerBtn.setFocusPainted(false);
        registerBtn.setBorderPainted(false);
        registerBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerBtn.setBounds(60, 345, 300, 38);
        registerBtn.addActionListener(e -> handleRegister());
        root.add(registerBtn);
        getRootPane().setDefaultButton(registerBtn); // pressing Enter also clicks Register

        // Cancel button just closes the window
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setFont(new Font("SansSerif", Font.PLAIN, 15));
        cancelBtn.setBackground(KirkiesLoginForm.FIELD_BG);
        cancelBtn.setForeground(Color.BLACK);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setBorderPainted(false);
        cancelBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        cancelBtn.setBounds(60, 395, 300, 32);
        cancelBtn.addActionListener(e -> dispose());
        root.add(cancelBtn);

        pack();
        setLocationRelativeTo(owner); // open in the middle of the login window
    }

    /** Adds a white label and a styled input box (a label at y, the box 25 pixels below it). */
    private void addInput(JPanel root, String labelText, JTextField field, int y) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("SansSerif", Font.PLAIN, 15));
        label.setForeground(Color.WHITE);
        label.setBounds(60, y, 300, 22);
        root.add(label);

        field.setFont(new Font("SansSerif", Font.PLAIN, 18));
        field.setBackground(KirkiesLoginForm.FIELD_BG);
        field.setForeground(Color.BLACK);
        field.setBorder(new EmptyBorder(0, 6, 0, 6));
        field.setBounds(60, y + 25, 300, 34);
        root.add(field);
    }

    /** Runs when Register is clicked: checks the input, then saves the account. */
    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirm = new String(confirmField.getPassword());

        // 1. Nothing may be empty
        if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            showError("Please fill in all the boxes.");
            return;
        }

        // 2. Spaces and commas are not allowed in a username (the comma separates the line in accounts.txt)
        if (username.contains(" ") || username.contains(",")) {
            showError("Username cannot contain spaces or commas.");
            return;
        }

        // 3. The username must not already exist (this is what stops duplicates)
        if (AccountStore.usernameExists(username)) {
            showError("Invalid username: it is already taken. Please choose another one.");
            return;
        }

        // 4. Both password boxes must match
        if (!password.equals(confirm)) {
            showError("The passwords do not match.");
            return;
        }

        // 5. All good: save it to accounts.txt
        try {
            AccountStore.addAccount(username, password);
        } catch (IOException ex) {
            showError("Could not save the account: " + ex.getMessage());
            return;
        }

        JOptionPane.showMessageDialog(this, "Account created! You can now log in.",
                "Registered", JOptionPane.INFORMATION_MESSAGE);
        dispose(); // close this window and go back to the login form
    }

    /** Shows a red message (the html part lets a long message wrap onto two lines). */
    private void showError(String text) {
        messageLabel.setText("<html><center>" + text + "</center></html>");
    }
}

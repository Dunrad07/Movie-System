import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class KirkiesLoginForm extends JFrame {

    static final String DEMO_USERNAME = "Kirkies";
    static final String DEMO_EMAIL = "mainit.christianjay27@gmail.com";
    static final String DEMO_PASSWORD = "DARYLGWAPO";

    static final String BACKGROUND_FILE = "trailers/MARBIL.jpg";
    static final String[] VIDEO_FILES = {
            "trailers/Marvel.mp4"
    };

    static final java.awt.Color CYAN = new java.awt.Color(0x00B4D8);
    static final java.awt.Color RIGHT_BG = new java.awt.Color(0x2A1B1B);
    static final java.awt.Color FIELD_BG = new java.awt.Color(0xD9D9D9);
    static final Font CONDENSED = pickFont(Font.PLAIN, 22, "Anton", "Impact", "Arial Narrow", "SansSerif");

    private JTextField userField;
    private JPasswordField passField;
    private JLabel errorLabel;

    private MediaPlayer player;
    private final List<String> playlist = new ArrayList<>();
    private int videoIndex = 0;

    static Font pickFont(int style, int size, String... names) {
        java.util.Set<String> avail = new java.util.HashSet<>(
                java.util.Arrays.asList(GraphicsEnvironment.getLocalGraphicsEnvironment()
                        .getAvailableFontFamilyNames()));

        for (String n : names) {
            if (avail.contains(n)) {
                return new Font(n, style, size);
            }
        }

        return new Font(Font.SANS_SERIF, style, size);
    }

    public KirkiesLoginForm() {
        super("Kirkies");

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root = new JPanel(null);
        root.setPreferredSize(new Dimension(880, 626));
        root.setBackground(RIGHT_BG);
        setContentPane(root);

        BackgroundPanel left = new BackgroundPanel(BACKGROUND_FILE);
        left.setLayout(null);
        left.setBounds(0, 0, 459, 626);
        root.add(left);

        JLabel title = new JLabel("THE KIRKIES") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON
                );

                g2.setFont(getFont());

                g2.setPaint(new GradientPaint(
                        0, 0, CYAN,
                        getWidth(), 0,
                        new java.awt.Color(0x9BB8FF)
                ));

                g2.drawString(
                        getText(),
                        0,
                        getFontMetrics(getFont()).getAscent()
                );

                g2.dispose();
            }
        };

        title.setFont(CONDENSED.deriveFont(Font.PLAIN, 32f));
        title.setBounds(10, 16, 220, 40);
        left.add(title);

        JLabel heading = new JLabel("ENTER A WORLD OF MOVIES");
        heading.setFont(CONDENSED.deriveFont(25f));
        heading.setForeground(java.awt.Color.WHITE);
        heading.setBounds(13, 100, 400, 30);
        left.add(heading);

        JLabel sub = new JLabel(
                "<html>Discover unforgettable adventures, magical worlds,<br>and extraordinary movies.</html>"
        );

        sub.setFont(CONDENSED.deriveFont(Font.PLAIN, 12f));
        sub.setForeground(java.awt.Color.WHITE);
        sub.setBounds(13, 140, 360, 40);
        left.add(sub);

        JLabel featured = new JLabel("FEATURED MOVIES");
        featured.setFont(CONDENSED.deriveFont(Font.PLAIN, 20f));
        featured.setForeground(java.awt.Color.WHITE);
        featured.setBounds(13, 392, 300, 28);
        left.add(featured);

        JFXPanel videoPanel = new JFXPanel();
        videoPanel.setBounds(13, 424, 433, 175);
        left.add(videoPanel);

        setupVideo(videoPanel);

        int rx = 459;

        JLabel login = label(
                "Log-In:", 22, rx, 108, 421, 30, SwingConstants.CENTER
        );

        root.add(login);

        userField = field("Email or Username", rx + 61, 148);
        root.add(userField);

        JPanel passPanel = passwordFieldWithEye("Password", rx + 61, 194);
        root.add(passPanel);

        errorLabel = new JLabel("", SwingConstants.CENTER);
        errorLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        errorLabel.setForeground(new java.awt.Color(0xFF5555));
        errorLabel.setBounds(rx, 232, 421, 22);
        root.add(errorLabel);

        JButton loginBtn = new JButton("Log-In");
        loginBtn.setFont(new Font("SansSerif", Font.BOLD, 18));
        loginBtn.setBackground(CYAN);
        loginBtn.setForeground(java.awt.Color.BLACK);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginBtn.setBounds(rx + 61, 258, 297, 36);

        loginBtn.addActionListener(e -> handleLogin());
        passField.addActionListener(e -> handleLogin());

        root.add(loginBtn);

        JLabel forgotPass = new JLabel(
                "<html><u>Forgot password?</u></html>",
                SwingConstants.CENTER
        );

        forgotPass.setFont(new Font("SansSerif", Font.PLAIN, 14));
        forgotPass.setForeground(CYAN);
        forgotPass.setBounds(rx + 61, 300, 297, 22);
        forgotPass.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        forgotPass.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                String usernameInput = JOptionPane.showInputDialog(
                        KirkiesLoginForm.this,
                        "Enter your registered username:",
                        "Forgot Password",
                        JOptionPane.QUESTION_MESSAGE
                );

                if (usernameInput == null || usernameInput.trim().isEmpty()) {
                    return;
                }

                try {

                    if (usernameInput.trim().equalsIgnoreCase(DEMO_USERNAME)) {

                        JOptionPane.showMessageDialog(
                                KirkiesLoginForm.this,
                                "The demo account password cannot be reset here.",
                                "Password Reset",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }

                    boolean exists = AccountStore.usernameExists(
                            usernameInput.trim()
                    );

                    if (!exists) {

                        JOptionPane.showMessageDialog(
                                KirkiesLoginForm.this,
                                "Username not found!",
                                "Password Reset Failed",
                                JOptionPane.ERROR_MESSAGE
                        );

                        return;
                    }

                    JPasswordField newPassField = new JPasswordField(20);
                    JPasswordField confirmPassField = new JPasswordField(20);

                    JPanel resetPanel = new JPanel(
                            new GridLayout(0, 1, 5, 8)
                    );

                    resetPanel.add(new JLabel("New Password:"));
                    resetPanel.add(newPassField);

                    resetPanel.add(new JLabel("Confirm Password:"));
                    resetPanel.add(confirmPassField);

                    while (true) {

                        int result = JOptionPane.showConfirmDialog(
                                KirkiesLoginForm.this,
                                resetPanel,
                                "Reset Your Password",
                                JOptionPane.OK_CANCEL_OPTION,
                                JOptionPane.PLAIN_MESSAGE
                        );

                        if (result != JOptionPane.OK_OPTION) {
                            return;
                        }

                        String newPassword = new String(
                                newPassField.getPassword()
                        );

                        String confirmPassword = new String(
                                confirmPassField.getPassword()
                        );

                        if (newPassword.trim().isEmpty()
                                || confirmPassword.trim().isEmpty()) {

                            JOptionPane.showMessageDialog(
                                    KirkiesLoginForm.this,
                                    "Password fields cannot be empty!",
                                    "Invalid Password",
                                    JOptionPane.WARNING_MESSAGE
                            );

                            continue;
                        }

                        if (!newPassword.equals(confirmPassword)) {

                            JOptionPane.showMessageDialog(
                                    KirkiesLoginForm.this,
                                    "Passwords do not match! Please try again.",
                                    "Password Reset Failed",
                                    JOptionPane.ERROR_MESSAGE
                            );

                            continue;
                        }

                        boolean updated = AccountStore.updatePassword(
                                usernameInput.trim(),
                                newPassword
                        );

                        if (updated) {

                            JOptionPane.showMessageDialog(
                                    KirkiesLoginForm.this,
                                    "Your password has been successfully updated!",
                                    "Password Reset Successful",
                                    JOptionPane.INFORMATION_MESSAGE
                            );

                        } else {

                            JOptionPane.showMessageDialog(
                                    KirkiesLoginForm.this,
                                    "Could not find the account to update.",
                                    "Password Reset Failed",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }

                        return;
                    }

                } catch (java.io.IOException ex) {

                    JOptionPane.showMessageDialog(
                            KirkiesLoginForm.this,
                            "Could not update password: " + ex.getMessage(),
                            "File Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                forgotPass.setForeground(java.awt.Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                forgotPass.setForeground(CYAN);
            }
        });

        root.add(forgotPass);

        JLabel noAcc = new JLabel(
                "<html><span style='color:white'>No Account? </span>"
                        + "<span style='color:#DB3636'>Register</span></html>",
                SwingConstants.CENTER
        );

        noAcc.setFont(new Font("SansSerif", Font.PLAIN, 20));
        noAcc.setBounds(rx, 494, 421, 30);
        noAcc.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        noAcc.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                new RegisterDialog(KirkiesLoginForm.this).setVisible(true);
            }
        });

        root.add(noAcc);

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void setupVideo(JFXPanel panel) {

        for (String f : VIDEO_FILES) {

            if (new File(f).exists()) {
                playlist.add(new File(f).toURI().toString());
            }
        }

        if (playlist.isEmpty()) {
            return;
        }

        Platform.setImplicitExit(false);

        Platform.runLater(() -> {

            MediaView view = new MediaView();
            view.setPreserveRatio(false);

            StackPane pane = new StackPane(view);
            pane.setStyle("-fx-background-color: black;");

            Scene scene = new Scene(pane, 433, 175, Color.BLACK);

            view.fitWidthProperty().bind(scene.widthProperty());
            view.fitHeightProperty().bind(scene.heightProperty());

            panel.setScene(scene);

            playVideo(view);
        });
    }

    private void playVideo(MediaView view) {

        if (player != null) {
            player.dispose();
        }

        player = new MediaPlayer(
                new Media(playlist.get(videoIndex))
        );

        player.setMute(true);

        player.setOnEndOfMedia(() -> {

            videoIndex = (videoIndex + 1) % playlist.size();

            playVideo(view);
        });

        view.setMediaPlayer(player);
        player.play();
    }

    private void handleLogin() {

        String enteredUser = userField.getText().trim();
        String enteredPass = new String(passField.getPassword());

        boolean isPlaceholderUser =
                enteredUser.equals("Email or Username") || enteredUser.isEmpty();

        boolean isPlaceholderPass =
                enteredPass.equals("Password") || enteredPass.isEmpty();

        boolean validUser = !isPlaceholderUser &&
                (enteredUser.equalsIgnoreCase(DEMO_USERNAME)
                        || enteredUser.equalsIgnoreCase(DEMO_EMAIL));

        boolean validPass = !isPlaceholderPass
                && enteredPass.equals(DEMO_PASSWORD);

        boolean validSaved = !isPlaceholderUser && !isPlaceholderPass
                && AccountStore.checkLogin(enteredUser, enteredPass);

        if ((validUser && validPass) || validSaved) {

            errorLabel.setText("");

            if (player != null) {
                player.dispose();
            }

            new MainFrame().setVisible(true);
            dispose();

        } else {

            errorLabel.setText("Password incorrect or username incorrect");
        }
    }

    static JLabel label(
            String text,
            int size,
            int x,
            int y,
            int w,
            int h,
            int align
    ) {

        JLabel l = new JLabel(text, align);
        l.setFont(new Font("SansSerif", Font.PLAIN, size));
        l.setForeground(java.awt.Color.WHITE);
        l.setBounds(x, y, w, h);

        return l;
    }

    static JTextField field(String placeholder, int x, int y) {

        JTextField f = new JTextField();

        f.setFont(new Font("SansSerif", Font.PLAIN, 20));
        f.setBackground(FIELD_BG);
        f.setForeground(java.awt.Color.GRAY);
        f.setBorder(new EmptyBorder(0, 6, 0, 6));
        f.setBounds(x, y, 297, 34);
        f.setText(placeholder);

        f.addFocusListener(new java.awt.event.FocusAdapter() {

            @Override
            public void focusGained(java.awt.event.FocusEvent e) {

                if (f.getText().equals(placeholder)) {
                    f.setText("");
                    f.setForeground(java.awt.Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {

                if (f.getText().isEmpty()) {
                    f.setForeground(java.awt.Color.GRAY);
                    f.setText(placeholder);
                }
            }
        });

        return f;
    }

    private JPanel passwordFieldWithEye(String placeholder, int x, int y) {

        JPanel wrapper = new JPanel(null);
        wrapper.setBackground(FIELD_BG);
        wrapper.setBounds(x, y, 297, 34);

        passField = new JPasswordField();

        passField.setFont(new Font("SansSerif", Font.PLAIN, 20));
        passField.setBackground(FIELD_BG);
        passField.setForeground(java.awt.Color.GRAY);
        passField.setBorder(new EmptyBorder(0, 6, 0, 2));
        passField.setBounds(0, 0, 257, 34);
        passField.setEchoChar((char) 0);
        passField.setText(placeholder);

        final boolean[] passwordVisible = {false};

        JButton eyeBtn = new JButton() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(java.awt.Color.DARK_GRAY);
                g2.setStroke(new BasicStroke(1.8f));

                int cx = getWidth() / 2;
                int cy = getHeight() / 2;

                g2.drawArc(cx - 10, cy - 6, 20, 12, 0, 180);
                g2.drawArc(cx - 10, cy - 6, 20, 12, 180, 180);
                g2.fillOval(cx - 3, cy - 3, 6, 6);

                if (!passwordVisible[0]) {
                    g2.drawLine(cx - 9, cy + 7, cx + 9, cy - 7);
                }

                g2.dispose();
            }
        };

        eyeBtn.setBounds(257, 0, 40, 34);
        eyeBtn.setContentAreaFilled(false);
        eyeBtn.setBorderPainted(false);
        eyeBtn.setFocusPainted(false);
        eyeBtn.setToolTipText("Show/Hide Password");
        eyeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        eyeBtn.addActionListener(e -> {

            passwordVisible[0] = !passwordVisible[0];

            String currentText = new String(passField.getPassword());

            if (!currentText.equals(placeholder)) {
                passField.setEchoChar(
                        passwordVisible[0] ? (char) 0 : '\u2022'
                );
            }

            eyeBtn.repaint();
        });

        passField.addFocusListener(new java.awt.event.FocusAdapter() {

            @Override
            public void focusGained(java.awt.event.FocusEvent e) {

                if (new String(passField.getPassword()).equals(placeholder)) {

                    passField.setText("");
                    passField.setForeground(java.awt.Color.BLACK);

                    passField.setEchoChar(
                            passwordVisible[0] ? (char) 0 : '\u2022'
                    );
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {

                if (new String(passField.getPassword()).isEmpty()) {

                    passField.setForeground(java.awt.Color.GRAY);
                    passField.setEchoChar((char) 0);
                    passField.setText(placeholder);
                }
            }
        });

        wrapper.add(passField);
        wrapper.add(eyeBtn);

        return wrapper;
    }

    static class BackgroundPanel extends JPanel {

        private BufferedImage img;

        BackgroundPanel(String file) {

            setBackground(new java.awt.Color(0x5A0A0A));

            try {

                File f = new File(file);

                if (f.exists()) {
                    img = ImageIO.read(f);
                }

            } catch (Exception ignored) {
            }
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            if (img == null) {
                return;
            }

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC
            );

            int w = getWidth();
            int h = getHeight();

            double s = Math.max(
                    (double) w / img.getWidth(),
                    (double) h / img.getHeight()
            );

            int dw = (int) (img.getWidth() * s);
            int dh = (int) (img.getHeight() * s);

            g2.drawImage(
                    img,
                    (w - dw) / 2,
                    (h - dh) / 2,
                    dw,
                    dh,
                    null
            );

            g2.dispose();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new KirkiesLoginForm().setVisible(true)
        );
    }
}
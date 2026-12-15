import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public class KirkiesLoginForm extends JFrame {

    static final String DEMO_USERNAME = "Kirkies";
    static final String DEMO_EMAIL    = "mainit.christianjay27@gmail.com";
    static final String DEMO_PASSWORD = "DARYLGWAPO";

    static final String BACKGROUND_URL = "https://cdn.phototourl.com/anon/2026-11-23-e09c7454-3908-4d9c-ae8e-87cac73d0e8e.png";
    static final String POSTER_1_URL   = "https://i5.walmartimages.com/seo/Godzilla-Minus-One-US-Teaser-One-Sheet-Wall-Poster-22-375-x-34_70d637e0-15ab-4b29-9453-17ef839f2cd6.9eb83a1b54b2322446451ebdba0aa06a.jpeg?fbclid=IwY2xjawVvZxdleHRuA2FlbQIxMQBwZG9mA3NydGMGYXBwX2lkATAAAR8BoHzTGo6WZY6Uo20ZsJ6-16WVbQ1WzEEs5hc6z05l5DZQ7jEwzNpKnRdMiA_aem_Q7GppTr6sJRTYoq4UD2Eog";
    static final String POSTER_2_URL   = "https://tse4.mm.bing.net/th/id/OIP.rrt_ox_0vgPs8o95PhFn4AHaJQ?r=0&pid=Api&h=220&P=0&fbclid=IwY2xjawVxG9hleHRuA2FlbQIxMQBwZG9mA3NydGMGYXBwX2lkATAAAR_QCOgHWBRlLNC5Py7r7Qz4t53MjZKuZzRrSlKmC4tWFzKRczIwNsX9TJEaRQ_aem_vPJ3Twf8yRgyyLEUhzqDyQ";
    static final String POSTER_3_URL   = "https://assets-prd.ignimgs.com/2025/02/12/how-to-train-your-dragon-ver2-button-1739396931614.jpg?fbclid=IwY2xjawVxG8JleHRuA2FlbQIxMQBwZG9mA3NydGMGYXBwX2lkATAAAR80Jp416jSdjj2Qo-LlUAWyfemvCVfZBk7vsdsVphki7huYyIYIz5Wj7_ApEQ_aem_9tKpBibVt4fejaW42Zs-5w";
    static final String GOOGLE_ICON_URL   = "https://cdn.phototourl.com/anon/2026-11-23-fc9441ad-4712-41ea-a265-1a730d43aad1.png";
    static final String FACEBOOK_ICON_URL = "https://cdn.phototourl.com/anon/2026-11-24-bcd944e6-09fd-4401-af47-1efcaaa2f9d5.png";
    static final String TIKTOK_ICON_URL   = "https://cdn.phototourl.com/anon/2026-11-23-093c321c-a3c3-4d3d-a3a6-110d50736a1f.png";
    static final String X_ICON_URL        = "https://cdn.phototourl.com/anon/2026-11-23-a9918f93-e8a8-417f-a2a2-5ad588613f00.png";

    static final Color CYAN        = new Color(0x00B4D8);
    static final Color RIGHT_BG    = new Color(0x2A1B1B);
    static final Color FIELD_BG    = new Color(0xD9D9D9);
    static final Font  CONDENSED   = pickFont(Font.PLAIN, 22, "Anton", "Impact", "Arial Narrow", "SansSerif");

    private JTextField userField;
    private JPasswordField passField;
    private JLabel errorLabel;

    static Font pickFont(int style, int size, String... names) {
        java.util.Set<String> avail = new java.util.HashSet<>(
                java.util.Arrays.asList(GraphicsEnvironment.getLocalGraphicsEnvironment()
                        .getAvailableFontFamilyNames()));
        for (String n : names) if (avail.contains(n)) return new Font(n, style, size);
        return new Font(Font.SANS_SERIF, style, size);
    }

    public KirkiesLoginForm() {
        super("Kirkies");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel root = new JPanel(null);
        root.setPreferredSize(new Dimension(880, 626));
        root.setBackground(RIGHT_BG);
        setContentPane(root);

        ImagePanel left = new ImagePanel(BACKGROUND_URL, new Color(0x2E7D8C), true, null);
        left.setLayout(null);
        left.setBounds(0, 0, 459, 626);
        root.add(left);

        JLabel title = new JLabel("THE KIRKIES") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setFont(getFont());
                g2.setPaint(new GradientPaint(0, 0, CYAN, getWidth(), 0, new Color(0x9BB8FF)));
                g2.drawString(getText(), 0, getFontMetrics(getFont()).getAscent());
                g2.dispose();
            }
        };
        title.setFont(CONDENSED.deriveFont(Font.PLAIN, 32f));
        title.setBounds(10, 16, 220, 40);
        left.add(title);

        JLabel heading = new JLabel("ENTER A WORLD OF MOVIES");
        heading.setFont(CONDENSED.deriveFont(25f));
        heading.setForeground(Color.WHITE);
        heading.setBounds(13, 200, 400, 30);
        left.add(heading);

        JLabel sub = new JLabel("<html>Discover unforgettable adventures, magical worlds,<br>and extraordinary movies.</html>");
        sub.setFont(CONDENSED.deriveFont(Font.PLAIN, 12f));
        sub.setForeground(Color.WHITE);
        sub.setBounds(13, 232, 360, 40);
        left.add(sub);

        JButton explore = new JButton("EXPLORE MORE  \u2192") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0xD9D9D9));
                g2.fillRoundRect(20, 0, getWidth(), getHeight(), 10, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        explore.setFont(CONDENSED.deriveFont(Font.PLAIN, 13f));
        explore.setForeground(Color.BLACK);
        explore.setContentAreaFilled(false);
        explore.setBorderPainted(false);
        explore.setFocusPainted(false);
        explore.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        explore.setBounds(13, 295, 152, 32);
        left.add(explore);

        left.add(poster(POSTER_1_URL, new Color(0xE8E8E8), 24,  426, 123, 169));
        left.add(poster(POSTER_2_URL, new Color(0x8FB8EA), 168, 426, 123, 169));
        left.add(poster(POSTER_3_URL, new Color(0x6B5B45), 312, 426, 123, 169));

        int rx = 459;
        JLabel login = label("Log-In:", 22, rx, 108, 421, 30, SwingConstants.CENTER);
        root.add(login);

        userField = field("Email or Username", rx + 61, 148);
        root.add(userField);

        JPanel passPanel = passwordFieldWithEye("Password", rx + 61, 194);
        root.add(passPanel);

        errorLabel = new JLabel("", SwingConstants.CENTER);
        errorLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        errorLabel.setForeground(new Color(0xFF5555));
        errorLabel.setBounds(rx, 232, 421, 22);
        root.add(errorLabel);

        JButton loginBtn = new JButton("Log-In");
        loginBtn.setFont(new Font("SansSerif", Font.BOLD, 18));
        loginBtn.setBackground(CYAN);
        loginBtn.setForeground(Color.BLACK);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginBtn.setBounds(rx + 61, 258, 297, 36);
        loginBtn.addActionListener(e -> handleLogin());
        passField.addActionListener(e -> handleLogin());
        root.add(loginBtn);

        JLabel forgotPass = new JLabel("<html><u>Forgot password?</u></html>", SwingConstants.CENTER);
        forgotPass.setFont(new Font("SansSerif", Font.PLAIN, 14));
        forgotPass.setForeground(CYAN);
        forgotPass.setBounds(rx + 61, 300, 297, 22);
        forgotPass.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPass.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                String emailInput = JOptionPane.showInputDialog(
                        KirkiesLoginForm.this,
                        "Enter your registered email address to reset your password:",
                        "Forgot Password",
                        JOptionPane.QUESTION_MESSAGE
                );
                if (emailInput != null && !emailInput.trim().isEmpty()) {
                    if (emailInput.trim().equalsIgnoreCase(DEMO_EMAIL)) {
                        JOptionPane.showMessageDialog(
                                KirkiesLoginForm.this,
                                "A password reset link has been sent to " + DEMO_EMAIL + ".\n(Demo Password: " + DEMO_PASSWORD + ")",
                                "Reset Link Sent",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                                KirkiesLoginForm.this,
                                "If an account exists for " + emailInput.trim() + ", a password reset link has been sent.",
                                "Reset Link Sent",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
            @Override public void mouseEntered(MouseEvent e) {
                forgotPass.setForeground(Color.WHITE);
            }
            @Override public void mouseExited(MouseEvent e) {
                forgotPass.setForeground(CYAN);
            }
        });
        root.add(forgotPass);
        root.add(label("Sign In With:", 22, rx, 342, 421, 30, SwingConstants.CENTER));

        root.add(socialButton("Google",   GOOGLE_ICON_URL,   new Color(0xFFCC00), Color.WHITE, "G",  rx + 21,  384));
        root.add(socialButton("Facebook", FACEBOOK_ICON_URL, new Color(0x1111CC), Color.WHITE, "f",  rx + 230, 384));
        root.add(socialButton("TikTok",   TIKTOK_ICON_URL,   Color.BLACK,         Color.WHITE, "♪",  rx + 21,  441));
        root.add(socialButton("X",        X_ICON_URL,        Color.WHITE,         Color.BLACK, "𝕏",  rx + 230, 441));

        JLabel noAcc = new JLabel("<html><span style='color:white'>No Account? </span>"
                + "<span style='color:#DB3636'>Register</span></html>", SwingConstants.CENTER);
        noAcc.setFont(new Font("SansSerif", Font.PLAIN, 20));
        noAcc.setBounds(rx, 494, 421, 30);
        noAcc.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        noAcc.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                // Open the Create Account window (the code for it is in RegisterDialog.java)
                new RegisterDialog(KirkiesLoginForm.this).setVisible(true);
            }
        });
        root.add(noAcc);

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void handleLogin() {
        String enteredUser = userField.getText().trim();
        String enteredPass = new String(passField.getPassword());

        boolean isPlaceholderUser = enteredUser.equals("Email or Username") || enteredUser.isEmpty();
        boolean isPlaceholderPass = enteredPass.equals("Password") || enteredPass.isEmpty();

        boolean validUser = !isPlaceholderUser &&
                (enteredUser.equalsIgnoreCase(DEMO_USERNAME) || enteredUser.equalsIgnoreCase(DEMO_EMAIL));
        boolean validPass = !isPlaceholderPass && enteredPass.equals(DEMO_PASSWORD);

        // The demo account still works, and so do the accounts saved in accounts.txt
        boolean validSaved = !isPlaceholderUser && !isPlaceholderPass
                && AccountStore.checkLogin(enteredUser, enteredPass);

        if ((validUser && validPass) || validSaved) {
            errorLabel.setText("");
            // Connected to the homepage: open it, then close this login window
            new MainFrame().setVisible(true);
            dispose();
        } else {
            errorLabel.setText("Password incorrect or username incorrect");
        }
    }

    static JLabel label(String text, int size, int x, int y, int w, int h, int align) {
        JLabel l = new JLabel(text, align);
        l.setFont(new Font("SansSerif", Font.PLAIN, size));
        l.setForeground(Color.WHITE);
        l.setBounds(x, y, w, h);
        return l;
    }

    static JTextField field(String placeholder, int x, int y) {
        JTextField f = new JTextField();
        f.setFont(new Font("SansSerif", Font.PLAIN, 20));
        f.setBackground(FIELD_BG);
        f.setForeground(Color.GRAY);
        f.setBorder(new EmptyBorder(0, 6, 0, 6));
        f.setBounds(x, y, 297, 34);
        f.setText(placeholder);

        f.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override public void focusGained(java.awt.event.FocusEvent e) {
                if (f.getText().equals(placeholder)) {
                    f.setText("");
                    f.setForeground(Color.BLACK);
                }
            }
            @Override public void focusLost(java.awt.event.FocusEvent e) {
                if (f.getText().isEmpty()) {
                    f.setForeground(Color.GRAY);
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
        passField.setForeground(Color.GRAY);
        passField.setBorder(new EmptyBorder(0, 6, 0, 2));
        passField.setBounds(0, 0, 257, 34);
        passField.setEchoChar((char) 0);
        passField.setText(placeholder);

        final boolean[] passwordVisible = {false};

        JButton eyeBtn = new JButton() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.DARK_GRAY);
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
                passField.setEchoChar(passwordVisible[0] ? (char) 0 : '\u2022');
            }
            eyeBtn.repaint();
        });

        passField.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override public void focusGained(java.awt.event.FocusEvent e) {
                if (new String(passField.getPassword()).equals(placeholder)) {
                    passField.setText("");
                    passField.setForeground(Color.BLACK);
                    passField.setEchoChar(passwordVisible[0] ? (char) 0 : '\u2022');
                }
            }
            @Override public void focusLost(java.awt.event.FocusEvent e) {
                if (new String(passField.getPassword()).isEmpty()) {
                    passField.setForeground(Color.GRAY);
                    passField.setEchoChar((char) 0);
                    passField.setText(placeholder);
                }
            }
        });

        wrapper.add(passField);
        wrapper.add(eyeBtn);
        return wrapper;
    }

    static ImagePanel poster(String url, Color fallback, int x, int y, int w, int h) {
        ImagePanel p = new ImagePanel(url, fallback, false, null);
        p.setBounds(x, y, w, h);
        return p;
    }

    static JPanel socialButton(String text, String iconUrl, Color bg, Color fg, String fallbackGlyph, int x, int y) {
        JPanel p = new JPanel(null);
        p.setBackground(bg);
        p.setBounds(x, y, 162, 32);
        p.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        ImagePanel icon = new ImagePanel(iconUrl, null, false, fallbackGlyph);
        icon.setOpaque(false);
        icon.setBounds(4, 1, 30, 30);
        p.add(icon);

        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 20));
        l.setForeground(fg);
        l.setBounds(50, 0, 110, 32);
        p.add(l);

        p.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(null, "Sign in with " + text);
            }
        });
        return p;
    }

    static class ImagePanel extends JPanel {
        private volatile BufferedImage img;
        private volatile boolean loadFailed = false;
        private final Color fallback;
        private final boolean cover;
        private final String fallbackGlyph;

        ImagePanel(String url, Color fallback, boolean cover, String fallbackGlyph) {
            this.fallback = fallback;
            this.cover = cover;
            this.fallbackGlyph = fallbackGlyph;
            setOpaque(fallback != null);
            if (url == null || url.startsWith("PASTE_") || url.isBlank()) {
                loadFailed = true;
                return;
            }
            new SwingWorker<BufferedImage, Void>() {
                @Override protected BufferedImage doInBackground() {
                    int maxAttempts = 3;
                    for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                        try {
                            java.net.URLConnection c = java.net.URI.create(url).toURL().openConnection();
                            c.setRequestProperty("User-Agent", "Mozilla/5.0");
                            c.setConnectTimeout(10000);
                            c.setReadTimeout(10000);
                            try (java.io.InputStream in = c.getInputStream()) {
                                BufferedImage loaded = ImageIO.read(in);
                                if (loaded != null) return loaded;
                            }
                        } catch (Exception ignored) {
                            if (attempt < maxAttempts) {
                                try { Thread.sleep(300L * attempt); } catch (InterruptedException ie) {
                                    Thread.currentThread().interrupt();
                                    break;
                                }
                            }
                        }
                    }
                    return null;
                }
                @Override protected void done() {
                    try {
                        img = get();
                        if (img == null) loadFailed = true;
                        repaint();
                    } catch (Exception ex) {
                        loadFailed = true;
                        repaint();
                    }
                }
            }.execute();
        }

        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            BufferedImage i = img;

            if (i == null) {
                if (fallback != null) {
                    g2.setPaint(new GradientPaint(0, 0, fallback.brighter(), 0, h, fallback.darker()));
                    g2.fillRect(0, 0, w, h);
                } else if (loadFailed && fallbackGlyph != null && !fallbackGlyph.isBlank()) {
                    g2.setColor(Color.WHITE);
                    g2.setFont(new Font("SansSerif", Font.BOLD, 18));
                    FontMetrics fm = g2.getFontMetrics();
                    int tx = (w - fm.stringWidth(fallbackGlyph)) / 2;
                    int ty = (h - fm.getHeight()) / 2 + fm.getAscent();
                    g2.drawString(fallbackGlyph, tx, ty);
                }
            } else if (cover) {
                double s = Math.max((double) w / i.getWidth(), (double) h / i.getHeight());
                int dw = (int) (i.getWidth() * s), dh = (int) (i.getHeight() * s);
                g2.drawImage(i, (w - dw) / 2, (h - dh) / 2, dw, dh, null);
            } else {
                double s = Math.min((double) w / i.getWidth(), (double) h / i.getHeight());
                int dw = (int) (i.getWidth() * s), dh = (int) (i.getHeight() * s);
                g2.drawImage(i, (w - dw) / 2, (h - dh) / 2, dw, dh, null);
            }
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KirkiesLoginForm().setVisible(true));
    }
}
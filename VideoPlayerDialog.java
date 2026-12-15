import java.awt.*;
import java.awt.event.AWTEventListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import javax.swing.*;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.util.Duration;

/**
 * Full-screen video player for a local video file.
 * The video itself is JavaFX (MediaPlayer + MediaView), the controls are Swing.
 * JFXPanel is the bridge that lets JavaFX show inside a Swing window.
 *
 * The control bar floats over the video. It shows when the mouse moves and hides
 * after a few seconds of no movement. Press ESC or the Close button to leave.
 */
public class VideoPlayerDialog extends JDialog {

    private static final int HIDE_DELAY_MS = 3000; // controls hide after 3 seconds without mouse movement

    private final JFXPanel videoPanel = new JFXPanel();
    private final JButton playPauseButton = new JButton("Pause");
    private final JSlider volumeSlider = new JSlider(0, 100, 50); // 0% - 100%
    private final JLabel volumeLabel = new JLabel("50%");
    private final JLabel currentTimeLabel = new JLabel("0:00", SwingConstants.LEFT);
    private final JLabel totalTimeLabel = new JLabel("0:00", SwingConstants.RIGHT);
    private final SeekBar seekBar = new SeekBar(this::seekToFraction);

    private JPanel controls; // the floating control bar

    private volatile MediaPlayer player; // the JavaFX video player
    private volatile double totalSeconds = 0; // length of the video
    private volatile boolean closed = false;
    private boolean playing = true;
    private long lastSeekMillis = 0; // used so the bar doesn't jump back right after a seek

    // Counts down; when it finishes, the controls hide
    private final Timer hideTimer = new Timer(HIDE_DELAY_MS, e -> hideControls());

    // Listens to mouse movement anywhere in this window and shows the controls
    private final AWTEventListener mouseWatcher = event -> {
        Object source = event.getSource();
        // isDescendingFrom is true for this window itself and for anything inside it
        if (source instanceof Component && SwingUtilities.isDescendingFrom((Component) source, this)) {
            showControls();
        }
    };

    public VideoPlayerDialog(Window owner, String movieTitle, String videoPath) {
        super(owner, movieTitle, ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Same trick as MainFrame: no title bar + same size as the screen = full screen,
        // so it fits any resolution automatically.
        setUndecorated(true);
        setBounds(GraphicsEnvironment.getLocalGraphicsEnvironment()
                .getDefaultScreenDevice().getDefaultConfiguration().getBounds());

        videoPanel.setFocusable(false);  // so the ESC key still reaches this window
        Platform.setImplicitExit(false); // keep JavaFX alive after this window closes
        controls = buildControls(movieTitle);

        // Two layers: the video fills everything, the control bar floats at the bottom
        JLayeredPane layers = new JLayeredPane() {
            @Override
            public void doLayout() {
                videoPanel.setBounds(0, 0, getWidth(), getHeight());
                int barHeight = controls.getPreferredSize().height;
                controls.setBounds(0, getHeight() - barHeight, getWidth(), barHeight);
            }
        };
        layers.setOpaque(true);
        layers.setBackground(Color.BLACK);
        layers.setFocusable(true);
        layers.add(videoPanel, JLayeredPane.DEFAULT_LAYER);
        layers.add(controls, JLayeredPane.PALETTE_LAYER);
        setContentPane(layers);

        // Press ESC to close the video
        layers.registerKeyboardAction(
                e -> dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                layers.requestFocusInWindow();
            }
        });

        // Start watching the mouse; the controls start visible, then hide after the delay
        hideTimer.setRepeats(false);
        hideTimer.start();
        Toolkit.getDefaultToolkit().addAWTEventListener(mouseWatcher,
                AWTEvent.MOUSE_MOTION_EVENT_MASK | AWTEvent.MOUSE_EVENT_MASK);

        startVideo(videoPath);
    }

    /** Builds the floating bar: seek bar on top, buttons and volume below. */
    private JPanel buildControls(String movieTitle) {
        Font timeFont = Theme.textFont(18, true);
        Font textFont = Theme.textFont(16, false);

        // --- Top row: current time | seek bar | total time ---
        for (JLabel label : new JLabel[]{currentTimeLabel, totalTimeLabel}) {
            label.setFont(timeFont);
            label.setForeground(Color.WHITE);
            label.setPreferredSize(new Dimension(Theme.px(100), Theme.px(30))); // fixed width, no jumping
        }
        JPanel progressRow = new JPanel(new BorderLayout(Theme.px(15), 0));
        progressRow.setOpaque(false);
        progressRow.add(currentTimeLabel, BorderLayout.WEST);
        progressRow.add(seekBar, BorderLayout.CENTER);
        progressRow.add(totalTimeLabel, BorderLayout.EAST);

        // --- Bottom row, left: Pause/Play + volume ---
        playPauseButton.setFont(textFont);
        playPauseButton.setFocusable(false);
        playPauseButton.addActionListener(e -> togglePlayPause());

        JLabel volumeText = new JLabel("Volume");
        volumeText.setFont(textFont);
        volumeText.setForeground(Color.WHITE);
        volumeLabel.setFont(textFont);
        volumeLabel.setForeground(Color.WHITE);

        volumeSlider.setOpaque(false);
        volumeSlider.setFocusable(false);
        volumeSlider.setPreferredSize(new Dimension(Theme.px(180), volumeSlider.getPreferredSize().height));
        volumeSlider.addChangeListener(e -> {
            int value = volumeSlider.getValue();
            volumeLabel.setText(value + "%");
            Platform.runLater(() -> {
                if (player != null) player.setVolume(value / 100.0); // MediaPlayer wants 0.0 - 1.0
            });
        });

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.px(15), 0));
        left.setOpaque(false);
        left.add(playPauseButton);
        left.add(volumeText);
        left.add(volumeSlider);
        left.add(volumeLabel);

        // --- Bottom row, middle: movie title ---
        JLabel title = new JLabel(movieTitle, SwingConstants.CENTER);
        title.setFont(Theme.textFont(20, true));
        title.setForeground(Color.WHITE);

        // --- Bottom row, right: Close button ---
        JButton closeButton = new JButton("Close (ESC)");
        closeButton.setFont(textFont);
        closeButton.setFocusable(false);
        closeButton.addActionListener(e -> dispose());
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        right.setOpaque(false);
        right.add(closeButton);

        JPanel buttonRow = new JPanel(new BorderLayout());
        buttonRow.setOpaque(false);
        buttonRow.add(left, BorderLayout.WEST);
        buttonRow.add(title, BorderLayout.CENTER);
        buttonRow.add(right, BorderLayout.EAST);

        // --- The bar itself: semi-see-through black background ---
        JPanel bar = new JPanel(new BorderLayout(0, Theme.px(8))) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(new Color(0, 0, 0, 190));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bar.setOpaque(false);
        bar.setBorder(Theme.padding(15, 30, 20, 30));
        bar.add(progressRow, BorderLayout.NORTH);
        bar.add(buttonRow, BorderLayout.CENTER);
        return bar;
    }

    // ---------- Showing / hiding the controls ----------

    /** Called on every mouse movement: show the bar and restart the countdown. */
    private void showControls() {
        if (!controls.isVisible()) controls.setVisible(true);
        hideTimer.restart();
    }

    /** Called when the countdown ends. Doesn't hide while the user is dragging the seek bar. */
    private void hideControls() {
        if (seekBar.isDragging()) {
            hideTimer.restart();
            return;
        }
        controls.setVisible(false);
    }

    // ---------- Video ----------

    /** Creates the JavaFX player and starts playing. JavaFX code must run on the JavaFX thread. */
    private void startVideo(String videoPath) {
        double startVolume = volumeSlider.getValue() / 100.0;

        Platform.runLater(() -> {
            if (closed) return;
            try {
                Media media = new Media(new File(videoPath).toURI().toString());
                player = new MediaPlayer(media);
                player.setVolume(startVolume);

                // When the video is ready we know how long it is
                player.setOnReady(() -> {
                    double total = player.getTotalDuration().toSeconds();
                    totalSeconds = total;
                    SwingUtilities.invokeLater(() -> totalTimeLabel.setText(formatTime(total)));
                });

                // Called again and again while playing: move the seek bar and the time
                player.currentTimeProperty().addListener((observable, oldTime, newTime) -> {
                    double seconds = newTime.toSeconds();
                    SwingUtilities.invokeLater(() -> updateProgress(seconds));
                });

                // When the video ends: go back to the start and wait for Play
                player.setOnEndOfMedia(() -> {
                    player.seek(Duration.ZERO);
                    player.pause();
                    SwingUtilities.invokeLater(() -> setPlaying(false));
                });
                player.setOnError(() -> showError(String.valueOf(player.getError())));

                MediaView view = new MediaView(player);
                view.setPreserveRatio(true); // keep the video's shape, no stretching

                StackPane root = new StackPane(view);
                root.setStyle("-fx-background-color: black;");
                Scene scene = new Scene(root);

                // The video always follows the size of the window, so it fills the screen
                view.fitWidthProperty().bind(scene.widthProperty());
                view.fitHeightProperty().bind(scene.heightProperty());

                videoPanel.setScene(scene);

                player.play();
            } catch (Exception ex) {
                showError(ex.getMessage());
            }
        });
    }

    /** Moves the seek bar and the time label while the video plays. */
    private void updateProgress(double seconds) {
        // Right after the user jumped, ignore old time values for a moment so the bar doesn't flicker back
        if (System.currentTimeMillis() - lastSeekMillis < 500) return;

        currentTimeLabel.setText(formatTime(seconds));
        if (totalSeconds > 0) seekBar.setProgress(seconds / totalSeconds);
    }

    /** Called by the seek bar when the user clicks or drags: jump to that part of the video. */
    private void seekToFraction(double fraction) {
        double total = totalSeconds;
        if (total <= 0) return; // length not known yet
        double target = fraction * total;

        lastSeekMillis = System.currentTimeMillis();
        currentTimeLabel.setText(formatTime(target));
        Platform.runLater(() -> {
            if (player != null) player.seek(Duration.seconds(target));
        });
    }

    /** Turns seconds into text like 4:05 or 1:58:30. */
    private static String formatTime(double seconds) {
        int total = (int) Math.max(0, seconds);
        int hours = total / 3600;
        int minutes = (total % 3600) / 60;
        int secs = total % 60;
        if (hours > 0) return String.format("%d:%02d:%02d", hours, minutes, secs);
        return String.format("%d:%02d", minutes, secs);
    }

    /** Pause button <-> Play button. */
    private void togglePlayPause() {
        boolean shouldPlay = !playing;
        Platform.runLater(() -> {
            if (player == null) return;
            if (shouldPlay) player.play(); else player.pause();
        });
        setPlaying(shouldPlay);
    }

    /** Remembers the state and updates the button text. */
    private void setPlaying(boolean isPlaying) {
        playing = isPlaying;
        playPauseButton.setText(isPlaying ? "Pause" : "Play");
    }

    private void showError(String message) {
        SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this,
                "Could not play this video.\n"
                        + "JavaFX plays .mp4 files with H.264 video and AAC audio.\n\n" + message));
    }

    /** Stops the video (and its sound) and the mouse watching when the window closes. */
    @Override
    public void dispose() {
        closed = true;
        hideTimer.stop();
        Toolkit.getDefaultToolkit().removeAWTEventListener(mouseWatcher);
        Platform.runLater(() -> {
            if (player != null) {
                player.stop();
                player.dispose();
            }
        });
        super.dispose();
    }
}
import java.awt.*;
import java.util.List;
import javax.swing.*;

/** The black main area: "Movies" title, search box, banner, and the "Now Showing" cards. */
public class MoviesPanel extends JPanel {

    private final List<Movie> allMovies = MediaConfig.getMovies();
    private final JPanel cardRow = new JPanel(); // holds the movie cards

    public MoviesPanel() {
        setBackground(Color.BLACK);
        setLayout(new BorderLayout(0, Theme.px(15)));
        setBorder(Theme.padding(20, 30, 30, 30));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildBody(), BorderLayout.CENTER);

        showMovies(""); // show everything at the start
    }

    /** Top row: "Movies" on the left, search box on the right. */
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("Movies");
        title.setFont(Theme.titleFont(64));
        title.setForeground(Theme.YELLOW);

        // Right side of the header: the search box and the Logout button next to each other
        JPanel rightSide = new JPanel(new FlowLayout(FlowLayout.RIGHT, Theme.px(20), 0));
        rightSide.setOpaque(false);
        rightSide.add(new SearchBar(this::showMovies));
        rightSide.add(new LogoutButton());

        // Wrapper keeps them vertically centered
        JPanel rightHolder = new JPanel(new GridBagLayout());
        rightHolder.setOpaque(false);
        rightHolder.add(rightSide);

        header.add(title, BorderLayout.WEST);
        header.add(rightHolder, BorderLayout.EAST);
        return header;
    }

    /**
     * Banner, "Now Showing:" label and the card row.
     * GridBagLayout "weights" decide how leftover space is shared,
     * so the banner and the cards always stretch to fill the screen.
     */
    private JPanel buildBody() {
        JPanel body = new JPanel(new GridBagLayout());
        body.setOpaque(false);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.BOTH;

        // Banner (45% of the free height)
        c.gridy = 0;
        c.weighty = 0.45;
        body.add(new ImagePanel(MediaConfig.BANNER, "Featured Banner", true), c);

        // "Now Showing:" label (only as tall as the text)
        JLabel now = new JLabel("<html><u>Now Showing:</u></html>");
        now.setFont(Theme.titleFont(44));
        now.setForeground(Color.WHITE);
        c.gridy = 1;
        c.weighty = 0;
        c.insets = new Insets(Theme.px(20), 0, Theme.px(15), 0);
        body.add(now, c);

        // Movie cards (55% of the free height)
        cardRow.setOpaque(false);
        c.gridy = 2;
        c.weighty = 0.55;
        c.insets = new Insets(0, 0, 0, 0);
        body.add(cardRow, c);

        return body;
    }

    /**
     * Fills the card row. Only movies whose title contains the search text get a card,
     * the other slots stay empty so the cards keep the same size while searching.
     */
    private void showMovies(String searchText) {
        String search = searchText.trim().toLowerCase();

        cardRow.removeAll();
        cardRow.setLayout(new GridLayout(1, allMovies.size(), Theme.px(30), 0));

        for (Movie movie : allMovies) {
            if (movie.title.toLowerCase().contains(search)) {
                cardRow.add(new MovieCard(movie));
            } else {
                JPanel emptySlot = new JPanel();
                emptySlot.setOpaque(false);
                cardRow.add(emptySlot);
            }
        }
        cardRow.revalidate();
        cardRow.repaint();
    }
}
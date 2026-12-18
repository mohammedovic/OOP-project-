import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GUI extends JFrame {


    private ArrayList<LibraryItem> items = new ArrayList<LibraryItem>();
    private ArrayList<LibraryItem> visibleItems = new ArrayList<LibraryItem>();
    private DefaultListModel<String> list = new DefaultListModel<>();
    private JList<String> showList = new JList<>(list);
    private JTextArea detailsArea = new JTextArea("Select an item to see its details.");

    private CardLayout cardLayout = new CardLayout();
    private JPanel cards = new JPanel(cardLayout);
    private JLabel sectionTitle = new JLabel("" , SwingConstants.CENTER);
    private JButton addBtn;
    private boolean showingBooks = true;

    public GUI()
    {
        super("Library");
        setSize(1100 , 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cards.add(buildHomePanel() , "HOME");
        cards.add(buildListPanel() , "LIST");
        add(cards);

        items.add(new Book("OOP" , 2007 , 307 , "Rudolf" , 450));
        items.add(new Book("Data Structure & Algorithms" , 2020 , 3070 , "Jay Wengrow" , 780));
        items.add(new Book("100M deals" , 2021 , 330 , "Alex Hormozi" , 164));
        items.add(new Book("Clean Code" , 2008 , 101 , "Robert C. Martin" , 464));
        items.add(new Book("Effective Java" , 2018 , 102 , "Joshua Bloch" , 416));
        items.add(new Book("Designing Data-Intensive Applications" , 2017 , 103 , "Martin Kleppmann" , 616));
        items.add(new Book("The Pragmatic Programmer" , 2019 , 104 , "David Thomas & Andrew Hunt" , 352));
        items.add(new Book("Zero to One" , 2014 , 105 , "Peter Thiel & Blake Masters" , 224));
        items.add(new Book("The Lean Startup" , 2011 , 106 , "Eric Ries" , 336));
        items.add(new Book("Good to Great" , 2001 , 107 , "Jim Collins" , 320));
        items.add(new Book("The Hard Thing About Hard Things" , 2014 , 108 , "Ben Horowitz" , 304));
        items.add(new Book("The Information: A History, a Theory, a Flood" , 2011 , 109 , "James Gleick" , 544));
        items.add(new Book("Data Science for Business" , 2013 , 110 , "Foster Provost & Tom Fawcett" , 413));
        items.add(new Book("Rich Dad Poor Dad" , 1997 , 111 , "Robert T. Kiyosaki" , 336));
        items.add(new Book("The 7 Habits of Highly Effective People" , 1989 , 112 , "Stephen R. Covey" , 381));
        items.add(new Book("Atomic Habits" , 2018 , 113 , "James Clear" , 320));
        items.add(new Book("The Power of Habit" , 2012 , 114 , "Charles Duhigg" , 371));
        items.add(new Book("Tiny Habits" , 2020 , 115 , "BJ Fogg" , 320));
        items.add(new Book("The 8th Habit" , 2004 , 116 , "Stephen R. Covey" , 409));
        items.add(new Book("Can't Hurt Me" , 2018 , 117 , "David Goggins" , 364));
        items.add(new Book("Clear Thinking" , 2023 , 118 , "Shane Parrish" , 304));
        items.add(new Book("40 (Arba'oun)" , 2018 , 119 , "Ahmed Al-Shugairi" , 305));
        items.add(new Book("Think and Grow Rich" , 1937 , 120 , "Napoleon Hill" , 238));
        items.add(new Book("Who Moved My Cheese?" , 1998 , 121 , "Spencer Johnson" , 96));
        items.add(new Book("Men Are from Mars, Women Are from Venus", 1992, 122, "John Gray", 368));
        items.add(new Book("Think Again", 2021, 122, "Adam Grant", 320));
        items.add(new Book("How to Win Friends and Influence People", 1936, 122, "Dale Carnegie", 288));

        items.add(new Magazine("Batoot" , 2016 , 305 , "Disney"));
        items.add(new Magazine("Weekly Shonen Jump", 1968, 306, "Shueisha"));
        items.add(new Magazine("Weekly Shonen Magazine", 1959, 307, "Kodansha"));
        items.add(new Magazine("Weekly Shonen Sunday", 1959, 308, "Shogakukan"));
        items.add(new Magazine("Newtype", 1985, 309, "Kadokawa Shoten"));
        items.add(new Magazine("Animedia", 1981, 310, "Gakken"));
        items.add(new Magazine("Animage", 1978, 311, "Tokuma Shoten"));
        items.add(new Magazine("V Jump", 1993, 312, "Shueisha"));
        items.add(new Magazine("Ultra Jump", 1999, 313, "Shueisha"));
        items.add(new Magazine("Hunter x Hunter", 2011, 322, "Madhouse"));
        items.add(new Magazine("Fullmetal Alchemist: Brotherhood", 2009, 323, "Bones"));
        items.add(new Magazine("Naruto Shippuden", 2007, 324, "Studio Pierrot"));
        items.add(new Magazine("Jujutsu Kaisen", 2020, 325, "MAPPA"));
        items.add(new Magazine("Demon Slayer", 2019, 326, "ufotable"));
        items.add(new Magazine("Chainsaw Man", 2022, 327, "MAPPA"));
        items.add(new Magazine("Vinland Saga", 2019, 328, "Wit Studio"));
        items.add(new Magazine("Hajime no Ippo", 2000, 329, "Madhouse"));
        items.add(new Magazine("Mob Psycho 100", 2016, 330, "Bones"));
        items.add(new Magazine("Attack on Titan", 2013, 331, "Wit Studio"));
        items.add(new Magazine("The Amazing Spider-Man", 1963, 332, "Marvel Comics"));
        items.add(new Magazine("Ultimate Spider-Man", 2000, 333, "Marvel Comics"));
        items.add(new Magazine("Spider-Man: Blue", 2002, 334, "Marvel Comics"));
        items.add(new Magazine("Kraven's Last Hunt", 1987, 335, "Marvel Comics"));
        items.add(new Magazine("Spider-Verse", 2014, 336, "Marvel Comics"));
        items.add(new Magazine("Spider-Man: Life Story", 2019, 337, "Marvel Comics"));
        items.add(new Magazine("Spider-Man: Into the Spider-Verse", 2018, 338, "Sony Pictures"));
        items.add(new Magazine("Spider-Man: Across the Spider-Verse", 2023, 339, "Sony Pictures"));
        items.add(new Magazine("Spider-Man: No Way Home", 2021, 340, "Marvel Studios"));

        cardLayout.show(cards , "HOME");
    }


    private JPanel buildHomePanel()
    {
        JPanel home = new JPanel(new BorderLayout());
        home.setBackground(new Color(30 , 41 , 59));

        JLabel header = new JLabel("Library System" , SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI" , Font.BOLD , 25));
        header.setOpaque(true);
        header.setBackground(new Color(30 , 41 , 59));
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(15 , 0 , 15 , 0));
        home.add(header , BorderLayout.NORTH);

        JButton booksBtn = createButton("Books" , new Color(34 , 111 , 94));
        JButton magazinesBtn = createButton("Magazines" , new Color(34 , 111 , 94));
        booksBtn.setFont(new Font("Segoe UI" , Font.BOLD , 24));
        magazinesBtn.setFont(new Font("Segoe UI" , Font.BOLD , 24));

        JPanel buttonsPnl = new JPanel(new GridLayout(1 , 2 , 30 , 0));
        buttonsPnl.setOpaque(false);
        buttonsPnl.setPreferredSize(new Dimension(520 , 150));
        buttonsPnl.add(booksBtn);
        buttonsPnl.add(magazinesBtn);

        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.add(buttonsPnl);
        home.add(center , BorderLayout.CENTER);

        booksBtn.addActionListener(e -> openSection(true));
        magazinesBtn.addActionListener(e -> openSection(false));

        return home;
    }


    private JPanel buildListPanel()
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30 , 41 , 59));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30 , 41 , 59));
        header.setBorder(BorderFactory.createEmptyBorder(8 , 10 , 8 , 10));

        JButton backBtn = new JButton("< Back");
        backBtn.setFont(new Font("Segoe UI" , Font.BOLD , 16));
        backBtn.setFocusPainted(false);
        header.add(backBtn , BorderLayout.WEST);

        sectionTitle.setFont(new Font("Segoe UI" , Font.BOLD , 25));
        sectionTitle.setForeground(Color.WHITE);
        header.add(sectionTitle , BorderLayout.CENTER);
        panel.add(header , BorderLayout.NORTH);

        showList.setFont(new Font("Segoe UI" , Font.BOLD , 18));
        showList.setFixedCellHeight(38);
        showList.setBackground(new Color(38 , 52 , 74));
        showList.setForeground(Color.WHITE);
        showList.setSelectionBackground(new Color(237, 238, 239));
        showList.setSelectionForeground(Color.BLACK);
        showList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane listScroll = new JScrollPane(showList);
        listScroll.setBorder(BorderFactory.createLineBorder(new Color(100 , 116 , 139)));
        listScroll.getViewport().setBackground(new Color(38 , 52 , 74));
        panel.add(listScroll, BorderLayout.CENTER);

        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Segoe UI" , Font.ITALIC , 19));
        detailsArea.setMargin(new Insets(15, 15, 15, 15));
        detailsArea.setBackground(new Color(38 , 52 , 74));
        detailsArea.setForeground(Color.WHITE);

        JScrollPane detailsScroll = new JScrollPane(detailsArea);
        detailsScroll.setBorder(null);
        detailsScroll.getViewport().setBackground(new Color(38 , 52 , 74));

        JPanel detailsWrap = new JPanel(new BorderLayout());
        detailsWrap.setBackground(new Color(30 , 41 , 59));
        javax.swing.border.TitledBorder detailsBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100 , 116 , 139)) , "Details");
        detailsBorder.setTitleColor(Color.WHITE);
        detailsWrap.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0 , 5 , 5 , 5) , detailsBorder));
        detailsWrap.add(detailsScroll , BorderLayout.CENTER);
        detailsWrap.setPreferredSize(new Dimension(380 , 0));
        panel.add(detailsWrap, BorderLayout.EAST);

        showList.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            showDetails();
        });

        addBtn = createButton("Add Book" , new Color(34 , 111 , 94));
        JButton borrow = createButton("Borrow", new Color(52, 120, 246));
        JButton returnbtn = createButton("Return", new Color(239, 83, 80));

        JPanel btnPnl = new JPanel(new GridLayout(1, 3, 15, 0));
        btnPnl.setBackground(new Color(30 , 41 , 59));
        btnPnl.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        btnPnl.add(addBtn);
        btnPnl.add(borrow);
        btnPnl.add(returnbtn);
        panel.add(btnPnl, BorderLayout.SOUTH);

        backBtn.addActionListener(e -> cardLayout.show(cards , "HOME"));
        addBtn.addActionListener(e -> {
            if (showingBooks) addBookItem();
            else addMagazineItem();
        });
        borrow.addActionListener(e -> borrowSelected());
        returnbtn.addActionListener(e -> returnSelected());

        return panel;
    }


    private void openSection(boolean books)
    {
        showingBooks = books;
        sectionTitle.setText(books ? "Books" : "Magazines");
        addBtn.setText(books ? "Add Book" : "Add Magazine");
        showList.clearSelection();
        refresh();
        cardLayout.show(cards , "LIST");
    }


    private JButton createButton(String txt , Color c)
    {
        JButton btn = new JButton(txt);
        btn.setFont(new Font("Segoe UI" , Font.HANGING_BASELINE , 20));
        btn.setBackground(c);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(0 , 50));
        return btn;
    }


    private void showDetails()
    {
        int index = showList.getSelectedIndex();
        if (index == -1)
            detailsArea.setText("Select an item to see its details.");
        else
            detailsArea.setText(visibleItems.get(index).getDetails());
    }


    private void refresh()
    {
        int selected = showList.getSelectedIndex();
        list.clear();
        visibleItems.clear();
        for(LibraryItem i : items)
        {
            boolean isBook = i instanceof Book;
            if (isBook == showingBooks)
            {
                visibleItems.add(i);
                list.addElement(i.getTitle());
            }
        }
        if (selected != -1 && selected < visibleItems.size()) showList.setSelectedIndex(selected);
        showDetails();
    }

    private void borrowSelected()
    {
        int index = showList.getSelectedIndex();
        if (index == -1)
        {
            JOptionPane.showMessageDialog(this, "Please select an item first.","No selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        LibraryItem item = visibleItems.get(index);
        if (item.isBorrow())
        {
            JOptionPane.showMessageDialog(this, "This item is already borrowed.","Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        item.setAvailable(false);
        refresh();
        JOptionPane.showMessageDialog(this, "You borrowed: " + item.getTitle());
    }

    private void returnSelected()
    {
        int index = showList.getSelectedIndex();
        if (index == -1)
        {
            JOptionPane.showMessageDialog(this, "Please select an item first.",
                    "No selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        LibraryItem item = visibleItems.get(index);
        if (!item.isBorrow())
        {
            JOptionPane.showMessageDialog(this, "This item is not borrowed.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String input = JOptionPane.showInputDialog(this,
                "How many days late? (0 if on time)", "Return item",
                JOptionPane.QUESTION_MESSAGE);
        if (input == null) return;

        try
        {
            int daysLate = Integer.parseInt(input.trim());
            if (daysLate < 0)
            {
                JOptionPane.showMessageDialog(this, "Days late cannot be negative.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double fee = item.calcFee(daysLate);
            item.setAvailable(true);
            refresh();
            JOptionPane.showMessageDialog(this,
                    "Returned: " + item.getTitle() + "\n"
                            + String.format("Late fee: %.2f EGP", fee));
        }
        catch (NumberFormatException ex)
        {
            JOptionPane.showMessageDialog(this, "Please enter a whole number.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private boolean idExists(int id)
    {
        for (LibraryItem i : items)
        {
            if (i.getID() == id) return true;
        }
        return false;
    }

    private void showError(String message)
    {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void addBookItem()
    {
        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField yearField = new JTextField();
        JTextField pagesField = new JTextField();
        Object[] form = {
                "ID:", idField,
                "Title:", titleField,
                "Author:", authorField,
                "Publish year:", yearField,
                "Pages:", pagesField
        };

        int result = JOptionPane.showConfirmDialog(this, form, "Add Book",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return;

        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        if (title.isEmpty() || author.isEmpty())
        {
            showError("Title and author cannot be empty.");
            return;
        }

        try
        {
            int id = Integer.parseInt(idField.getText().trim());
            int year = Integer.parseInt(yearField.getText().trim());
            int pages = Integer.parseInt(pagesField.getText().trim());
            if (id <= 0 || year <= 0 || pages <= 0)
            {
                showError("ID, year and pages must be positive numbers.");
                return;
            }
            if (idExists(id))
            {
                showError("This ID already exists. Enter a different ID.");
                return;
            }

            items.add(new Book(title, year, id, author, pages));
            refresh();
            showList.setSelectedIndex(visibleItems.size() - 1);
        }
        catch (NumberFormatException ex)
        {
            showError("ID, year and pages must be numbers.");
        }
    }

    private void addMagazineItem()
    {
        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField publisherField = new JTextField();
        JTextField yearField = new JTextField();
        Object[] form = {
                "ID:", idField,
                "Title:", titleField,
                "Publisher:", publisherField,
                "Publish year:", yearField
        };

        int result = JOptionPane.showConfirmDialog(this, form, "Add Magazine",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return;

        String title = titleField.getText().trim();
        String publisher = publisherField.getText().trim();
        if (title.isEmpty() || publisher.isEmpty())
        {
            showError("Title and publisher cannot be empty.");
            return;
        }

        try
        {
            int id = Integer.parseInt(idField.getText().trim());
            int year = Integer.parseInt(yearField.getText().trim());
            if (id <= 0 || year <= 0)
            {
                showError("ID and year must be positive numbers.");
                return;
            }
            if (idExists(id))
            {
                showError("This ID already exists. Enter a different ID.");
                return;
            }

            items.add(new Magazine(title, year, id, publisher));
            refresh();
            showList.setSelectedIndex(visibleItems.size() - 1);
        }
        catch (NumberFormatException ex)
        {
            showError("ID and year must be numbers.");
        }
    }


}
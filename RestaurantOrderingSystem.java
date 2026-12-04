
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.print.PrinterException;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.io.File;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RestaurantOrderingSystem extends JFrame {

    String[] categories = {
        "All", "South Indian", "North Indian", "Chaats",
        "Fast Food", "Italian", "Chinese", "Desserts", "Beverages"
    };

    String[][] menu = {
        {"Idli", "Thatte Idli", "Masala Dosa", "Set Dosa", "Benne Dosa",
         "Uttappam", "Ven Pongal", "South Indian Meals", "Bisi Bele Bath", "Veg Biryani"},

        {"Chole Bhature", "Aloo Paratha", "Paneer Tikka", "Dal Makhani",
         "Paneer Butter Masala", "Shahi Paneer", "Malai Kofta", "Butter Naan",
         "Jeera Rice", "Veg Dum Biryani"},

        {"Pani Puri", "Sev Puri", "Dahi Puri", "Bhel Puri", "Papdi Chaat",
         "Raj Kachori", "Masala Puri", "Aloo Tikki Chaat", "Pav Bhaji", "Vada Pav"},

        {"Aloo Tikki Burger", "Veg Cheese Burger", "Paneer Burger",
         "Grilled Cheese Sandwich", "Veg Club Sandwich", "Bombay Masala Sandwich",
         "Paneer Tikka Roll", "Veg Frankie", "Classic French Fries", "Peri-Peri Fries"},

        {"Margherita Pizza", "Veggie Supreme Pizza", "Paneer Tikka Pizza",
         "Corn & Cheese Pizza", "White Sauce Pasta", "Red Sauce Pasta",
         "Pink Sauce Pasta", "Mac & Cheese", "Classic Garlic Bread", "Veg Lasagna"},

        {"Gobi Manchurian", "Paneer Chilli", "Crispy Baby Corn",
         "Chilli Mushroom", "Veg Spring Rolls", "Steamed Veg Momos",
         "Honey Chilli Potato", "Veg Fried Rice", "Veg Hakka Noodles",
         "Veg Manchurian Gravy"},

        {"Gulab Jamun", "Rasmalai", "Rasgulla", "Jalebi", "Gajar Ka Halwa",
         "Mysore Pak", "Chocolate Truffle Pastry (Eggless)",
         "Brownie with Ice Cream (Eggless)", "Vanilla Ice Cream", "Chocolate Ice Cream"},

        {"South Indian Filter Coffee", "Masala Chai", "Hot Chocolate",
         "Badam Milk", "Sweet Lassi", "Mango Lassi", "Masala Buttermilk",
         "Fresh Lime Soda", "Cold Coffee", "Chocolate Milkshake"}
    };

    int[][] prices = {
        {120, 75, 75, 105, 60, 105, 80, 150, 100, 120},
        {120, 80, 150, 130, 160, 150, 140, 40, 100, 160},
        {40, 50, 60, 50, 70, 100, 60, 80, 100, 60},
        {70, 90, 110, 80, 100, 100, 140, 100, 60, 80},
        {150, 200, 160, 120, 100, 100, 120, 150, 80, 180},
        {100, 140, 160, 120, 100, 100, 120, 150, 80, 180},
        {30, 50, 30, 40, 60, 80, 50, 100, 50, 50},
        {30, 20, 80, 40, 60, 70, 30, 60, 50, 80}
    };

    ArrayList<CartItem> cart = new ArrayList<>();

    Color brown = new Color(76, 43, 29);
    Color orange = new Color(218, 87, 28);
    Color cream = new Color(255, 247, 237);
    Color lightOrange = new Color(250, 226, 202);
    Color gold = new Color(255, 177, 111);

    JPanel rootPanel;
    JPanel menuCards;
    JPanel footer;

    JButton cartButton;
    JTextField searchField;

    int selectedCategory = 0;

    public RestaurantOrderingSystem() {

        setTitle("BiteBliss - Restaurant Ordering System");
        setSize(1200, 700);
        setMinimumSize(new Dimension(900, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        showMenuPage();

        setVisible(true);
    }

    // MAIN MENU PAGE

    void showMenuPage() {

        rootPanel = new JPanel(new BorderLayout());
        rootPanel.setBackground(cream);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(brown);
        header.setPreferredSize(new Dimension(1250, 115));
        header.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 10));

        JPanel logoPanel = new JPanel();
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.setBackground(brown);

        JLabel logo = new JLabel("BITEBLISS");
        logo.setFont(new Font("Serif", Font.BOLD, 30));
        logo.setForeground(gold);

        JLabel tagline = new JLabel("A world of flavours, served with love");
        tagline.setFont(new Font("Serif", Font.PLAIN, 15));
        tagline.setForeground(Color.WHITE);

        logoPanel.add(logo);
        logoPanel.add(Box.createVerticalStrut(12));
        logoPanel.add(tagline);

        JLabel slogan = new JLabel("GOOD FOOD, GOOD MOOD");
        slogan.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 22));
        slogan.setForeground(gold);
        slogan.setHorizontalAlignment(JLabel.CENTER);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setBackground(brown);

        searchField = new JTextField(15);
        searchField.setPreferredSize(new Dimension(200, 38));

        JButton searchButton = new JButton("Search");
        searchButton.setBackground(orange);
        searchButton.setForeground(Color.WHITE);
        searchButton.setPreferredSize(new Dimension(80, 38));
        searchButton.setFocusPainted(false);

        searchButton.addActionListener(e -> searchMenu());
        searchField.addActionListener(e -> searchMenu());

        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        header.add(logoPanel, BorderLayout.WEST);
        header.add(slogan, BorderLayout.CENTER);
        header.add(searchPanel, BorderLayout.EAST);

        rootPanel.add(header, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(cream);
        mainPanel.setMinimumSize(new Dimension(0, 0));

        // CATEGORY SIDEBAR

        JPanel categoryPanel = new JPanel();
        categoryPanel.setLayout(new BoxLayout(categoryPanel, BoxLayout.Y_AXIS));
        categoryPanel.setBackground(cream);
        categoryPanel.setBorder(BorderFactory.createEmptyBorder(20, 19, 15, 17));
        categoryPanel.setPreferredSize(new Dimension(225, 550));

        JLabel categoryHeading = new JLabel("EXPLORE MENU");
        categoryHeading.setFont(new Font("Arial", Font.BOLD, 16));
        categoryHeading.setForeground(brown);

        categoryPanel.add(categoryHeading);
        categoryPanel.add(Box.createVerticalStrut(18));

        for (int i = 0; i < categories.length; i++) {

            final int index = i;

            JButton button = new JButton(categories[i]);
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));
            button.setMaximumSize(new Dimension(190, 42));
            button.setPreferredSize(new Dimension(190, 42));
            button.setAlignmentX(Component.LEFT_ALIGNMENT);

            if (i == selectedCategory) {
                button.setBackground(orange);
                button.setForeground(Color.WHITE);
            } else {
                button.setBackground(Color.WHITE);
                button.setForeground(brown);
            }

            button.addActionListener(e -> {
                selectedCategory = index;
                showMenuPage();
            });

            categoryPanel.add(button);
            categoryPanel.add(Box.createVerticalStrut(8));
        }

        categoryPanel.add(Box.createVerticalStrut(10));

        JPanel quotePanel = new JPanel();
        quotePanel.setBackground(lightOrange);
        quotePanel.setMaximumSize(new Dimension(190, 80));
        quotePanel.setPreferredSize(new Dimension(190, 80));

        JLabel quote = new JLabel(
            "<html><center><i>Eat Well<br>Live Better ♥</i></center></html>"
        );

        quote.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 18));
        quote.setForeground(orange);

        quotePanel.add(quote);
        categoryPanel.add(quotePanel);

        mainPanel.add(categoryPanel, BorderLayout.WEST);

        // MENU AREA

        JPanel menuArea = new JPanel(new BorderLayout());
        menuArea.setBackground(cream);
        menuArea.setMinimumSize(new Dimension(0, 0));
        menuArea.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));

        JPanel headingPanel = new JPanel(new BorderLayout());
        headingPanel.setBackground(cream);
        headingPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 10, 15));

        JLabel menuHeading = new JLabel("Explore Our Delicious Menu");
        menuHeading.setFont(new Font("Serif", Font.BOLD, 26));
        menuHeading.setForeground(brown);

        JLabel vegetarianLabel = new JLabel("100% PURE VEGETARIAN");
        vegetarianLabel.setFont(new Font("Arial", Font.BOLD, 11));
        vegetarianLabel.setForeground(orange);

        headingPanel.add(menuHeading, BorderLayout.WEST);
        headingPanel.add(vegetarianLabel, BorderLayout.EAST);

        menuArea.add(headingPanel, BorderLayout.NORTH);

        menuCards = new JPanel(new GridLayout(0, 3, 14, 14));
        menuCards.setBackground(cream);
        menuCards.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(menuCards);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getViewport().setBackground(cream);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        menuArea.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(menuArea, BorderLayout.CENTER);

        rootPanel.add(mainPanel, BorderLayout.CENTER);

        // FIXED CART FOOTER

        footer = new JPanel(new BorderLayout());
        footer.setBackground(brown);
        footer.setPreferredSize(new Dimension(1250, 65));
        footer.setMinimumSize(new Dimension(0, 65));
        footer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        footer.setBorder(BorderFactory.createEmptyBorder(7, 20, 7, 20));

        JLabel footerText = new JLabel(
            "BiteBliss  |  Delicious food, happy moments!"
        );

        footerText.setFont(new Font("Arial", Font.BOLD, 14));
        footerText.setForeground(Color.WHITE);

        cartButton = new JButton();
        cartButton.setFont(new Font("Arial", Font.BOLD, 16));
        cartButton.setBackground(orange);
        cartButton.setForeground(Color.WHITE);
        cartButton.setPreferredSize(new Dimension(270, 48));
        cartButton.setMinimumSize(new Dimension(270, 48));
        cartButton.setFocusPainted(false);

        cartButton.addActionListener(e -> showCartPage());

        footer.add(footerText, BorderLayout.WEST);
        footer.add(cartButton, BorderLayout.EAST);

        rootPanel.add(footer, BorderLayout.SOUTH);

        setContentPane(rootPanel);

        displayMenu(selectedCategory);
        updateCartButton();

        revalidate();
        repaint();
    }

    // DISPLAY MENU

    void displayMenu(int categoryIndex) {

        menuCards.removeAll();

        if (categoryIndex == 0) {

            for (int i = 0; i < menu.length; i++) {
                for (int j = 0; j < menu[i].length; j++) {
                    addFoodCard(menu[i][j], prices[i][j], i);
                }
            }

        } else {

            int menuIndex = categoryIndex - 1;

            for (int j = 0; j < menu[menuIndex].length; j++) {
                addFoodCard(menu[menuIndex][j], prices[menuIndex][j], menuIndex);
            }
        }

        menuCards.revalidate();
        menuCards.repaint();
    }

    // LOAD FOOD IMAGE FROM THE LOCAL IMAGES FOLDER

    String normalizeImageName(String name) {

        name = name.toLowerCase();
        name = name.replace("&", "and");
        name = name.replaceAll("[^a-z0-9]", "");

        return name;
    }

    ImageIcon loadLocalImage(String foodName) {

        File folder = new File("images");

        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("Images folder not found: " + folder.getAbsolutePath());
            return null;
        }

        File[] files = folder.listFiles();

        if (files == null) {
            return null;
        }

        String requiredName = normalizeImageName(foodName);

        try {

            for (File file : files) {

                if (!file.isFile()) {
                    continue;
                }

                String fileName = file.getName();
                String lowerName = fileName.toLowerCase();

                if (lowerName.endsWith(".png") ||
                    lowerName.endsWith(".jpg") ||
                    lowerName.endsWith(".jpeg")) {

                    int dotPosition = fileName.lastIndexOf(".");
                    String nameWithoutExtension =
                        fileName.substring(0, dotPosition);

                    if (normalizeImageName(nameWithoutExtension)
                        .equals(requiredName)) {

                        BufferedImage originalImage = ImageIO.read(file);

                        if (originalImage != null) {

                            Image scaledImage = originalImage.getScaledInstance(
                                300, 135, Image.SCALE_SMOOTH
                            );

                            return new ImageIcon(scaledImage);
                        }
                    }
                }
            }

        } catch (Exception ex) {

            System.out.println("Unable to load image: " + foodName);
        }

        return null;
    }

    // FOOD CARD

    void addFoodCard(String foodName, int price, int categoryIndex) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(245, 204, 169)));
        card.setPreferredSize(new Dimension(300, 245));

        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBackground(lightOrange);
        imagePanel.setPreferredSize(new Dimension(300, 135));

        JLabel imageLabel = new JLabel("Image not found", JLabel.CENTER);
        imageLabel.setFont(new Font("Serif", Font.ITALIC, 16));
        imageLabel.setForeground(brown);

        ImageIcon icon = loadLocalImage(foodName);

        if (icon != null) {
            imageLabel.setText("");
            imageLabel.setIcon(icon);
        }

        imagePanel.add(imageLabel, BorderLayout.CENTER);

        JPanel details = new JPanel(new BorderLayout());
        details.setBackground(Color.WHITE);
        details.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.setBackground(Color.WHITE);

        JLabel nameLabel = new JLabel(foodName);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        nameLabel.setForeground(Color.BLACK);

        JLabel categoryLabel = new JLabel(
            categories[categoryIndex + 1] + "  •  Fresh & delicious"
        );

        categoryLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        categoryLabel.setForeground(new Color(160, 80, 45));

        information.add(nameLabel);
        information.add(Box.createVerticalStrut(5));
        information.add(categoryLabel);

        JPanel priceButtonPanel = new JPanel(new BorderLayout());
        priceButtonPanel.setBackground(Color.WHITE);
        priceButtonPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        JLabel priceLabel = new JLabel(
            "₹ " + String.format("%.2f", (double) price)
        );

        priceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        priceLabel.setForeground(orange);

        JButton addButton = new JButton("+ ADD");
        addButton.setBackground(orange);
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Arial", Font.BOLD, 13));
        addButton.setPreferredSize(new Dimension(82, 36));
        addButton.setFocusPainted(false);

        addButton.addActionListener(e -> {

            addToCart(foodName, price);
            updateCartButton();

            showAddedDialog(foodName);
        });

        priceButtonPanel.add(priceLabel, BorderLayout.WEST);
        priceButtonPanel.add(addButton, BorderLayout.EAST);

        details.add(information, BorderLayout.CENTER);
        details.add(priceButtonPanel, BorderLayout.SOUTH);

        card.add(imagePanel, BorderLayout.NORTH);
        card.add(details, BorderLayout.CENTER);

        menuCards.add(card);
    }

    // CENTERED SUCCESS POPUP

    void showAddedDialog(String foodName) {

        JDialog dialog = new JDialog(this, "BiteBliss", true);
        dialog.setSize(450, 370);
        dialog.setResizable(false);
        dialog.setLayout(new BorderLayout());
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(cream);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 10, 20)
        );

        JPanel tickIcon = new JPanel() {

            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                int circleSize = 72;
                int x = (getWidth() - circleSize) / 2;
                int y = (getHeight() - circleSize) / 2;

                g2.setColor(new Color(46, 160, 90));

                g2.fill(new Ellipse2D.Double(
                    x, y, circleSize, circleSize
                ));

                g2.setColor(Color.WHITE);

                g2.setStroke(new BasicStroke(
                    6,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
                ));

                Path2D tick = new Path2D.Double();

                tick.moveTo(x + 19, y + 37);
                tick.lineTo(x + 30, y + 48);
                tick.lineTo(x + 53, y + 24);

                g2.draw(tick);

                g2.dispose();
            }
        };

        tickIcon.setOpaque(false);
        tickIcon.setPreferredSize(new Dimension(90, 90));
        tickIcon.setMinimumSize(new Dimension(90, 90));
        tickIcon.setMaximumSize(new Dimension(90, 90));
        tickIcon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel heading = new JLabel("Added to Your Cart!");
        heading.setFont(new Font("Serif", Font.BOLD, 25));
        heading.setForeground(brown);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel foodLabel = new JLabel(
            "<html><div style='text-align:center;'>" +
            "<b>" + foodName + "</b><br><br>" +
            "Your delicious choice is waiting in your cart!<br>" +
            "Enjoy shopping with BiteBliss ♥" +
            "</div></html>"
        );

        foodLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        foodLabel.setForeground(brown);
        foodLabel.setHorizontalAlignment(SwingConstants.CENTER);
        foodLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        foodLabel.setPreferredSize(new Dimension(380, 100));
        foodLabel.setMinimumSize(new Dimension(380, 100));
        foodLabel.setMaximumSize(new Dimension(380, 100));

        mainPanel.add(tickIcon);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(heading);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(foodLabel);

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 0, 10)
        );

        buttonPanel.setBackground(brown);
        buttonPanel.setPreferredSize(new Dimension(450, 65));
        buttonPanel.setMinimumSize(new Dimension(450, 65));
        buttonPanel.setMaximumSize(new Dimension(450, 65));

        JButton continueButton = new JButton("CONTINUE ORDERING");

        continueButton.setFont(new Font("Arial", Font.BOLD, 14));
        continueButton.setBackground(orange);
        continueButton.setForeground(Color.WHITE);
        continueButton.setPreferredSize(new Dimension(230, 45));
        continueButton.setFocusPainted(false);
        continueButton.setBorderPainted(false);

        continueButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(continueButton);

        dialog.add(mainPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.pack();
        dialog.setSize(450, 370);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // SEARCH

    void searchMenu() {

        String searchText = searchField.getText().trim().toLowerCase();

        menuCards.removeAll();

        if (searchText.isEmpty()) {
            displayMenu(selectedCategory);
            return;
        }

        for (int i = 0; i < menu.length; i++) {
            for (int j = 0; j < menu[i].length; j++) {

                if (menu[i][j].toLowerCase().contains(searchText)) {
                    addFoodCard(menu[i][j], prices[i][j], i);
                }
            }
        }

        menuCards.revalidate();
        menuCards.repaint();
    }

    // ADD TO CART

    void addToCart(String foodName, int price) {

        for (CartItem item : cart) {

            if (item.name.equals(foodName)) {
                item.quantity++;
                return;
            }
        }

        cart.add(new CartItem(foodName, price, 1));
    }

    // CART COUNT

    int getCartCount() {

        int count = 0;

        for (CartItem item : cart) {
            count += item.quantity;
        }

        return count;
    }

    // SUBTOTAL

    int getSubtotal() {

        int subtotal = 0;

        for (CartItem item : cart) {
            subtotal += item.price * item.quantity;
        }

        return subtotal;
    }

    // UPDATE CART BUTTON

    void updateCartButton() {

        if (cartButton != null) {
            cartButton.setText(
                "🛒 VIEW CART  (" + getCartCount() + " ITEMS)"
            );
        }
    }

    // CART PAGE

    void showCartPage() {

        JPanel cartRoot = new JPanel(new BorderLayout());
        cartRoot.setBackground(cream);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(brown);
        header.setPreferredSize(new Dimension(1250, 75));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel title = new JLabel("Your BiteBliss Cart");
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setForeground(gold);

        JButton backButton = new JButton("BACK TO MENU");
        backButton.setBackground(orange);
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);

        backButton.addActionListener(e -> showMenuPage());

        header.add(title, BorderLayout.WEST);
        header.add(backButton, BorderLayout.EAST);

        cartRoot.add(header, BorderLayout.NORTH);

        JPanel cartPanel = new JPanel();
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));
        cartPanel.setBackground(cream);
        cartPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JScrollPane scrollPane = new JScrollPane(cartPanel);
        scrollPane.getViewport().setBackground(cream);

        cartRoot.add(scrollPane, BorderLayout.CENTER);

        if (cart.isEmpty()) {

            JLabel emptyLabel = new JLabel(
                "Your cart is empty. Add delicious food!",
                JLabel.CENTER
            );

            emptyLabel.setFont(new Font("Arial", Font.BOLD, 22));
            emptyLabel.setForeground(brown);

            cartPanel.add(emptyLabel);

        } else {

            for (CartItem item : new ArrayList<CartItem>(cart)) {

                JPanel itemPanel = new JPanel(
                    new FlowLayout(FlowLayout.LEFT, 15, 12)
                );

                itemPanel.setBackground(Color.WHITE);
                itemPanel.setMaximumSize(new Dimension(1150, 65));

                JLabel nameLabel = new JLabel(item.name);
                nameLabel.setPreferredSize(new Dimension(300, 30));
                nameLabel.setFont(new Font("Arial", Font.BOLD, 16));

                JLabel priceLabel = new JLabel("₹ " + item.price);
                priceLabel.setPreferredSize(new Dimension(100, 30));

                JButton minusButton = new JButton("-");
                JButton plusButton = new JButton("+");

                JLabel quantityLabel = new JLabel(
                    "Quantity: " + item.quantity
                );

                JButton removeButton = new JButton("REMOVE");
                removeButton.setBackground(orange);
                removeButton.setForeground(Color.WHITE);

                minusButton.addActionListener(e -> {

                    if (item.quantity > 1) {
                        item.quantity--;
                    } else {
                        cart.remove(item);
                    }

                    showCartPage();
                    updateCartButton();
                });

                plusButton.addActionListener(e -> {

                    item.quantity++;

                    showCartPage();
                    updateCartButton();
                });

                removeButton.addActionListener(e -> {

                    cart.remove(item);

                    showCartPage();
                    updateCartButton();
                });

                itemPanel.add(nameLabel);
                itemPanel.add(priceLabel);
                itemPanel.add(minusButton);
                itemPanel.add(quantityLabel);
                itemPanel.add(plusButton);
                itemPanel.add(removeButton);

                cartPanel.add(itemPanel);
                cartPanel.add(Box.createVerticalStrut(10));
            }
        }

        JPanel billPanel = new JPanel(new GridLayout(1, 4, 15, 5));
        billPanel.setBackground(brown);
        billPanel.setPreferredSize(new Dimension(1250, 75));
        billPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        int subtotal = getSubtotal();
        double gst = subtotal * 0.05;
        double total = subtotal + gst;

        JLabel subtotalLabel = new JLabel("Subtotal: ₹ " + subtotal);
        JLabel gstLabel = new JLabel(
            "GST (5%): ₹ " + String.format("%.2f", gst)
        );

        JLabel totalLabel = new JLabel(
            "Grand Total: ₹ " + String.format("%.2f", total)
        );

        subtotalLabel.setForeground(Color.WHITE);
        gstLabel.setForeground(Color.WHITE);
        totalLabel.setForeground(gold);

        subtotalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gstLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JButton billButton = new JButton("GENERATE BILL");
        billButton.setBackground(orange);
        billButton.setForeground(Color.WHITE);
        billButton.setFont(new Font("Arial", Font.BOLD, 15));
        billButton.setFocusPainted(false);

        billButton.addActionListener(e -> generateBill());

        billPanel.add(subtotalLabel);
        billPanel.add(gstLabel);
        billPanel.add(totalLabel);
        billPanel.add(billButton);

        cartRoot.add(billPanel, BorderLayout.SOUTH);

        setContentPane(cartRoot);

        revalidate();
        repaint();
    }

    // GENERATE BILL

    void generateBill() {

        if (cart.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Your cart is empty!",
                "BiteBliss",
                JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        showBillPage();
    }

    // BILL PAGE

    void showBillPage() {

        JPanel billRoot = new JPanel(new BorderLayout());
        billRoot.setBackground(cream);

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(brown);
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel logo = new JLabel("BITEBLISS");
        logo.setFont(new Font("Serif", Font.BOLD, 32));
        logo.setForeground(gold);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel restaurantText = new JLabel("RESTAURANT ORDER BILL");
        restaurantText.setFont(new Font("Arial", Font.BOLD, 18));
        restaurantText.setForeground(Color.WHITE);
        restaurantText.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel tagline = new JLabel("A world of flavours, served with love");
        tagline.setFont(new Font("Serif", Font.ITALIC, 15));
        tagline.setForeground(lightOrange);
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(logo);
        header.add(Box.createVerticalStrut(8));
        header.add(restaurantText);
        header.add(Box.createVerticalStrut(5));
        header.add(tagline);

        billRoot.add(header, BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(cream);
        content.setBorder(BorderFactory.createEmptyBorder(25, 35, 20, 35));

        JPanel billInfo = new JPanel(new GridLayout(2, 1));
        billInfo.setBackground(cream);

        JLabel billNumber = new JLabel(
            "Bill No: BB-" + System.currentTimeMillis() % 100000
        );

        billNumber.setFont(new Font("Arial", Font.BOLD, 15));
        billNumber.setForeground(brown);

        JLabel dateLabel = new JLabel(
            "Date: " + new SimpleDateFormat("dd-MM-yyyy  hh:mm a").format(new Date())
        );

        dateLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        dateLabel.setForeground(brown);

        billInfo.add(billNumber);
        billInfo.add(dateLabel);

        content.add(billInfo, BorderLayout.NORTH);

        String[] columnNames = {
            "Food Item", "Quantity", "Price (₹)", "Amount (₹)"
        };

        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (CartItem item : cart) {

            model.addRow(new Object[] {
                item.name,
                item.quantity,
                item.price,
                item.price * item.quantity
            });
        }

        JTable table = new JTable(model);

        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(orange);
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(lightOrange);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createLineBorder(lightOrange));

        JPanel tableHolder = new JPanel(new BorderLayout());
        tableHolder.setBackground(cream);
        tableHolder.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        tableHolder.add(tableScroll, BorderLayout.CENTER);

        content.add(tableHolder, BorderLayout.CENTER);

        JPanel totalsPanel = new JPanel();
        totalsPanel.setLayout(new BoxLayout(totalsPanel, BoxLayout.Y_AXIS));
        totalsPanel.setBackground(cream);

        int subtotal = getSubtotal();
        double gst = subtotal * 0.05;
        double total = subtotal + gst;

        JLabel subtotalLabel = new JLabel("Subtotal: ₹ " + subtotal);
        JLabel gstLabel = new JLabel("GST (5%): ₹ " + String.format("%.2f", gst));
        JLabel totalLabel = new JLabel(
            "GRAND TOTAL: ₹ " + String.format("%.2f", total)
        );

        subtotalLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gstLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        totalLabel.setFont(new Font("Arial", Font.BOLD, 23));
        totalLabel.setForeground(orange);

        subtotalLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        gstLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        totalLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        totalsPanel.add(subtotalLabel);
        totalsPanel.add(Box.createVerticalStrut(8));
        totalsPanel.add(gstLabel);
        totalsPanel.add(Box.createVerticalStrut(12));
        totalsPanel.add(totalLabel);

        content.add(totalsPanel, BorderLayout.SOUTH);

        billRoot.add(content, BorderLayout.CENTER);

        // THANK YOU FOOTER

        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new BoxLayout(footerPanel, BoxLayout.Y_AXIS));
        footerPanel.setBackground(brown);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel thankYou = new JLabel("Thank you for choosing BiteBliss!");
        thankYou.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 21));
        thankYou.setForeground(gold);
        thankYou.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel niceMeal = new JLabel(
            "Have a nice meal and a wonderful day!"
        );

        niceMeal.setFont(new Font("Serif", Font.ITALIC, 17));
        niceMeal.setForeground(Color.WHITE);
        niceMeal.setAlignmentX(Component.CENTER_ALIGNMENT);

        footerPanel.add(thankYou);
        footerPanel.add(Box.createVerticalStrut(7));
        footerPanel.add(niceMeal);

        // BILL BUTTONS

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(brown);

        JButton backToCart = new JButton("BACK TO CART");
        backToCart.setBackground(lightOrange);
        backToCart.setForeground(brown);
        backToCart.setFocusPainted(false);

        JButton printButton = new JButton("PRINT BILL");
        printButton.setBackground(orange);
        printButton.setForeground(Color.WHITE);
        printButton.setFocusPainted(false);

        JButton menuButton = new JButton("BACK TO MENU");
        menuButton.setBackground(lightOrange);
        menuButton.setForeground(brown);
        menuButton.setFocusPainted(false);

        backToCart.addActionListener(e -> showCartPage());

        printButton.addActionListener(e -> {

            try {

                boolean printed = table.print(
                    JTable.PrintMode.FIT_WIDTH,
                    new java.text.MessageFormat("BiteBliss Restaurant Bill"),
                    new java.text.MessageFormat("Thank you for choosing BiteBliss!")
                );

                if (printed) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Bill sent to printer successfully!"
                    );
                }

            } catch (PrinterException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Unable to print the bill."
                );
            }
        });

        menuButton.addActionListener(e -> showMenuPage());

        buttonPanel.add(backToCart);
        buttonPanel.add(printButton);
        buttonPanel.add(menuButton);

        footerPanel.add(buttonPanel);

        billRoot.add(footerPanel, BorderLayout.SOUTH);

        setContentPane(billRoot);

        revalidate();
        repaint();
    }

    // CART ITEM CLASS

    class CartItem {

        String name;
        int price;
        int quantity;

        CartItem(String name, int price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new RestaurantOrderingSystem();
        });
    }
}

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.io.ByteArrayOutputStream;

public class ArtGalleryGUI extends JFrame {
    // GUI Components
    private JTextField visitorIdField, fullNameField, contactNoField, artworkNameField, ticketCostField, artworkPriceField;
    private JComboBox<String> ticketTypeCombo;
    private JRadioButton maleRadio, femaleRadio, othersRadio;
    private JComboBox<String> dayCombo, monthCombo, yearCombo;
    private JTextArea cancellationReasonArea, outputArea;
    private ArrayList<ArtGalleryVisitor> visitors = new ArrayList<>();

    public ArtGalleryGUI() {
        setTitle("Art Gallery Visitor Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        initializeComponents();
        setupLayout();
        addEventListeners();
        updateTicketCost();
        
        setVisible(true);
    }

    private void initializeComponents() {
        // Text Fields
        visitorIdField = new JTextField(15);
        fullNameField = new JTextField(15);
        contactNoField = new JTextField(15);
        artworkNameField = new JTextField(15);
        artworkPriceField = new JTextField(15);
        ticketCostField = new JTextField(15);
        ticketCostField.setEditable(false);

        // Combo Boxes
        ticketTypeCombo = new JComboBox<>(new String[]{"Standard", "Elite"});
        
        // Date Combo Boxes
        dayCombo = new JComboBox<>();
        for (int i = 1; i <= 31; i++) {
            dayCombo.addItem(String.format("%02d", i));
        }
        
        monthCombo = new JComboBox<>();
        for (int i = 1; i <= 12; i++) {
            monthCombo.addItem(String.format("%02d", i));
        }
        
        yearCombo = new JComboBox<>();
        for (int i = 2025; i >= 2015; i--) {
            yearCombo.addItem(Integer.toString(i));
        }

        // Radio Buttons for Gender
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        othersRadio = new JRadioButton("Others");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(othersRadio);

        // Text Areas
        cancellationReasonArea = new JTextArea(3, 15);
        outputArea = new JTextArea(20, 40);
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createTitledBorder("Output"));
    }

    private void setupLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        add(mainPanel);

        // Title
        JLabel titleLabel = new JLabel("Art Gallery Visitor Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Center Panel with Input Fields
        JPanel centerPanel = new JPanel(new GridBagLayout());
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Left Column Labels and Fields
        int row = 0;
        
        // Visitor ID
        gbc.gridx = 0; gbc.gridy = row;
        centerPanel.add(new JLabel("Visitor ID:"), gbc);
        gbc.gridx = 1;
        centerPanel.add(visitorIdField, gbc);
        
        // Full Name
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        centerPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        centerPanel.add(fullNameField, gbc);
        
        // Contact Number
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        centerPanel.add(new JLabel("Contact Number:"), gbc);
        gbc.gridx = 1;
        centerPanel.add(contactNoField, gbc);
        
        // Gender
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        centerPanel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 1;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        genderPanel.add(othersRadio);
        centerPanel.add(genderPanel, gbc);
        
        // Registration Date
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        centerPanel.add(new JLabel("Registration Date:"), gbc);
        gbc.gridx = 1;
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        datePanel.add(dayCombo);
        datePanel.add(new JLabel("/"));
        datePanel.add(monthCombo);
        datePanel.add(new JLabel("/"));
        datePanel.add(yearCombo);
        centerPanel.add(datePanel, gbc);

        // Right Column Labels and Fields
        row = 0;
        
        // Ticket Type
        gbc.gridx = 2; gbc.gridy = row;
        centerPanel.add(new JLabel("Ticket Type:"), gbc);
        gbc.gridx = 3;
        centerPanel.add(ticketTypeCombo, gbc);
        
        // Ticket Price
        row++;
        gbc.gridx = 2; gbc.gridy = row;
        centerPanel.add(new JLabel("Ticket Price:"), gbc);
        gbc.gridx = 3;
        centerPanel.add(ticketCostField, gbc);
        
        // Artwork Name
        row++;
        gbc.gridx = 2; gbc.gridy = row;
        centerPanel.add(new JLabel("Artwork Name:"), gbc);
        gbc.gridx = 3;
        centerPanel.add(artworkNameField, gbc);
        
        // Artwork Price
        row++;
        gbc.gridx = 2; gbc.gridy = row;
        centerPanel.add(new JLabel("Artwork Price:"), gbc);
        gbc.gridx = 3;
        centerPanel.add(artworkPriceField, gbc);
        
        // Cancellation Reason
        row++;
        gbc.gridx = 2; gbc.gridy = row;
        centerPanel.add(new JLabel("Cancellation Reason:"), gbc);
        gbc.gridx = 3;
        centerPanel.add(new JScrollPane(cancellationReasonArea), gbc);

        // Buttons Panel
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        gbc.gridwidth = 4;
        gbc.fill = GridBagConstraints.BOTH;
        
        JPanel buttonPanel = new JPanel(new GridLayout(5, 3, 10, 10));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Actions"));
        
        // Create all required buttons
        JButton addVisitorBtn = new JButton("Add Visitor");
        JButton logVisitBtn = new JButton("Log Visit");
        JButton buyProductBtn = new JButton("Buy Product");
        JButton assignAdvisorBtn = new JButton("Assign Personal Art Advisor");
        JButton checkUpgradeBtn = new JButton("Check Upgrade");
        JButton calculateDiscountBtn = new JButton("Calculate Discount");
        JButton calculateRewardBtn = new JButton("Calculate Reward Points");
        JButton cancelProductBtn = new JButton("Cancel Product");
        JButton generateBillBtn = new JButton("Generate Bill");
        JButton displayVisitorBtn = new JButton("Display Visitor Details");
        JButton clearFieldsBtn = new JButton("Clear Fields");
        JButton saveToFileBtn = new JButton("Save to File");
        JButton readFromFileBtn = new JButton("Read from File");

        // Add buttons to panel
        buttonPanel.add(addVisitorBtn);
        buttonPanel.add(logVisitBtn);
        buttonPanel.add(buyProductBtn);
        buttonPanel.add(assignAdvisorBtn);
        buttonPanel.add(checkUpgradeBtn);
        buttonPanel.add(calculateDiscountBtn);
        buttonPanel.add(calculateRewardBtn);
        buttonPanel.add(cancelProductBtn);
        buttonPanel.add(generateBillBtn);
        buttonPanel.add(displayVisitorBtn);
        buttonPanel.add(clearFieldsBtn);
        buttonPanel.add(saveToFileBtn);
        buttonPanel.add(readFromFileBtn);

        centerPanel.add(buttonPanel, gbc);

        // Output Panel
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        outputPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        outputPanel.setPreferredSize(new Dimension(500, 400));
        mainPanel.add(outputPanel, BorderLayout.EAST);
    }

    private void addEventListeners() {
        // Ticket type change listener
        ticketTypeCombo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateTicketCost();
            }
        });

        // Button listeners (implementation continues in next methods)
        addButtonListeners();
    }

    private void addButtonListeners() {
        // Add Visitor
        ((JButton) findButtonByText("Add Visitor")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addVisitor();
            }
        });

        // Log Visit
        ((JButton) findButtonByText("Log Visit")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logVisit();
            }
        });

        // Buy Product
        ((JButton) findButtonByText("Buy Product")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buyProduct();
            }
        });

        // Assign Personal Art Advisor
        ((JButton) findButtonByText("Assign Personal Art Advisor")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                assignPersonalArtAdvisor();
            }
        });

        // Check Upgrade
        ((JButton) findButtonByText("Check Upgrade")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkDiscountUpgrade();
            }
        });

        // Calculate Discount
        ((JButton) findButtonByText("Calculate Discount")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateDiscount();
            }
        });

        // Calculate Reward Points
        ((JButton) findButtonByText("Calculate Reward Points")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateRewardPoints();
            }
        });

        // Cancel Product
        ((JButton) findButtonByText("Cancel Product")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cancelProduct();
            }
        });

        // Generate Bill
        ((JButton) findButtonByText("Generate Bill")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generateBill();
            }
        });

        // Display Visitor Details
        ((JButton) findButtonByText("Display Visitor Details")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayVisitorDetails();
            }
        });

        // Clear Fields
        ((JButton) findButtonByText("Clear Fields")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        // Save to File
        ((JButton) findButtonByText("Save to File")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveToFile();
            }
        });

        // Read from File
        ((JButton) findButtonByText("Read from File")).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                readFromFile();
            }
        });
    }

    // Helper method to find button by text
    private JButton findButtonByText(String text) {
        return findButtonInContainer(this, text);
    }

    private JButton findButtonInContainer(java.awt.Container container, String text) {
        for (java.awt.Component component : container.getComponents()) {
            if (component instanceof JButton && ((JButton) component).getText().equals(text)) {
                return (JButton) component;
            } else if (component instanceof java.awt.Container) {
                JButton found = findButtonInContainer((java.awt.Container) component, text);
                if (found != null) return found;
            }
        }
        return null;
    }

    private void updateTicketCost() {
        String selectedType = (String) ticketTypeCombo.getSelectedItem();
        if ("Standard".equals(selectedType)) {
            ticketCostField.setText("1000");
        } else if ("Elite".equals(selectedType)) {
            ticketCostField.setText("2000");
        }
    }

    // Implementation of all button action methods
    private void addVisitor() {
        try {
            // Validate inputs
            if (visitorIdField.getText().trim().isEmpty()) {
                showMessage("Error: Visitor ID is required!", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int visitorId = Integer.parseInt(visitorIdField.getText().trim());
            
            // Check for duplicate ID
            for (ArtGalleryVisitor visitor : visitors) {
                if (visitor.getVisitorId() == visitorId) {
                    showMessage("Error: Visitor ID already exists!", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            String fullName = fullNameField.getText().trim();
            if (fullName.isEmpty()) {
                showMessage("Error: Full name is required!", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String gender = "";
            if (maleRadio.isSelected()) gender = "Male";
            else if (femaleRadio.isSelected()) gender = "Female";
            else if (othersRadio.isSelected()) gender = "Others";
            else {
                showMessage("Error: Please select gender!", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String contactNumber = contactNoField.getText().trim();
            if (contactNumber.isEmpty()) {
                showMessage("Error: Contact number is required!", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String registrationDate = dayCombo.getSelectedItem() + "/" + 
                                    monthCombo.getSelectedItem() + "/" + 
                                    yearCombo.getSelectedItem();

            String ticketType = (String) ticketTypeCombo.getSelectedItem();
            double ticketCost = Double.parseDouble(ticketCostField.getText());

            ArtGalleryVisitor visitor;
            if ("Standard".equals(ticketType)) {
                visitor = new StandardVisitor(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
            } else {
                visitor = new EliteVisitor(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
            }

            visitors.add(visitor);
            outputArea.setText("Visitor added successfully!\nVisitor ID: " + visitorId + "\nName: " + fullName + "\nType: " + ticketType);
            showMessage("Visitor added successfully!", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            showMessage("Error: Please enter valid numbers!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            showMessage("Error adding visitor: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void logVisit() {
        ArtGalleryVisitor visitor = findVisitorById();
        if (visitor != null) {
            visitor.logVisit();
            outputArea.setText("Visit logged for Visitor ID: " + visitor.getVisitorId() + 
                             "\nVisitor Name: " + visitor.getFullName() + 
                             "\nTotal Visits: " + visitor.getVisitCount());
            showMessage("Visit logged successfully!", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void buyProduct() {
        ArtGalleryVisitor visitor = findVisitorById();
        if (visitor != null) {
            try {
                String artworkName = artworkNameField.getText().trim();
                if (artworkName.isEmpty()) {
                    showMessage("Error: Please enter artwork name!", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (artworkPriceField.getText().trim().isEmpty()) {
                    showMessage("Error: Please enter artwork price!", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double artworkPrice = Double.parseDouble(artworkPriceField.getText().trim());
                String result = visitor.buyProduct(artworkName, artworkPrice);
                outputArea.setText(result);
                showMessage(result, JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException ex) {
                showMessage("Error: Please enter valid artwork price!", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void assignPersonalArtAdvisor() {
        ArtGalleryVisitor visitor = findVisitorById();
        if (visitor != null) {
            if (visitor instanceof EliteVisitor) {
                EliteVisitor eliteVisitor = (EliteVisitor) visitor;
                boolean result = eliteVisitor.assignPersonalArtAdvisor();
                String message = result ? 
                    "Personal Art Advisor assigned successfully!" : 
                    "Not eligible for Personal Art Advisor. Need more than 5000 reward points.";
                outputArea.setText(message + "\nCurrent Reward Points: " + visitor.getRewardPoints());
                showMessage(message, JOptionPane.INFORMATION_MESSAGE);
            } else {
                showMessage("Error: This service is only available for Elite Visitors!", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void checkDiscountUpgrade() {
        ArtGalleryVisitor visitor = findVisitorById();
        if (visitor != null) {
            if (visitor instanceof StandardVisitor) {
                StandardVisitor standardVisitor = (StandardVisitor) visitor;
                boolean result = standardVisitor.checkDiscountUpgrade();
                String message = result ? 
                    "Discount upgrade available! New discount: 15%" : 
                    "Discount upgrade not available. Need " + standardVisitor.getVisitLimit() + " or more visits.";
                outputArea.setText(message + "\nCurrent Visits: " + visitor.getVisitCount());
                showMessage(message, JOptionPane.INFORMATION_MESSAGE);
            } else {
                showMessage("Error: This service is only available for Standard Visitors!", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void calculateDiscount() {
        ArtGalleryVisitor visitor = findVisitorById();
        if (visitor != null) {
            double discount = visitor.calculateDiscount();
            outputArea.setText("Discount calculated for " + visitor.getFullName() + 
                             "\nDiscount Amount: " + discount);
            showMessage("Discount calculated: " + discount, JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void calculateRewardPoints() {
        ArtGalleryVisitor visitor = findVisitorById();
        if (visitor != null) {
            double points = visitor.calculateRewardPoint();
            outputArea.setText("Reward points calculated for " + visitor.getFullName() + 
                             "\nTotal Reward Points: " + visitor.getRewardPoints());
            showMessage("Current reward points: " + visitor.getRewardPoints(), JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void cancelProduct() {
        ArtGalleryVisitor visitor = findVisitorById();
        if (visitor != null) {
            String artworkName = artworkNameField.getText().trim();
            String cancellationReason = cancellationReasonArea.getText().trim();
            
            if (artworkName.isEmpty()) {
                showMessage("Error: Please enter artwork name to cancel!", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (cancellationReason.isEmpty()) {
                showMessage("Error: Please provide cancellation reason!", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String result = visitor.cancelProduct(artworkName, cancellationReason);
            outputArea.setText(result);
            showMessage(result, JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void generateBill() {
        ArtGalleryVisitor visitor = findVisitorById();
        if (visitor != null) {
            // Capture output from generateBill method
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream ps = new PrintStream(baos);
            PrintStream old = System.out;
            System.setOut(ps);
            
            visitor.generateBill();
            
            System.out.flush();
            System.setOut(old);
            
            String billOutput = baos.toString();
            outputArea.setText(billOutput);
            
            // Save bill to file
            try {
                PrintWriter writer = new PrintWriter(new FileWriter("Bill_" + visitor.getVisitorId() + ".txt"));
                writer.println(billOutput);
                writer.close();
                showMessage("Bill generated and saved to file!", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                showMessage("Bill generated but error saving to file: " + ex.getMessage(), JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void displayVisitorDetails() {
        ArtGalleryVisitor visitor = findVisitorById();
        if (visitor != null) {
            // Capture output from display method
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream ps = new PrintStream(baos);
            PrintStream old = System.out;
            System.setOut(ps);
            
            visitor.display();
            
            System.out.flush();
            System.setOut(old);
            
            outputArea.setText(baos.toString());
            showMessage("Visitor details displayed!", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void clearFields() {
        visitorIdField.setText("");
        fullNameField.setText("");
        contactNoField.setText("");
        maleRadio.setSelected(false);
        femaleRadio.setSelected(false);
        othersRadio.setSelected(false);
        dayCombo.setSelectedIndex(0);
        monthCombo.setSelectedIndex(0);
        yearCombo.setSelectedIndex(0);
        ticketTypeCombo.setSelectedIndex(0);
        artworkNameField.setText("");
        artworkPriceField.setText("");
        cancellationReasonArea.setText("");
        outputArea.setText("");
        updateTicketCost();
        showMessage("All fields cleared!", JOptionPane.INFORMATION_MESSAGE);
    }

    private void saveToFile() {
        if (visitors.isEmpty()) {
            showMessage("No visitors to save!", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            PrintWriter writer = new PrintWriter(new FileWriter("VisitorDetails.txt"));
            
            // Header
            String header = String.format("%-5s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s\n",
                    "ID", "Name", "Gender", "Phone", "Registration Date", "Ticket Type", "Price", "Visits", 
                    "Buys", "Reward Points", "Active", "Bought", "Discount", "Final Price");
            writer.write(header);
            
            // Data
            for (ArtGalleryVisitor visitor : visitors) {
                String line = String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-10.2f %-10d %-10d %-15.2f %-10s %-15s %-15.2f %-15.2f\n",
                        visitor.getVisitorId(),
                        visitor.getFullName(),
                        visitor.getGender(),
                        visitor.getContactNumber(),
                        visitor.getRegistrationDate(),
                        visitor.getTicketType(),
                        visitor.getTicketCost(),
                        visitor.getVisitCount(),
                        visitor.getBuyCount(),
                        visitor.getRewardPoints(),
                        visitor.getIsActive(),
                        visitor.getIsBought(),
                        visitor.getDiscountAmount(),
                        visitor.getFinalPrice());
                writer.write(line);
            }
            
            writer.close();
            outputArea.setText("Visitor details saved to VisitorDetails.txt\nTotal visitors saved: " + visitors.size());
            showMessage("Data saved to file successfully!", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IOException ex) {
            showMessage("Error saving to file: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void readFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("VisitorDetails.txt"));
            StringBuilder content = new StringBuilder();
            String line;
            
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            
            reader.close();
            
            // Display in a new window
            JFrame fileDisplayFrame = new JFrame("File Contents");
            JTextArea fileContent = new JTextArea(content.toString());
            fileContent.setEditable(false);
            fileContent.setFont(new Font("Monospaced", Font.PLAIN, 12));
            
            JScrollPane scrollPane = new JScrollPane(fileContent);
            fileDisplayFrame.add(scrollPane);
            fileDisplayFrame.setSize(1000, 600);
            fileDisplayFrame.setLocationRelativeTo(this);
            fileDisplayFrame.setVisible(true);
            
            outputArea.setText("File contents displayed in new window!");
            showMessage("File read successfully!", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IOException ex) {
            showMessage("Error reading file: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    // Helper methods
    private ArtGalleryVisitor findVisitorById() {
        try {
            if (visitorIdField.getText().trim().isEmpty()) {
                showMessage("Error: Please enter Visitor ID!", JOptionPane.ERROR_MESSAGE);
                return null;
            }

            int visitorId = Integer.parseInt(visitorIdField.getText().trim());
            
            for (ArtGalleryVisitor visitor : visitors) {
                if (visitor.getVisitorId() == visitorId) {
                    return visitor;
                }
            }
            
            showMessage("Error: Visitor ID not found!", JOptionPane.ERROR_MESSAGE);
            return null;
            
        } catch (NumberFormatException ex) {
            showMessage("Error: Please enter valid Visitor ID!", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void showMessage(String message, int messageType) {
        JOptionPane.showMessageDialog(this, message, "Art Gallery System", messageType);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new ArtGalleryGUI();
            }
        });
    }
}
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().createAndShow());
    }

    void createAndShow() {
        JFrame frame = new JFrame("BudgetQuest");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1150, 720);
        frame.setLocationRelativeTo(null);

        // --- Sidebar ---
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(110, 68, 255));
        sidebar.setPreferredSize(new Dimension(180, 700));

        JLabel logo = new JLabel("  BudgetQuest");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setForeground(Color.WHITE);
        sidebar.add(Box.createVerticalStrut(25));
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(40));

        String[] nav = {"Dashboard", "Expenses", "Calendar", "Goals", "Profile"};
        CardLayout contentLayout = new CardLayout();
        JPanel contentPanel = new JPanel(contentLayout);

        JPanel dashboard = makeDashboard();
        JPanel expenses = makeExpensesPanel();
        JPanel calendar = makeCalendarPanel();
        JPanel goals = makeGoalsPanel();
        JPanel profile = makeProfilePanel();

        contentPanel.add(dashboard, "Dashboard");
        contentPanel.add(expenses, "Expenses");
        contentPanel.add(calendar, "Calendar");
        contentPanel.add(goals, "Goals");
        contentPanel.add(profile, "Profile");

        for (String name : nav) {
            JButton btn = new JButton(name);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            btn.setBackground(new Color(110, 68, 255));
            btn.setForeground(Color.WHITE);
            btn.setOpaque(true);
            btn.setBorder(BorderFactory.createEmptyBorder(12, 28, 12, 5));
            btn.addActionListener(e -> contentLayout.show(contentPanel, name));
            btn.setAlignmentX(Component.LEFT_ALIGNMENT);
            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(10));
        }

        frame.setLayout(new BorderLayout());
        frame.add(sidebar, BorderLayout.WEST);
        frame.add(contentPanel, BorderLayout.CENTER);

        frame.setVisible(true);
        contentLayout.show(contentPanel, "Dashboard");
    }

    // --- Dashboard Panel ---
    JPanel makeDashboard() {
        JPanel dashboard = new JPanel();
        dashboard.setBackground(new Color(247,245,255));
        dashboard.setLayout(null);

        JLabel header = new JLabel("Welcome Back!");
        header.setFont(new Font("Segoe UI", Font.BOLD, 38));
        header.setBounds(40, 20, 500, 50);
        header.setForeground(new Color(110, 68, 255));
        dashboard.add(header);

        dashboard.add(makeCard("Total Income", "\u20B95,240", "+12.5%", 40, 110, new Color(247,247,255)));
        dashboard.add(makeCard("Total Expenses", "\u20B93,120", "-8.2%", 300, 110, new Color(247,247,255)));
        dashboard.add(makeCard("Savings", "\u20B92,120", "+15.3%", 560, 110, new Color(247,247,255)));
        dashboard.add(makeCard("Bills Due", "3", "Next 7 days", 820, 110, new Color(247,247,255)));
        dashboard.add(makeProgressBox("Savings Goal Progress", 2120, 5000, 40, 210));
        dashboard.add(makeBadgeBox(700, 210));

        return dashboard;
    }

    // --- Expenses Panel ---
    JPanel makeExpensesPanel() {
        JPanel expensePanel = new JPanel(null);
        expensePanel.setBackground(new Color(250, 250, 255));

        // Form card
        JPanel formCard = new JPanel();
        formCard.setLayout(null);
        formCard.setBackground(new Color(240, 235, 252));
        formCard.setBounds(40, 40, 440, 240);
        formCard.setBorder(new RoundedBorder(18, new Color(180,150,255)));

        JLabel formTitle = new JLabel("Add New Expense");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        formTitle.setForeground(new Color(110,68,255));
        formTitle.setBounds(22,12,310,40);

        JLabel dateLbl = new JLabel("Date:");
        dateLbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        dateLbl.setBounds(24,60, 60, 30);
        JTextField dateField = new JTextField();
        dateField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        dateField.setBounds(85,60,130,30);

        JLabel amtLbl = new JLabel("Amount:");
        amtLbl.setBounds(232,60, 65, 30);
        JTextField amtField = new JTextField();
        amtField.setBounds(300,60,100,30);

        JLabel catLbl = new JLabel("Category:");
        catLbl.setBounds(24,105, 75, 30);
        JComboBox<String> catCombo = new JComboBox<>(new String[]{"Food", "Bills", "Travel", "Shopping", "Other"});
        catCombo.setBounds(106,105, 110, 30);

        JLabel notesLbl = new JLabel("Notes:");
        notesLbl.setBounds(232,105, 60, 30);
        JTextField notesField = new JTextField();
        notesField.setBounds(300,105,100,30);

        JButton addBtn = new JButton("Add Expense");
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        addBtn.setBackground(new Color(110,68,255));
        addBtn.setForeground(Color.WHITE);
        addBtn.setBounds(160,170,130,35);

        formCard.add(formTitle); formCard.add(dateLbl); formCard.add(dateField);
        formCard.add(amtLbl); formCard.add(amtField);
        formCard.add(catLbl); formCard.add(catCombo);
        formCard.add(notesLbl); formCard.add(notesField);
        formCard.add(addBtn);

        // Table card/history
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(new Color(240, 255, 251));
        tableCard.setBounds(520,40,520,350);
        tableCard.setBorder(new RoundedBorder(18, new Color(180,255,220)));

        JLabel histTitle = new JLabel("Expense History");
        histTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        histTitle.setForeground(new Color(44, 172,110));
        histTitle.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 8));
        tableCard.add(histTitle, BorderLayout.NORTH);

        String[] cols = {"Date", "Amount", "Category", "Notes"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.setRowHeight(26);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));

        tableCard.add(new JScrollPane(table), BorderLayout.CENTER);

        // Add expense handler
        addBtn.addActionListener(e -> {
            String date = dateField.getText();
            String amt = amtField.getText();
            String cat = (String)catCombo.getSelectedItem();
            String notes = notesField.getText();
            if (!date.isEmpty() && !amt.isEmpty() && cat != null) {
                model.addRow(new Object[]{date, "\u20B9"+amt, cat, notes});
                dateField.setText(""); amtField.setText(""); notesField.setText(""); catCombo.setSelectedIndex(0);
            }
        });

        expensePanel.add(formCard);
        expensePanel.add(tableCard);

        return expensePanel;
    }

    // --- Calendar Panel ---
    JPanel makeCalendarPanel() {
        JPanel calPanel = new JPanel(null);
        calPanel.setBackground(new Color(243, 230, 255));

        JLabel header = new JLabel("Bills Calendar");
        header.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header.setForeground(new Color(110,68,255));
        header.setBounds(40, 25, 400, 50);
        calPanel.add(header);

        // Next Bill Due card
        JPanel nextBillCard = new JPanel(null);
        nextBillCard.setBackground(new Color(130,85,255));
        nextBillCard.setBounds(40, 90, 500, 120);
        nextBillCard.setBorder(new RoundedBorder(18, new Color(110,68,255)));

        JLabel nextBillLbl = new JLabel("Next Bill Due");
        nextBillLbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        nextBillLbl.setForeground(Color.WHITE);
        nextBillLbl.setBounds(25, 15, 250, 28);

        JLabel billName = new JLabel("Rent");
        billName.setFont(new Font("Segoe UI", Font.BOLD, 28));
        billName.setForeground(Color.WHITE);
        billName.setBounds(25, 48, 300, 35);

        JLabel billAmt = new JLabel("\u20B91200.00");
        billAmt.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        billAmt.setForeground(Color.WHITE);
        billAmt.setBounds(25, 85, 200, 28);

        JLabel dueIn = new JLabel("Due in 2 days");
        dueIn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        dueIn.setForeground(new Color(240,240,250));
        dueIn.setBounds(380, 85, 120, 28);

        nextBillCard.add(nextBillLbl); nextBillCard.add(billName); nextBillCard.add(billAmt); nextBillCard.add(dueIn);
        calPanel.add(nextBillCard);

        // Upcoming Bills List
        JPanel upcomingCard = new JPanel(new BorderLayout());
        upcomingCard.setBackground(Color.WHITE);
        upcomingCard.setBounds(570, 90, 450, 400);
        upcomingCard.setBorder(new RoundedBorder(18, new Color(200,200,230)));

        JLabel upcomingTitle = new JLabel("Upcoming Bills");
        upcomingTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        upcomingTitle.setForeground(new Color(110,68,255));
        upcomingTitle.setBorder(BorderFactory.createEmptyBorder(12, 18, 10, 10));
        upcomingCard.add(upcomingTitle, BorderLayout.NORTH);

        String[] billCols = {"Bill Name", "Amount", "Due Date"};
        DefaultTableModel billModel = new DefaultTableModel(billCols, 0);
        billModel.addRow(new Object[]{"Rent", "\u20B91200", "Oct 25, 2025"});
        billModel.addRow(new Object[]{"Internet", "\u20B960", "Oct 28, 2025"});
        billModel.addRow(new Object[]{"Phone Bill", "\u20B945", "Oct 30, 2025"});

        JTable billTable = new JTable(billModel);
        billTable.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        billTable.setRowHeight(32);
        billTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 17));

        upcomingCard.add(new JScrollPane(billTable), BorderLayout.CENTER);
        calPanel.add(upcomingCard);

        return calPanel;
    }

    // --- Goals Panel ---
    JPanel makeGoalsPanel() {
        JPanel goalsPanel = new JPanel(null);
        goalsPanel.setBackground(new Color(235,255,245));

        JLabel header = new JLabel("Savings Goals");
        header.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header.setForeground(new Color(34,147,98));
        header.setBounds(40, 25, 400, 50);
        goalsPanel.add(header);

        // Goal 1: Emergency Fund
        JPanel goal1 = new JPanel(null);
        goal1.setBackground(new Color(52,211,153));
        goal1.setBounds(40, 100, 450, 140);
        goal1.setBorder(new RoundedBorder(20, new Color(34,197,94)));

        JLabel g1Name = new JLabel("Emergency Fund");
        g1Name.setFont(new Font("Segoe UI", Font.BOLD, 26));
        g1Name.setForeground(Color.WHITE);
        g1Name.setBounds(22, 15, 300, 35);

        JLabel g1Progress = new JLabel("Progress: 35.0%");
        g1Progress.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        g1Progress.setForeground(Color.WHITE);
        g1Progress.setBounds(22, 55, 200, 25);

        JLabel g1Current = new JLabel("Current: \u20B93,500");
        g1Current.setFont(new Font("Segoe UI", Font.BOLD, 20));
        g1Current.setForeground(Color.WHITE);
        g1Current.setBounds(22, 85, 180, 28);

        JLabel g1Target = new JLabel("Target: \u20B910,000");
        g1Target.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        g1Target.setForeground(new Color(240,255,250));
        g1Target.setBounds(280, 85, 160, 28);

        goal1.add(g1Name); goal1.add(g1Progress); goal1.add(g1Current); goal1.add(g1Target);
        goalsPanel.add(goal1);

        // Goal 2: Vacation
        JPanel goal2 = new JPanel(null);
        goal2.setBackground(new Color(34,197,94));
        goal2.setBounds(530, 100, 450, 140);
        goal2.setBorder(new RoundedBorder(20, new Color(22,163,74)));

        JLabel g2Name = new JLabel("Vacation");
        g2Name.setFont(new Font("Segoe UI", Font.BOLD, 26));
        g2Name.setForeground(Color.WHITE);
        g2Name.setBounds(22, 15, 300, 35);

        JLabel g2Progress = new JLabel("Progress: 40.0%");
        g2Progress.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        g2Progress.setForeground(Color.WHITE);
        g2Progress.setBounds(22, 55, 200, 25);

        JLabel g2Current = new JLabel("Current: \u20B91,200");
        g2Current.setFont(new Font("Segoe UI", Font.BOLD, 20));
        g2Current.setForeground(Color.WHITE);
        g2Current.setBounds(22, 85, 180, 28);

        JLabel g2Target = new JLabel("Target: \u20B93,000");
        g2Target.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        g2Target.setForeground(new Color(240,255,250));
        g2Target.setBounds(280, 85, 160, 28);

        goal2.add(g2Name); goal2.add(g2Progress); goal2.add(g2Current); goal2.add(g2Target);
        goalsPanel.add(goal2);

        // Create New Goal Form
        JPanel newGoalCard = new JPanel(null);
        newGoalCard.setBackground(new Color(220,252,231));
        newGoalCard.setBounds(40, 270, 940, 120);
        newGoalCard.setBorder(new RoundedBorder(18, new Color(134,239,172)));

        JLabel newGoalTitle = new JLabel("Create New Goal");
        newGoalTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        newGoalTitle.setForeground(new Color(22,101,52));
        newGoalTitle.setBounds(22, 12, 250, 30);

        JLabel goalNameLbl = new JLabel("Goal Name:");
        goalNameLbl.setBounds(22, 55, 100, 25);
        JTextField goalNameField = new JTextField();
        goalNameField.setBounds(130, 55, 200, 30);

        JLabel targetAmtLbl = new JLabel("Target Amount:");
        targetAmtLbl.setBounds(360, 55, 120, 25);
        JTextField targetAmtField = new JTextField();
        targetAmtField.setBounds(480, 55, 150, 30);

        JButton createGoalBtn = new JButton("Create Goal");
        createGoalBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        createGoalBtn.setBackground(new Color(34,197,94));
        createGoalBtn.setForeground(Color.WHITE);
        createGoalBtn.setBounds(660, 50, 150, 38);

        newGoalCard.add(newGoalTitle); newGoalCard.add(goalNameLbl); newGoalCard.add(goalNameField);
        newGoalCard.add(targetAmtLbl); newGoalCard.add(targetAmtField); newGoalCard.add(createGoalBtn);
        goalsPanel.add(newGoalCard);

        return goalsPanel;
    }

    // --- Profile Panel ---
    JPanel makeProfilePanel() {
        JPanel profilePanel = new JPanel(null);
        profilePanel.setBackground(new Color(235,245,255));

        JLabel header = new JLabel("Profile Settings");
        header.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header.setForeground(new Color(59,130,246));
        header.setBounds(40, 25, 400, 50);
        profilePanel.add(header);

        // Personal Info Card
        JPanel infoCard = new JPanel(null);
        infoCard.setBackground(Color.WHITE);
        infoCard.setBounds(40, 100, 500, 240);
        infoCard.setBorder(new RoundedBorder(18, new Color(191,219,254)));

        JLabel infoTitle = new JLabel("Personal Information");
        infoTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        infoTitle.setForeground(new Color(59,130,246));
        infoTitle.setBounds(22, 15, 300, 30);

        JLabel nameLbl = new JLabel("Full Name:");
        nameLbl.setBounds(22, 60, 100, 25);
        JTextField nameField = new JTextField("John Doe");
        nameField.setBounds(135, 60, 320, 30);

        JLabel emailLbl = new JLabel("Email:");
        emailLbl.setBounds(22, 105, 100, 25);
        JTextField emailField = new JTextField("john@example.com");
        emailField.setBounds(135, 105, 320, 30);

        JButton saveBtn = new JButton("Save Changes");
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        saveBtn.setBackground(new Color(59,130,246));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setBounds(170, 170, 160, 38);

        infoCard.add(infoTitle); infoCard.add(nameLbl); infoCard.add(nameField);
        infoCard.add(emailLbl); infoCard.add(emailField); infoCard.add(saveBtn);
        profilePanel.add(infoCard);

        // Notifications Card
        JPanel notifCard = new JPanel(null);
        notifCard.setBackground(Color.WHITE);
        notifCard.setBounds(570, 100, 450, 240);
        notifCard.setBorder(new RoundedBorder(18, new Color(191,219,254)));

        JLabel notifTitle = new JLabel("Notifications");
        notifTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        notifTitle.setForeground(new Color(59,130,246));
        notifTitle.setBounds(22, 15, 250, 30);

        JCheckBox billReminders = new JCheckBox("Bill Reminders");
        billReminders.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        billReminders.setSelected(true);
        billReminders.setBounds(22, 65, 300, 30);

        JCheckBox budgetAlerts = new JCheckBox("Budget Alerts");
        budgetAlerts.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        budgetAlerts.setSelected(true);
        budgetAlerts.setBounds(22, 105, 300, 30);

        JCheckBox achievementNotif = new JCheckBox("Achievement Notifications");
        achievementNotif.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        achievementNotif.setSelected(true);
        achievementNotif.setBounds(22, 145, 300, 30);

        notifCard.add(notifTitle); notifCard.add(billReminders); notifCard.add(budgetAlerts); notifCard.add(achievementNotif);
        profilePanel.add(notifCard);

        return profilePanel;
    }

    // ----- Helpers -----
    JPanel makeCard(String title, String value, String subtitle, int x, int y, Color bg) {
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(bg);
        card.setBounds(x, y, 240, 90);
        card.setBorder(new RoundedBorder(18, new Color(220,220,230)));
        JLabel tl = new JLabel(title);
        tl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        tl.setBounds(18, 8, 170, 22);
        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 28));
        val.setForeground(new Color(19,19,45));
        val.setBounds(18, 35, 120, 38);
        JLabel sub = new JLabel(subtitle);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sub.setForeground(new Color(110, 68, 255));
        sub.setBounds(160, 56, 80, 18);
        card.add(tl); card.add(val); card.add(sub);
        return card;
    }

    JPanel makeProgressBox(String label, int curr, int goal, int x, int y) {
        JPanel box = new JPanel();
        box.setLayout(null);
        box.setBackground(new Color(160, 130, 255, 210));
        box.setBounds(x, y, 600, 110);
        box.setBorder(new RoundedBorder(22, new Color(200,200,250)));
        JLabel lb = new JLabel(label);
        lb.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lb.setForeground(Color.WHITE);
        lb.setBounds(25, 15, 400, 30);

        JProgressBar bar = new JProgressBar(0, goal);
        bar.setValue(curr);
        bar.setStringPainted(true);
        bar.setString(String.format("\u20B9%,d / \u20B9%,d", curr, goal));
        bar.setFont(new Font("Segoe UI", Font.BOLD, 20));
        bar.setForeground(new Color(90,255,178));
        bar.setBackground(Color.WHITE);
        bar.setBounds(25, 60, 540, 28);

        box.add(lb); box.add(bar);
        return box;
    }

    JPanel makeBadgeBox(int x, int y) {
        JPanel badge = new JPanel();
        badge.setLayout(null);
        badge.setBackground(new Color(242, 250, 245));
        badge.setBounds(x, y, 300, 110);
        badge.setBorder(new RoundedBorder(22, new Color(200, 240, 200)));
        JLabel lb = new JLabel("Your Badges");
        lb.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lb.setForeground(new Color(70,180,100));
        lb.setBounds(20,10,200,25);
        badge.add(lb);

        JLabel star = new JLabel("First Save");
        star.setForeground(new Color(70,180,100));
        star.setFont(new Font("Segoe UI", Font.BOLD, 17));
        star.setBounds(40,48,140,25);
        badge.add(star);

        JLabel cup = new JLabel("Budget Pro");
        cup.setFont(new Font("Segoe UI", Font.BOLD, 17));
        cup.setBounds(180,48,140,25);
        cup.setForeground(new Color(38,120,38));
        badge.add(cup);

        return badge;
    }

    // Rounded border class for cards
    static class RoundedBorder extends LineBorder {
        int arc;
        public RoundedBorder(int arc, Color color) { super(color, 2, true); this.arc = arc; }
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D)g;
            g2.setColor(lineColor);
            g2.setStroke(new BasicStroke(thickness));
            g2.drawRoundRect(x, y, w-1, h-1, arc, arc);
        }
    }
}

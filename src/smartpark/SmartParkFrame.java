package smartpark;

public class SmartParkFrame extends javax.swing.JFrame {
    private final Accounts accounts = new Accounts();

    public SmartParkFrame() {
        initComponents();
        loginButton.addActionListener(event -> logIn());
        clearButton.addActionListener(event -> clearForm());
            exitButton.addActionListener(event -> dispose());
        getRootPane().setDefaultButton(loginButton);
        setMinimumSize(getMinimumSize());
        setLocationRelativeTo(null);
        javax.swing.SwingUtilities.invokeLater(usernameField::requestFocusInWindow);
    }

    private void logIn() {
        String personnel = personnelField.getText().strip();
        if (personnel.isEmpty()) {
            messageLabel.setText("Enter the Personnel on Duty.");
            personnelField.requestFocusInWindow();
            return;
        }

        char[] entered = passwordField.getPassword();
        try {
            if (accounts.matches(usernameField.getText(), entered)) {
                SmartParkSession session = new SmartParkSession(personnel);
                session.open(this, new ParkingDeskForm(session));
            } else {
                messageLabel.setText("Username or Password is Incorrect.");
                passwordField.selectAll();
                passwordField.requestFocusInWindow();
            }
        } catch (java.io.IOException ex) {
            messageLabel.setText("Could not read the local accounts. Try again.");
        } finally {
            java.util.Arrays.fill(entered, '\0');
        }
    }

    private void clearForm() {
        usernameField.setText("");
        passwordField.setText("");
        personnelField.setText("");
        messageLabel.setText(" ");
        usernameField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new SmartParkFrame().setVisible(true));
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        loginCard = new javax.swing.JPanel();
        headingLabel = new javax.swing.JLabel();
        usernameLabel = new javax.swing.JLabel();
        usernameField = new javax.swing.JTextField();
        passwordLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        personnelLabel = new javax.swing.JLabel();
        personnelField = new javax.swing.JTextField();
        messageLabel = new javax.swing.JLabel();
        loginButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        exitButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SmartPark Management");

        headingLabel.setFont(new java.awt.Font("Georgia", 1, 31)); // NOI18N
        headingLabel.setText("SmartPark Management");

        usernameLabel.setFont(new java.awt.Font("Georgia", 1, 18)); // NOI18N
        usernameLabel.setLabelFor(usernameField);
        usernameLabel.setText("Username:");

        passwordLabel.setFont(new java.awt.Font("Georgia", 1, 18)); // NOI18N
        passwordLabel.setLabelFor(passwordField);
        passwordLabel.setText("Password:");

        personnelLabel.setFont(new java.awt.Font("Georgia", 1, 18)); // NOI18N
        personnelLabel.setLabelFor(personnelField);
        personnelLabel.setText("Personnel on Duty:");

        messageLabel.setForeground(new java.awt.Color(155, 38, 44));
        messageLabel.setText(" ");

        loginButton.setBackground(new java.awt.Color(51, 255, 0));
        loginButton.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        loginButton.setText("LOGIN");

        clearButton.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        clearButton.setText("CLEAR");

        exitButton.setBackground(new java.awt.Color(255, 51, 51));
        exitButton.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        exitButton.setText("EXIT");

        javax.swing.GroupLayout loginCardLayout = new javax.swing.GroupLayout(loginCard);
        loginCard.setLayout(loginCardLayout);
        loginCardLayout.setHorizontalGroup(
            loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loginCardLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(loginCardLayout.createSequentialGroup()
                        .addGroup(loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(messageLabel, 0, 544, Short.MAX_VALUE)
                            .addGroup(loginCardLayout.createSequentialGroup()
                                .addComponent(loginButton, 100, 100, 100)
                                .addGap(10, 122, Short.MAX_VALUE)
                                .addComponent(clearButton, 100, 100, 100)
                                .addGap(10, 122, Short.MAX_VALUE)
                                .addComponent(exitButton, 100, 100, 100))
                            .addGroup(loginCardLayout.createSequentialGroup()
                                .addGap(62, 62, 62)
                                .addComponent(headingLabel)))
                        .addGap(30, 30, 30))
                    .addGroup(loginCardLayout.createSequentialGroup()
                        .addComponent(usernameLabel, 166, 166, 166)
                        .addGap(18, 18, 18)
                        .addComponent(usernameField, 100, 366, Short.MAX_VALUE)
                        .addGap(24, 24, 24))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, loginCardLayout.createSequentialGroup()
                        .addGroup(loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(loginCardLayout.createSequentialGroup()
                                .addComponent(personnelLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(personnelField))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, loginCardLayout.createSequentialGroup()
                                .addComponent(passwordLabel, 166, 166, 166)
                                .addGap(18, 18, 18)
                                .addComponent(passwordField, 100, 366, Short.MAX_VALUE)))
                        .addGap(24, 24, 24))))
        );
        loginCardLayout.setVerticalGroup(
            loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loginCardLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(headingLabel)
                .addGap(31, 31, 31)
                .addGroup(loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(usernameLabel)
                    .addComponent(usernameField, 34, 36, 36))
                .addGap(18, 18, 18)
                .addGroup(loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(passwordLabel)
                    .addComponent(passwordField, 34, 36, 36))
                .addGap(18, 18, 18)
                .addGroup(loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(personnelLabel)
                    .addComponent(personnelField, 34, 36, 36))
                .addGap(6, 6, 6)
                .addComponent(messageLabel)
                .addGap(8, 8, 8)
                .addGroup(loginCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(loginButton, 34, 34, 34)
                    .addComponent(clearButton, 34, 34, 34)
                    .addComponent(exitButton, 34, 34, 34))
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 27, Short.MAX_VALUE)
                .addComponent(loginCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, 650)
                .addGap(16, 29, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 27, Short.MAX_VALUE)
                .addComponent(loginCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 28, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        

    // Variables declaration - do not modify                     
    private javax.swing.JButton clearButton;
    private javax.swing.JButton exitButton;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JButton loginButton;
    private javax.swing.JPanel loginCard;
    private javax.swing.JLabel messageLabel;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JTextField personnelField;
    private javax.swing.JLabel personnelLabel;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel usernameLabel;
    // End of variables declaration                   
}
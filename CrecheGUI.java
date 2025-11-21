/**
 *
 * @author Bafana Bhuda
 */
// CrecheGUI.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class CrecheGUI {
    private JFrame frame;
    private JTextField nameField;
    private JRadioButton maleRadio, femaleRadio;
    private JTextArea displayArea;
    private ArrayList<Child> childrenList;
    private JButton registerButton, displayButton;

    public CrecheGUI() {
        childrenList = new ArrayList<>();
        initializeGUI();
    }

    private void initializeGUI() {
        frame = new JFrame("CRECHE 4 YOUR KIDDIE");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(0, 1, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("CRECHE 4 YOUR KIDDIE");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        inputPanel.add(titleLabel);

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        inputPanel.add(genderPanel);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        registerButton = new JButton("Register kiddie");
        displayButton = new JButton("Display kiddies");
        buttonPanel.add(registerButton);
        buttonPanel.add(displayButton);
        inputPanel.add(buttonPanel);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerChild();
            }
        });

        displayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displayChildren();
            }
        });

        frame.setVisible(true);
    }

    private void registerChild() {
        String name = nameField.getText().trim();
        String gender = maleRadio.isSelected() ? "Male" : femaleRadio.isSelected() ? "Female" : "";
        
        if (name.isEmpty() || gender.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter both name and gender",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        childrenList.add(new Child(name, gender));
        clearInputs();
        JOptionPane.showMessageDialog(frame, "Child registered successfully!");
    }

    private void displayChildren() {
        displayArea.setText("");
        if (childrenList.isEmpty()) {
            displayArea.setText("No children registered yet.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (Child child : childrenList) {
            sb.append(child.toString()).append("\n");
        }
        displayArea.setText(sb.toString());
    }

    private void clearInputs() {
        nameField.setText("");
        maleRadio.setSelected(false);
        femaleRadio.setSelected(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CrecheGUI();
            }
        });
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SortedListGUI extends JFrame {
    private final SortedList sortedList;
    private final JTextArea displayArea;
    private final JTextField addInputField;
    private final JTextField searchInputField;

    public SortedListGUI() {
        super("SortedList Data");
        this.sortedList = new SortedList();

        displayArea = new JTextArea(15, 40);
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        addInputField = new JTextField(15);
        JButton addButton = new JButton("Add String (Maintains Sorted Order)");

        JPanel addPanel = new JPanel();
        addPanel.setBorder(BorderFactory.createTitledBorder("Add New Element"));
        addPanel.add(new JLabel("String:"));
        addPanel.add(addInputField);
        addPanel.add(addButton);

        searchInputField = new JTextField(15);
        JButton searchButton = new JButton("Search List");

        JPanel searchPanel = new JPanel();
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search Element"));
        searchPanel.add(new JLabel("String:"));
        searchPanel.add(searchInputField);
        searchPanel.add(searchButton);

        setLayout(new BorderLayout(10, 10));

        JPanel controlPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        controlPanel.add(addPanel);
        controlPanel.add(searchPanel);

        add(controlPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        updateDisplay("Program Initialized. Start adding strings.\n" + sortedList.toString());

        addButton.addActionListener(new AddButtonListener());
        searchButton.addActionListener(new SearchButtonListener());

        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
    }

    private void updateDisplay(String message) {
        displayArea.append("\n" + message + "\n----------------------------------------\n");
        displayArea.setCaretPosition(displayArea.getDocument().getLength());
    }

    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String input = addInputField.getText().trim();
            if (!input.isEmpty()) {
                sortedList.add(input);
                updateDisplay("OPERATION: ADD\nInput String: \"" + input + "\"");
                updateDisplay(sortedList.toString());
                addInputField.setText("");
            } else {
                updateDisplay("ERROR: Please enter a string to add.");
            }
        }
    }

    private class SearchButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String input = searchInputField.getText().trim();
            if (!input.isEmpty()) {
                int result = sortedList.search(input);

                String searchResult;
                if (result >= 0) {
                    searchResult = String.format("SUCCESS: Element \"%s\" **WAS FOUND** at index %d.", input, result);
                } else {
                    int insertionPoint = -(result + 1);
                    searchResult = String.format("NOT FOUND: Element \"%s\" was not found.\n" +
                                    "It **WOULD BE INSERTED** at index %d to maintain the sorted order.",
                            input, insertionPoint);
                }

                updateDisplay("OPERATION: SEARCH\nInput String: \"" + input + "\"");
                updateDisplay(searchResult);

            } else {
                updateDisplay("ERROR: Please enter a string to search.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SortedListGUI().setVisible(true);
        });
    }
}
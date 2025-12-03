import javax.swing.*;
import java.awt.*;

public class SortedListGUI extends JFrame {

    private SortedList sortedList;
    private JTextField addField;
    private JTextField searchField;
    private JTextArea displayArea;

    public SortedListGUI() {
        sortedList = new SortedList();

        setTitle("Sorted List (Binary Search)");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.setLayout(new GridLayout(2, 3));

        top.add(new JLabel("Add Item:"));
        addField = new JTextField();
        top.add(addField);
        JButton addButton = new JButton("Add");
        top.add(addButton);

        top.add(new JLabel("Search Item:"));
        searchField = new JTextField();
        top.add(searchField);
        JButton searchButton = new JButton("Search");
        top.add(searchButton);

        add(top, BorderLayout.NORTH);


        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);


        addButton.addActionListener(e -> {
            String value = addField.getText().trim();
            if (!value.isEmpty()) {
                sortedList.add(value);
                display("Added: " + value);
                addField.setText("");
            }
        });

        searchButton.addActionListener(e -> {
            String value = searchField.getText().trim();
            if (!value.isEmpty()) {
                int index = sortedList.binarySearch(value);

                if (index < sortedList.size() &&
                        sortedList.get(index).equalsIgnoreCase(value)) {
                    display("Search: \"" + value + "\" found at index " + index);
                } else {
                    display("Search: \"" + value + "\" not found. " +
                            "Would be at index " + index);
                }

                searchField.setText("");
            }
        });

        setVisible(true);
    }

    private void display(String msg) {
        displayArea.append(msg + "\n");
        displayArea.append("List: " + sortedList + "\n\n");
    }

    public static void main(String[] args) {
        new SortedListGUI();
    }
}


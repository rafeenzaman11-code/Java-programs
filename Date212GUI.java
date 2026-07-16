import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Date212GUI extends JFrame {
    private UnsortedDate212List unsortedList;
    private SortedDate212List sortedList;
    private JTextArea unsortedTextArea;
    private JTextArea sortedTextArea;
    private JButton loadButton;

    public Date212GUI() {
        unsortedList = new UnsortedDate212List();
        sortedList = new SortedDate212List();

        setTitle("Date212 List");
        setLayout(new BorderLayout());

        unsortedTextArea = new JTextArea(20, 40);
        unsortedTextArea.setEditable(false);
        sortedTextArea = new JTextArea(20, 40);
        sortedTextArea.setEditable(false);

        JScrollPane unsortedScrollPane = new JScrollPane(unsortedTextArea);
        JScrollPane sortedScrollPane = new JScrollPane(sortedTextArea);

        loadButton = new JButton("Load Dates");
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadDatesFromFile("dates.txt"); // Replace with your file name
                updateTextArea();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(loadButton);

        add(unsortedScrollPane, BorderLayout.WEST);
        add(sortedScrollPane, BorderLayout.EAST);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadDatesFromFile(String fileName) {
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while (scanner.hasNextLine()) {
                String dateString = scanner.nextLine();
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                Date date = dateFormat.parse(dateString);
                Date212 date212 = new Date212(date);
                unsortedList.add(date212);
                sortedList.add(date212);
            }
            scanner.close();
        } catch (FileNotFoundException | ParseException e) {
            e.printStackTrace();
        }
    }

    private void updateTextArea() {
        unsortedTextArea.setText("Unsorted List:\n");
        sortedTextArea.setText("Sorted List:\n");

        Date212Node currentUnsorted = unsortedList.head.next;
        Date212Node currentSorted = sortedList.head.next;

        while (currentUnsorted != null) {
            unsortedTextArea.append(currentUnsorted.data.toString() + "\n");
            currentUnsorted = currentUnsorted.next;

            sortedTextArea.append(currentSorted.data.toString() + "\n");
            currentSorted = currentSorted.next;
        }
    }
}


import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    JTabbedPane tabbedPane;
    int fileCount = 0;

    public MainFrame() {
        setTitle("YSH Studio");
        setSize(1100, 700);
        setMinimumSize(new Dimension(800, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        tabbedPane = new JTabbedPane();

        JButton newTabButton = new JButton("+");
        newTabButton.setFocusPainted(false);
        newTabButton.setBorderPainted(false);
        newTabButton.setContentAreaFilled(false);
        newTabButton.setFont(new Font("Arial", Font.PLAIN, 20));
        newTabButton.addActionListener(e -> addNewTab());

        JPanel editorPanel = new JPanel(new BorderLayout());
        editorPanel.add(tabbedPane, BorderLayout.CENTER);
        editorPanel.add(newTabButton, BorderLayout.EAST);

        add(editorPanel, BorderLayout.CENTER);

        addNewTab();
        setVisible(true);
    }

    private void addNewTab() {
        fileCount++;

        Editor editor = new Editor();

        JScrollPane scrollPane = new JScrollPane(editor);
        scrollPane.setBorder(null);
        scrollPane.setRowHeaderView(new Gutter(editor));

        String title = "Untitled-" + fileCount;

        tabbedPane.addTab(title, scrollPane);

        int index = tabbedPane.indexOfComponent(scrollPane);

        JPanel tabHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        tabHeader.setOpaque(false);

        JLabel tabTitle = new JLabel(title);

        JButton closeButton = new JButton("X");
        closeButton.setFont(new Font("Arial", Font.PLAIN, 16));
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setMargin(new Insets(0, 3, 0, 3));

        closeButton.addActionListener(e -> {
            int tabIndex = tabbedPane.indexOfComponent(scrollPane);

            if (tabIndex != -1) {
                tabbedPane.removeTabAt(tabIndex);
            }

            if (tabbedPane.getTabCount() == 0) {
                addNewTab();
            }
        });

        tabHeader.add(tabTitle);
        tabHeader.add(closeButton);

        tabbedPane.setTabComponentAt(index, tabHeader);
        tabbedPane.setSelectedIndex(index);

        editor.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}

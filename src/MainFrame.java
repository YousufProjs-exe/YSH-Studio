
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.nio.file.Files;


public class MainFrame extends JFrame {

    JTabbedPane tabbedPane;
    int fileCount = 0;

    public MainFrame() {
        setTitle("YSH Studio");
        setSize(1100, 700);
        setMinimumSize(new Dimension(800, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem openItem = new JMenuItem("Open");
        openItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));

        openItem.addActionListener(e -> openFile());

        fileMenu.add(openItem);
        menuBar.add(fileMenu);

        setJMenuBar(menuBar);

        tabbedPane = new JTabbedPane();

        add(tabbedPane, BorderLayout.CENTER);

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

    private void openFile() {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        File file = chooser.getSelectedFile();

        try {
            String content = Files.readString(file.toPath());

            Editor editor = new Editor();
            editor.setText(content);
            editor.setCaretPosition(0);

            JScrollPane scrollPane = new JScrollPane(editor);
            scrollPane.setBorder(null);
            scrollPane.setRowHeaderView(new Gutter(editor));

            String title = file.getName();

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
                tabbedPane.remove(scrollPane);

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
        
        catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "Could not open file:\n" + e.getMessage(),
                "Open File Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}

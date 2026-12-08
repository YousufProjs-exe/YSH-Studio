
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.nio.file.Files;
import javax.swing.tree.*;
import java.util.Arrays;
import java.util.Comparator;

public class MainFrame extends JFrame {

    JTabbedPane tabbedPane;
    int fileCount = 0;
    JPanel explorerPanel;
    JLabel folderName;
    JTree fileTree;
    File workspace;

    public MainFrame() {

        Window();
        MenuBar();
        EditorArea();
        Explorer();

        setVisible(true);
    }

    private void Window() { 

        setTitle("YSH Studio");
        setSize(1100, 700);
        setMinimumSize(new Dimension(800, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void MenuBar() {

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem openItem = new JMenuItem("Open");

        openItem.setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK ) );
        openItem.addActionListener(e -> openFile());

        fileMenu.add(openItem);
        menuBar.add(fileMenu);

        setJMenuBar(menuBar);
    }

    private void EditorArea() {

        tabbedPane = new JTabbedPane();
        add(tabbedPane, BorderLayout.CENTER);
        addNewTab();
    }

    private void addNewTab() {

        fileCount++;
        Editor editor = new Editor();
        JScrollPane scrollPane = EditorScrollPane(editor);
        String title = "Untitled-" + fileCount;

        tabbedPane.addTab(title, scrollPane);
        TabHeader(scrollPane, title);
        tabbedPane.setSelectedComponent(scrollPane);
        editor.requestFocusInWindow();
    }

    private void Explorer() {

        explorerPanel = new JPanel(new BorderLayout());
        explorerPanel.setPreferredSize(new Dimension(220, 0));

        JPanel explorerHeader = new JPanel(new BorderLayout());
        JLabel explorerTitle = new JLabel("EXPLORER");
        JButton openFolder = new JButton("Open Folder");
        JButton newFile = new JButton("New File");
        JPanel exploreButtons = new JPanel(new GridLayout(1, 2));

        openFolder.addActionListener(e -> openFolder());
        newFile.addActionListener(e -> createFile());
        exploreButtons.add(openFolder);
        exploreButtons.add(newFile);

        explorerTitle.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        folderName = new JLabel("No Folder Opened");
        folderName.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        explorerHeader.add(explorerTitle, BorderLayout.NORTH);
        explorerHeader.add(folderName, BorderLayout.CENTER);

        fileTree = new JTree(new DefaultMutableTreeNode("No Folder Opened"));
        fileTree.setRootVisible(true);
        fileTree.setShowsRootHandles(true);

        fileTree.setCellRenderer(new DefaultTreeCellRenderer() {

            public Component getTreeCellRendererComponent(
                JTree tree, Object value, boolean selected,
                boolean expanded, boolean leaf, int row, boolean focus
            ) {
                super.getTreeCellRendererComponent( tree, value, selected, expanded, leaf, row, focus);

                DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;

                if (node.getUserObject() instanceof File) {
                    File file = (File) node.getUserObject();
                    setText(file.getName());
                }

                return this;
            }
        });

        fileTree.addMouseListener(new MouseAdapter() {
            
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2) {

                    TreePath path = fileTree.getPathForLocation(e.getX(), e.getY());

                    if (path == null) return;

                    DefaultMutableTreeNode node = (DefaultMutableTreeNode) path.getLastPathComponent();

                    if (node.getUserObject() instanceof File) {

                        File file = (File) node.getUserObject();

                        if (file.isFile()) {
                            openFile(file);
                        }
                    }
                }
            }
        });

        explorerPanel.add(explorerHeader, BorderLayout.NORTH);
        explorerPanel.add(new JScrollPane(fileTree), BorderLayout.CENTER);
        explorerPanel.add(exploreButtons, BorderLayout.SOUTH);

        add(explorerPanel, BorderLayout.WEST);
    }

    private void addFiles(DefaultMutableTreeNode node, File folder) {

        File[] files = folder.listFiles();

        if (files == null) return;

        Arrays.sort(files, Comparator.comparing(File::isFile).thenComparing(File::getName, String.CASE_INSENSITIVE_ORDER));

        for (File file : files) {

            DefaultMutableTreeNode child = new DefaultMutableTreeNode(file);

            node.add(child);

            if (file.isDirectory()) {
                addFiles(child, file);
            }
        }
    }

    private void TabHeader(JScrollPane scrollPane, String title) {

        JPanel tabHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        tabHeader.setOpaque(false);
        JLabel tabTitle = new JLabel(title);
        JButton closeButton = new JButton("X");
        int index = tabbedPane.indexOfComponent(scrollPane);

        closeButton.setFont(new Font("Arial", Font.PLAIN, 16));
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setMargin(new Insets(0, 3, 0, 3));
        closeButton.addActionListener(e -> closeTab(scrollPane));

        tabHeader.add(tabTitle);
        tabHeader.add(closeButton);
        tabbedPane.setTabComponentAt(index, tabHeader);
    }

    private void closeTab(JScrollPane scrollPane) {

        int index = tabbedPane.indexOfComponent(scrollPane);

        if (index != -1) {
            tabbedPane.removeTabAt(index);
        }

        if (tabbedPane.getTabCount() == 0) {
            addNewTab();
        }
    }

    private JScrollPane EditorScrollPane(Editor editor) {

        JScrollPane scrollPane = new JScrollPane(editor);

        scrollPane.setBorder(null);
        scrollPane.setRowHeaderView(new Gutter(editor));

        return scrollPane;
    }

    private void openFile() {

        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        openFile(chooser.getSelectedFile());
    }

    private void openFile(File file) {

        if (file == null || !file.isFile()) return;

        try {

            String content = Files.readString(file.toPath());
            Editor editor = new Editor();
            JScrollPane scrollPane = EditorScrollPane(editor);

            editor.setText(content);
            editor.setCaretPosition(0);
            tabbedPane.addTab(file.getName(), scrollPane);
            TabHeader(scrollPane, file.getName());
            tabbedPane.setSelectedComponent(scrollPane);
            editor.requestFocusInWindow();

        }
        catch (Exception e) {
            JOptionPane.showMessageDialog( this, "Could not open file:\n" + e.getMessage(), "Open File Error", JOptionPane.ERROR_MESSAGE );
        }
    }

    private void openFolder(){
        
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if(chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        workspace = chooser.getSelectedFile();
        if(workspace == null || !workspace.isDirectory()) return;
        folderName.setText(workspace.getName());
        updateExplorer();
    }

    private void updateExplorer() {

        DefaultMutableTreeNode root = new DefaultMutableTreeNode(workspace);
        addFiles(root, workspace);
        fileTree.setModel(new DefaultTreeModel(root));
        fileTree.expandRow(0);
    }

    private void createFile(){
        if(workspace == null) return;
        DefaultMutableTreeNode node = (DefaultMutableTreeNode) fileTree.getLastSelectedPathComponent();
        File folder = workspace;
        if ( node != null && node.getUserObject() instanceof File) {
            File selected = (File) node.getUserObject();
            folder = selected.isDirectory() ? selected : selected.getParentFile();
        }
        String name= JOptionPane.showInputDialog(this, "File Name:");
        if(name == null || name.trim().isEmpty()) return;

        File file = new File(folder, name.trim());

        try {
            if (!file.getCanonicalFile().getParentFile().equals(folder.getCanonicalFile())) return; 
            if ( file.exists()) {
                JOptionPane.showMessageDialog(this, "File already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (file.createNewFile()) {
                updateExplorer();
            } 
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Could not create file:\n" + e.getMessage(), "Create File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {

        SwingUtilities.invokeLater(MainFrame::new);
    }
}

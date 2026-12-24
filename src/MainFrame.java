import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.tree.*;
import java.util.Arrays;
import java.util.Comparator;

public class MainFrame extends JFrame {
    JTabbedPane tabbedPane;
    JPanel explorerPanel;
    JPanel editorArea;
    JPanel toolbar;
    JPanel topbar; 
    JLabel projectTitle;
    JLabel workspacStatus;
    JLabel folderName;
    JLabel fileStatus; 
    JMenuBar menuBar;
    JTree fileTree;
    JCheckBoxMenuItem wordWrapItem;
    JCheckBoxMenuItem lineNumbersItem;
    CardLayout editorLayout;
    EmptyPage emptyPage;
    File workspace;
    int fileCount = 0;
    boolean wordWrap = false;
    boolean showLineNumbers = true;

    public MainFrame() {
        Themes.Dark();
        Window();
        MenuBar();
        TopBar();
        TabShortcut();
        EditorArea();
        Explorer();
        Toolbar();
        //Themes.Dark();
        setVisible(true);
    }

    private void Window() {
        setTitle("YSH Studio");
        setSize(1100, 700);
        setMinimumSize(new Dimension(800, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void TopBar() { 
        topbar = new JPanel(new BorderLayout());
        topbar.setBackground(Themes.panel);
        topbar.setPreferredSize(new Dimension(0, 36)); 
        topbar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Themes.border));

        // JButton panelButton = new JButton("/");
        JButton panelButton = new JButton("\u2630");
        panelButton.setFocusPainted(false);
        panelButton.setBorderPainted(false); 
        panelButton.setContentAreaFilled(false); 
        panelButton.setForeground(Themes.foreground); 
        panelButton.setFont(new Font("Dialog", Font.PLAIN, 16));
        panelButton.addActionListener(e-> toggleExplorer()); 

        projectTitle = new JLabel("YSH Studio"); 
        projectTitle.setForeground(Themes.foreground);
        projectTitle.setFont(new Font("Menlo", Font.PLAIN, 12));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        left.setBackground(Themes.panel);
        left.add(panelButton);
        left.add(projectTitle);

        topbar.add(left, BorderLayout.WEST);  // silly mistake fix 
        add(topbar, BorderLayout.NORTH);

    }

    // toolbar & taskbar both ! 
    private void Toolbar() {
        toolbar = new JPanel(new BorderLayout());
        // toolbar.setPreferredSize(new Dimension(0, 30));
        // toolbar.setBackground(new Color(30, 30, 30) );
        toolbar.setPreferredSize(new Dimension(0, 32));
        toolbar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Themes.border));
        toolbar.setBackground(Themes.panel);
        
        workspacStatus = new JLabel("   No Workspace");
        fileStatus = new JLabel("Welcome    ");
        
        workspacStatus.setFont(new Font("Menlo", Font.PLAIN, 11));
        fileStatus.setFont(new Font("Menlo", Font.PLAIN, 11)); 

        // toolbar.add(workspacStatus, BorderLayout.SOUTH);
        toolbar.add(workspacStatus, BorderLayout.WEST); 
        toolbar.add(fileStatus, BorderLayout.EAST); 

        add(toolbar, BorderLayout.SOUTH);

        setToolbarTheme();
        updateToolbar(); 

    }   

    private void updateToolbar() {
        if (workspacStatus == null || fileStatus == null )  return ; 
        workspacStatus.setText("    " + (workspace == null ? "No Workspace " : workspace.getName())); 

        Editor editor = getCurrentEditor(); 

        if(editor == null)  {
            fileStatus.setText("Welcome ");
        }
        else {
            File file = editor.getFile(); 
            fileStatus.setText((file == null ? "Untitled" : file.getName()) + " ");
        }
        toolbar.repaint();
    }

    private void setToolbarTheme() {
        toolbar.setBackground(Themes.panel);
        topbar.setBackground(Themes.panel);
        topbar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Themes.border));
        workspacStatus.setForeground(Themes.foreground);
        fileStatus.setForeground(Themes.foreground);
        toolbar.repaint();
    }

    private void MenuBar() { 
        // bar 
        menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu editorMenu = new JMenu("Editor");
        JMenu appearancMenu = new JMenu("Appearance");
        JMenu themeMenu = new JMenu("Theme");
        JMenu viewMenu = new JMenu("View"); 

        // items
        JMenuItem projectPanel = new JMenuItem("Project Panel"); 
        JMenuItem findItem = new JMenuItem("Find");
        JMenuItem replaceItem = new JMenuItem("Replace");
        JMenuItem goTo = new JMenuItem("Go To Line");
        wordWrapItem = new JCheckBoxMenuItem("Word Wrap");
        lineNumbersItem = new JCheckBoxMenuItem("Line Numbers", true);
        JMenuItem darkTheme = new JMenuItem("Dark");
        JMenuItem pinkTheme = new JMenuItem("Pink");
        JMenuItem gruvboxTheme = new JMenuItem("Gruvbox Ligth");  //vim inspired 
        JMenuItem indentSizeItem = new JMenuItem("Indentation Size");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem closeItem = new JMenuItem("Close Tab");
        // JMenuItem newItem = new JMenuItem("New");
        JMenuItem newItem = new JMenuItem("New File");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAllItem = new JMenuItem("Save All");
        JMenuItem saveAsItem = new JMenuItem("Save As");
        JMenuItem exit = new JMenuItem("Exit"); 

        // shortcuts 
        projectPanel.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_B, InputEvent.CTRL_DOWN_MASK));
        findItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F, InputEvent.CTRL_DOWN_MASK));
        // replaceItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_H, InputEvent.CTRL_DOWN_MASK));
        wordWrapItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK));
        // lineNumbersItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK));
        openItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));
        closeItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, InputEvent.CTRL_DOWN_MASK));
        newItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
        saveItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        saveAllItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK));
        saveAsItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));

        // listeners 
        projectPanel.addActionListener(e -> toggleExplorer()); 
        findItem.addActionListener(e -> finditeam());
        replaceItem.addActionListener(e -> replaceitem());
        // getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_H, InputEvent.CTRL_DOWN_MASK), "replace");
        // getRootPane().getActionMap().put("replace", new AbstractAction() {
        //     public void actionPerformed(ActionEvent e) {
        //         replaceitem();
        //     }
        // });
        goTo.addActionListener(e -> goToLine());
        wordWrapItem.addActionListener(e -> toggleWordWrap(wordWrapItem.isSelected()));
        lineNumbersItem.addActionListener(e -> toggleLineNumbers(lineNumbersItem.isSelected()));
        openItem.addActionListener(e -> openFile()); 
        closeItem.addActionListener(e -> closeCurrentTab());
        saveItem.addActionListener(e -> saveFile()); 
        saveAllItem.addActionListener(e -> saveAll());
        newItem.addActionListener(e -> addNewTab());
        saveAsItem.addActionListener(e -> saveFileAs());
        exit.addActionListener(e -> closeStudio());  
        indentSizeItem.addActionListener(e -> {
            String value = JOptionPane.showInputDialog(this, "Indentation size (1-8 spaces):", Editor.getIndentSize());
            if ( value == null) return ; 
            try {
                int size = Integer.parseInt(value.trim()); 

                if (size < 1 || size > 8) {
                    JOptionPane.showMessageDialog(this, "Choose between 1 and 8.");
                    return ;

                }

                Editor.setIndentSize(size);

            }
            catch(NumberFormatException ex) { 
                JOptionPane.showMessageDialog(this, "Enter a valid number.");
            }
        });
        darkTheme.addActionListener(e -> ChangeTheme(0));
        pinkTheme.addActionListener(e -> ChangeTheme(1));
        gruvboxTheme.addActionListener(e -> ChangeTheme(2));

        // actually to menu 
        fileMenu.add(openItem);
        fileMenu.add(closeItem);
        fileMenu.add(newItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAllItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exit);
        viewMenu.add(projectPanel); 
        editorMenu.add(indentSizeItem); 
        editorMenu.add(findItem);
        editorMenu.add(replaceItem);
        editorMenu.add(goTo);
        editorMenu.add(wordWrapItem);
        editorMenu.add(lineNumbersItem);
        themeMenu.add(darkTheme);
        themeMenu.add(pinkTheme);
        themeMenu.add(gruvboxTheme);
        appearancMenu.add(themeMenu);
        
        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(editorMenu);
        menuBar.add(appearancMenu);
        setJMenuBar(menuBar); 
        setMenuTheme(); 
    }

    private void EditorArea() {
        editorLayout = new CardLayout();
        editorArea = new JPanel(editorLayout);
        tabbedPane = new JTabbedPane();
        // Experimental maybe 
        tabbedPane.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI() {
            protected int calculatedTabAreaHeight(int placement, int runs, int maxHeight) {
                return 36;
            }
            protected void painttabArea(Graphics g, int placement, int selectedIndex) {
                g.setColor(Themes.panel);
                g.fillRect(0, 0, tabbedPane.getWidth(), 36); 
                super.paintTabArea(g, placement, selectedIndex);
            }
            protected void paintContentBorder(Graphics g, int placement, int index, int x, int y, int width, int height, boolean selected) {  
                g.setColor(selected ? Themes.background : Themes.panel);
                g.fillRect(x, y, width, height);
            }
            protected void paintTabBorder(Graphics g, int placement, int index, int x, int y, int width, int height, boolean selected) {  } 
            protected Insets getTabInsets(int placement, int index) { 
                return new Insets(0, 14, 0, 14); 
            }
            protected void paintContentBorder(Graphics g, int placement, int selectedIndex) { 
                g.setColor(Themes.border);
                g.drawLine(0, 35, tabbedPane.getWidth(), 35);
            }
        });
        tabbedPane.addChangeListener( e -> { setTabHeaderTheme(); updateToolbar(); } );

        emptyPage = new EmptyPage(this::addNewTab, this::openFile, this::openFolder);
        editorArea.add(emptyPage, "empty");
        editorArea.add(tabbedPane, "editors");

        add(editorArea, BorderLayout.CENTER);

        JScrollPane welcome = new JScrollPane(  new HomePage(this::addNewTab, this::openFile, this::openFolder)  );
        welcome.setBorder(null);

        tabbedPane.addTab("Welcome", welcome);
        TabHeader(welcome, "Welcome");

        editorLayout.show(editorArea, "editors");
    }

    private void addNewTab() {
        fileCount++;
        addEditorTab(new Editor(), "Untitled-" + fileCount);
        // addEditorTab(new Editor(), "Welcome");
    }

    private void addEditorTab(Editor editor, String title) {
        editor.setLineWrap(wordWrap);
        editor.setWrapStyleWord(wordWrap);
        editor.getInputMap(JComponent.WHEN_FOCUSED).put(KeyStroke.getKeyStroke(KeyEvent.VK_W, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK), "toggleWordWrap");
        // editor.getInputMap(JComponent.WHEN_FOCUSED).put(KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK), "toggleLineNumbers");
        editor.getInputMap(JComponent.WHEN_FOCUSED).put(KeyStroke.getKeyStroke(KeyEvent.VK_H, InputEvent.CTRL_DOWN_MASK), "openReplace");
        editor.getInputMap(JComponent.WHEN_FOCUSED).put(KeyStroke.getKeyStroke(KeyEvent.VK_G, InputEvent.CTRL_DOWN_MASK), "goTo");
        editor.getActionMap().put("toggleWordWrap", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                toggleWordWrap(!wordWrap);
            }
        });

        // editor.getActionMap().put("toggleLineNumbers", new AbstractAction() {
        //     public void actionPerformed(ActionEvent e) {
        //         toggleLineNumbers(!showLineNumbers);
        //     }
        // });

        editor.getActionMap().put("openReplace", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                replaceitem();
            }
        });
        editor.getActionMap().put("goTo", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                goToLine();
            }
        });
        JScrollPane scrollPane = EditorScrollPane(editor);
        tabbedPane.addTab(title, scrollPane);
        TabHeader(scrollPane, title);
        editor.putClientProperty("tabTitle", title);
        editor.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                markModified(editor);
            }
            public void removeUpdate(DocumentEvent e) {
                markModified(editor);
            }
            public void changedUpdate(DocumentEvent e) {
                markModified(editor);
            }
        });
        tabbedPane.setSelectedComponent(scrollPane);
        editor.requestFocusInWindow();
        editorLayout.show(editorArea, "editors");
    }

    private void Explorer() {
        explorerPanel = new JPanel(new BorderLayout());
        explorerPanel.setPreferredSize(new Dimension(220, 0));
        explorerPanel.setBackground(Themes.panel);
        explorerPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Themes.border));

        JPanel explorerHeader = new JPanel(new BorderLayout());
        explorerHeader.setBackground(Themes.panel);

        JLabel explorerTitle = new JLabel("EXPLORER");
        explorerTitle.setForeground(Themes.secondary);
        explorerTitle.setFont(new Font("Menlo", Font.BOLD, 11));

        JButton openFolder = new JButton("Open Folder");
        JButton newFile = new JButton("New File");
        JPanel exploreButtons = new JPanel(new GridLayout(1, 2, 5, 0));
        exploreButtons.setBackground(Themes.panel);
        exploreButtons.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        openFolder.addActionListener(e -> openFolder());
        newFile.addActionListener(e -> createFile());

        for (JButton button : new JButton[]{openFolder, newFile}) {
            button.setBackground(Themes.panel);
            button.setForeground(Themes.foreground);
            button.setFont(new Font("Menlo", Font.PLAIN, 11));
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createLineBorder(Themes.border));
        }

        exploreButtons.add(openFolder);
        exploreButtons.add(newFile);

        explorerTitle.setBorder(BorderFactory.createEmptyBorder(12, 10, 10, 10));
        folderName = new JLabel("No Folder Opened");
        folderName.setForeground(Themes.foreground);
        folderName.setFont(new Font("Menlo", Font.PLAIN, 12));
        folderName.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        explorerHeader.add(explorerTitle, BorderLayout.NORTH);
        explorerHeader.add(folderName, BorderLayout.CENTER);

        fileTree = new JTree(new DefaultMutableTreeNode("No Folder Opened"));
        fileTree.setRootVisible(true);
        fileTree.setShowsRootHandles(true);
        fileTree.setBackground(Themes.panel);
        fileTree.setForeground(Themes.foreground);
        fileTree.setFont(new Font("Menlo", Font.PLAIN, 12));
        fileTree.setRowHeight(24);
        fileTree.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        fileTree.setCellRenderer(new DefaultTreeCellRenderer() {
            public Component getTreeCellRendererComponent(JTree tree, Object value, boolean selected,
                boolean expanded, boolean leaf, int row, boolean focus) {
                super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, focus);

                DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;

                if (node.getUserObject() instanceof File) {
                    setText(((File) node.getUserObject()).getName());
                }

                setBackgroundNonSelectionColor(Themes.panel);
                setTextNonSelectionColor(Themes.foreground);
                setBackgroundSelectionColor(Themes.selection);
                setTextSelectionColor(Themes.foreground);
                setBorderSelectionColor(Themes.accent);

                return this;
            }
        });

        fileTree.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() != 2) return;
                TreePath path = fileTree.getPathForLocation(e.getX(), e.getY());
                if (path == null) return;
                DefaultMutableTreeNode node = (DefaultMutableTreeNode) path.getLastPathComponent();
                if (node.getUserObject() instanceof File) {
                    File file = (File) node.getUserObject();
                    if (file.isFile()) openFile(file);
                }
            }
        });

        JScrollPane treeScroll = new JScrollPane(fileTree);
        treeScroll.setBorder(null);
        treeScroll.getViewport().setBackground(Themes.panel);
        treeScroll.setBackground(Themes.panel);

        explorerPanel.add(explorerHeader, BorderLayout.NORTH);
        explorerPanel.add(treeScroll, BorderLayout.CENTER);
        explorerPanel.add(exploreButtons, BorderLayout.SOUTH);

        add(explorerPanel, BorderLayout.WEST);
        explorerPanel.setVisible(false); 
    }

    private void addFiles(DefaultMutableTreeNode node, File folder) {
        File[] files = folder.listFiles();
        if (files == null) return;

        Arrays.sort(files, Comparator.comparing(File::isFile).thenComparing(File::getName, String.CASE_INSENSITIVE_ORDER));

        for (File file : files) {
            DefaultMutableTreeNode child = new DefaultMutableTreeNode(file);
            node.add(child);
            if (file.isDirectory()) addFiles(child, file);
        }
    }

    private void toggleExplorer() {
        explorerPanel.setVisible(!explorerPanel.isVisible());

        if(!explorerPanel.isVisible()) {
            Editor editor = getCurrentEditor(); 
            if(editor != null ) editor.requestFocusInWindow(); 
        }

        revalidate();
        repaint();
    }

    private void finditeam(){
        Editor editor = getCurrentEditor();
        if(editor == null) return ;

        JDialog dialog = new JDialog(this, "Find in File", false);
        dialog.setLayout(new BorderLayout(8, 8));

        JTextField searchField = new JTextField(22);
        JLabel countLabel = new JLabel("0 matches"); 

        JButton prev = new JButton("Previous");
        JButton next = new JButton("Next");

        JPanel searchPanel = new JPanel(new BorderLayout(6, 0));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10,5, 10));
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(countLabel, BorderLayout.EAST); 

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT)); 
        buttons.add(prev); 
        buttons.add(next);

        dialog.add(searchPanel, BorderLayout.CENTER);
        dialog.add(buttons, BorderLayout.SOUTH);

        final int[] currentMatch = {-1}; 
        final int[] matchCount = {0}; 

        Runnable updateMatches =  () -> {
            String query = searchField.getText(); 
            String content = editor.getText().toLowerCase();
            query = query.toLowerCase(); 

            matchCount[0] = 0; 
            currentMatch[0] = -1;

            if(!query.isEmpty()) {
                int index =0;
                while ((index = content.indexOf(query, index)) != -1) {
                    matchCount[0]++; 
                    index += query.length(); 
                    
                }
            }
            countLabel.setText(" " + matchCount[0] + " matches ");
        };

        Runnable findNext = () -> { 
            String query = searchField.getText();
            if ( query.isEmpty() || matchCount[0] == 0) return;

            String content = editor.getText().toLowerCase(); 
            int start = editor.getCaretPosition(); 

            int index = content.indexOf(query.toLowerCase(), start);

            if (index == -1) {
                index = content.indexOf(query.toLowerCase());
            }

            if (index != -1) {
                editor.requestFocusInWindow();
                editor.select(index, index + query.length() ); 
                currentMatch[0] = index;
            }
        };

        Runnable findprevious = () -> {
            String query = searchField.getText();
            if (query.isEmpty() || matchCount[0] == 0 ) {
                return ;
            }

            String content = editor.getText().toLowerCase();
            int start = Math.max(0, editor.getCaretPosition() - query.length() - 1);

            int index = content.lastIndexOf(query.toLowerCase(), start);

            if (index == -1 ) {
                index = content.lastIndexOf(query.toLowerCase());

            }

            if (index != -1) {
                editor.requestFocusInWindow();
                editor.select(index, index + query.length());
                currentMatch[0] = index;
            }
        };

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { 
                updateMatches.run();
            }
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                updateMatches.run();
            }
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                updateMatches.run();
            }
        });

        searchField.addActionListener(e -> findNext.run());
        next.addActionListener(e -> findNext.run());
        prev.addActionListener(e -> findprevious.run());

        dialog.getRootPane().getActionMap().put("closeFind", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { 
                dialog.dispose();
                editor.requestFocusInWindow();
            }
        });

        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
        searchField.requestFocusInWindow();

    }

    private void replaceitem() {
        Editor editor = getCurrentEditor();
        if (editor == null) {
            return ;    
        }

        JDialog dialog = new JDialog(this, "Replace in Flie", false);
        dialog.setLayout(new BorderLayout(8, 8));

        JTextField searchField = new JTextField(22);
        JTextField replaceField = new JTextField(22);
        JLabel countLabel = new JLabel("0 matches");

        JButton prev = new JButton("Previous");
        JButton nxt = new JButton("Next");
        JButton replace = new JButton("Repalce");
        JButton replaceAll = new JButton("Replace All");

        JPanel fields = new JPanel(new GridLayout(2, 2, 6, 6));
        fields.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        fields.add(new JLabel("Find"));
        fields.add(searchField);
        fields.add(new JLabel("Replace"));
        fields.add(replaceField);

        JPanel navigation = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        navigation.add(countLabel);
        navigation.add(prev);
        navigation.add(nxt);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.add(replace);
        actions.add(replaceAll);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(navigation, BorderLayout.NORTH);
        bottom.add(actions, BorderLayout.SOUTH);
        dialog.add(fields, BorderLayout.CENTER);
        dialog.add(bottom, BorderLayout.SOUTH);

        Runnable updateCount = () -> {
            String query = searchField.getText().toLowerCase();
            String content = editor.getText().toLowerCase();

            int count = 0;
            int index = 0;

            if (!query.isEmpty()) {
                while ((index = content.indexOf(query, index)) != -1 ) {
                    count++;
                    index += query.length();
                }
            }

            countLabel.setText(count + "  matches");
        };

        Runnable findNext = () -> {
            String query = searchField.getText();
            if (query.isEmpty()) {
                return ;    
            }

            String content = editor.getText().toLowerCase();
            int index = content.indexOf(query.toLowerCase(), editor.getCaretPosition());

            if (index == -1) {
                index = content.indexOf(query.toLowerCase());
            }

            if (index != -1) {
                editor.requestFocusInWindow();
                editor.select(index, index + query.length());
            }
        };

        Runnable findPrevious = () -> {
            String query = searchField.getText();
            if (query.isEmpty()) {
                return ;
            }

            String content = editor.getText().toLowerCase();
            int start = Math.max(0, editor.getCaretPosition() - query.length() - 1);
            int index = content.lastIndexOf(query.toLowerCase(), start);

            if (index == -1) {
                index = content.lastIndexOf(query.toLowerCase());
            }

            if (index != -1) {
                editor.requestFocusInWindow();
                editor.select(index, index + query.length());
            }

        };
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updateCount.run();
            }
            public void removeUpdate(DocumentEvent e) {
                updateCount.run();
            }
            public void changedUpdate(DocumentEvent e) {
                updateCount.run();
            }
        });

        nxt.addActionListener(e -> findNext.run());
        prev.addActionListener(e -> findPrevious.run());
        searchField.addActionListener(e -> findNext.run());
        replace.addActionListener(e -> {
            String query = searchField.getText();
            if (query.isEmpty()) {
                return ;
            }

            String selected = editor.getSelectedText();

            if (selected != null && selected.equalsIgnoreCase(query)) {
                editor.replaceSelection(replaceField.getText());
            }

            findNext.run();
            updateCount.run();  
        });
        replaceAll.addActionListener(e -> {

            String query = searchField.getText();
            if (query.isEmpty()) {
                return;
            }

            String content = editor.getText();
            String lowerContent = content.toLowerCase();
            String lowerQuery = query.toLowerCase();
            String replacement = replaceField.getText();

            StringBuilder result = new StringBuilder();
            int start = 0;
            int index;

            while ((index = lowerContent.indexOf(lowerQuery, start)) != -1  ) {
                result.append(content, start, index);
                result.append(replacement);
                start = index + query.length();
            }

            result.append(content.substring(start));
            editor.setText(result.toString());
            updateCount.run();
        });

        dialog.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "closeReplace");
        dialog.getRootPane().getActionMap().put("closeReplace", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
                editor.requestFocusInWindow();
            }
        });

        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
        searchField.requestFocusInWindow();
    }

    private void goToLine() {
        Editor editor = getCurrentEditor();
        if (editor == null) {
            return ;
        }

        String input = JOptionPane.showInputDialog(this, "Enter line number", "Go to Line", JOptionPane.PLAIN_MESSAGE);

        if (input == null || input.trim().isEmpty()) {
            return; 
        }

        try { 
            int line = Integer.parseInt(input.trim() ); 

            if (line < 1 || line > editor.getLineCount()) { 
                JOptionPane.showMessageDialog(this, "Line number out of range :?");
                return; 
            }

            int pos = editor.getLineStartOffset(line -1);
            editor.setCaretPosition(pos);
            editor.requestFocusInWindow();
        }
        catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid line nummber :D");
        }
        catch (javax.swing.text.BadLocationException ex) {
            JOptionPane.showMessageDialog(this, "Could not navigate to line.");
        }
    }

    private void toggleWordWrap(boolean enabled){ 
        wordWrap = enabled;
        wordWrapItem.setSelected(enabled);

        for(int i = 0; i < tabbedPane.getTabCount(); i ++) {
            Component component = tabbedPane.getComponentAt(i);

            if (!(component instanceof JScrollPane)) {
                continue;
            }

            Component view = ((JScrollPane) component).getViewport().getView(); 

            if (view instanceof Editor) {
                Editor editor = (Editor) view;
                editor.setLineWrap(enabled);
                editor.setWrapStyleWord(enabled);
            }
        }
    }

    private void toggleLineNumbers(boolean enabled) {
        showLineNumbers = enabled;
        lineNumbersItem.setSelected(enabled);
    
        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            Component component = tabbedPane.getComponentAt(i);
        
            if (!(component instanceof JScrollPane)) continue;
        
            JScrollPane scrollPane = (JScrollPane) component;
            Gutter gutter = (Gutter) scrollPane.getClientProperty("lineNumberGutter");
        
            if (gutter != null) {
                scrollPane.setRowHeaderView(null);
                if (enabled) {
                    scrollPane.setRowHeaderView(gutter);
                }
            }
        }
    }

    private void TabShortcut()  {
        for ( int i = 1; i <= 9; i++) {
            int number = i;

            getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_1 + i -1, InputEvent.CTRL_DOWN_MASK), "tab" + i ); // hardest logic so far Studio - 1:43am 12/12/26 
            getRootPane().getActionMap().put("tab" + i, new AbstractAction() {
                public void actionPerformed(java.awt.event.ActionEvent e )  {
                    int index = number == 9 ? tabbedPane.getTabCount() - 1 : number - 1;

                    if(index >= 0 && index < tabbedPane.getTabCount()){   
                        tabbedPane.setSelectedIndex(index);
                        editorLayout.show(editorArea, "editors");
                        tabbedPane.getSelectedComponent().requestFocusInWindow();
                    }
                }
            });
        }

        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_PAGE_DOWN, InputEvent.CTRL_DOWN_MASK), "nextTab");
        getRootPane().getActionMap().put("nextTab", new AbstractAction() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                int count = tabbedPane.getTabCount();
                if(count <2 ) return ;

                int index = (tabbedPane.getSelectedIndex() + 1) % count; 
                tabbedPane.setSelectedIndex(index);
                tabbedPane.getSelectedComponent().requestFocusInWindow();
            }
        });

        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_PAGE_UP, InputEvent.CTRL_DOWN_MASK), "previousTab"); 
        getRootPane().getActionMap().put("previousTab", new AbstractAction() {
            public void actionPerformed(java.awt.event.ActionEvent e) { 
                int count = tabbedPane.getTabCount(); 
                if (count < 2 ) return; 
                int index = (tabbedPane.getSelectedIndex() - 1 + count) % count; 
                tabbedPane.setSelectedIndex(index);
                tabbedPane.getSelectedComponent().requestFocusInWindow();
            }
        });

        // getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK), "toggleLineNumbers");
        // getRootPane().getActionMap().put("toggleLineNumbers", new AbstractAction() {
        //     public void actionPerformed(ActionEvent e) {
        //         lineNumbersItem.doClick();
        //     }
        // });

        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
            KeyStroke.getKeyStroke(KeyEvent.VK_L,
                InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK),
            "toggleLineNumbers"
        );

        getRootPane().getActionMap().put("toggleLineNumbers", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                toggleLineNumbers(!showLineNumbers);
            }
        });

    }

    private void TabHeader(JScrollPane scrollPane, String title) {
        JPanel tabHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        tabHeader.setOpaque(false);
        JLabel tabTitle = new JLabel(title);
        // JButton closeButton = new JButton("X");
        JButton closeButton = new JButton("\u00D7");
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
        Component view = scrollPane.getViewport().getView();

        if (view instanceof Editor) {
            Editor editor = (Editor) view;

            if (Boolean.TRUE.equals(editor.getClientProperty("modified"))) {
                int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Yo save the file, its unsaved or close anyway",
                    "Unsaved Changes",
                    JOptionPane.YES_NO_OPTION
                );

                if (choice != JOptionPane.YES_OPTION) return;
            }
        }

        int index = tabbedPane.indexOfComponent(scrollPane);
        if (index != -1) tabbedPane.removeTabAt(index);

        if (tabbedPane.getTabCount() == 0) {
            editorLayout.show(editorArea, "empty");
        }
    }

    private JScrollPane EditorScrollPane(Editor editor) {
        JPanel editorPanel = new JPanel(new BorderLayout());

        JScrollPane scrollPane = new JScrollPane(editor);
        scrollPane.setBorder(null);
        
        Gutter gutter = new Gutter(editor);
        scrollPane.putClientProperty("lineNumberGutter", gutter);
        scrollPane.setRowHeaderView(showLineNumbers ? gutter : null);

        JPanel statusBar = new JPanel();
        statusBar.setPreferredSize(new Dimension(0, 24));
        statusBar.setBackground(new Color(0, 122, 204));

        editorPanel.add(scrollPane, BorderLayout.CENTER);
        editorPanel.add(statusBar, BorderLayout.SOUTH);

        editorPanel.putClientProperty("editor", editor);
        // editorPanel.putClientProperty("scrollPane", statusBar);
        editorPanel.putClientProperty("scrollPane", scrollPane);

        return scrollPane;
    }

    private void openFile() {
        File file = FileManager.chooseOpenFile(this);
        if (file != null) openFile(file);
    }

    private void openFile(File file) {
        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            JScrollPane scrollPane = (JScrollPane) tabbedPane.getComponentAt(i);
            Component view = scrollPane.getViewport().getView();
            if (!(view instanceof Editor)) continue;
            Editor editor = (Editor) view;

            if (editor.getFile() != null && editor.getFile().getAbsoluteFile().equals(file.getAbsoluteFile())) {
                tabbedPane.setSelectedIndex(i);
                editorLayout.show(editorArea, "editors");
                return;
            }
        }

        Editor editor = new Editor();
        if (!FileManager.load(this, editor, file)) return;
        addEditorTab(editor, file.getName());
    }

    private void closeCurrentTab() {
        Component selected = tabbedPane.getSelectedComponent();
        if(selected instanceof JScrollPane) {
            closeTab((JScrollPane) selected);
        }
    }

    private Editor getCurrentEditor() {
        Component selected = tabbedPane.getSelectedComponent();

        if(!(selected instanceof JScrollPane)) return null;

        Component view = ((JScrollPane) selected).getViewport().getView(); 
        
        if(!(view instanceof Editor)) return null; 

        return (Editor) view;
    }

    private void saveFile() {
        save(false);
    }

    private  void saveAll() {
        for(int i = 0; i < tabbedPane.getTabCount(); i++) {
            JScrollPane scrollPane = (JScrollPane) tabbedPane.getComponentAt(i);
            Editor editor = (Editor) scrollPane.getViewport().getView();

            // if(!Boolean.TRUE.equals(editor.getClientProperty("modified"))) break;
            if(!Boolean.TRUE.equals(editor.getClientProperty("modified"))) continue;
            if (!FileManager.save(this, editor) ) return ;

            editor.putClientProperty("modified", false);
            // editor.putClientProperty("modified", true);

            String title = editor.getFile().getName();
            editor.putClientProperty("tabTitle", title);
            tabbedPane.setTitleAt(i, title);
            TabHeader(scrollPane, title);

        }

        if  (workspace != null  ) updateExplorer();
    }

    private void saveFileAs() {
        save(true);
    }

    private void save(boolean saveAs) {
        Editor editor = getCurrentEditor();
        if (editor == null) return;

        boolean saved = saveAs ? FileManager.saveAs(this, editor) : FileManager.save(this, editor);

        if (!saved) return;
        editor.putClientProperty("modified", false);

        JScrollPane scrollPane = (JScrollPane) SwingUtilities.getAncestorOfClass(JScrollPane.class, editor);
        int index = tabbedPane.indexOfComponent(scrollPane);
        if (index == -1) return;

        String title = editor.getFile().getName();
        editor.putClientProperty("tabTitle", title);
        tabbedPane.setTitleAt(index, title);
        TabHeader(scrollPane, title);
        updateToolbar();

        if (workspace != null) updateExplorer(); 
    }

    private void openFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        workspace = chooser.getSelectedFile();
        if (workspace == null || !workspace.isDirectory()) return;

        folderName.setText(workspace.getName());
        projectTitle.setText(workspace.getName());
        updateToolbar();
        updateExplorer();
    }

    private void updateExplorer() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode(workspace);
        addFiles(root, workspace);
        fileTree.setModel(new DefaultTreeModel(root));
        fileTree.expandRow(0);
    }

    private void createFile() {
        if (workspace == null) return;

        DefaultMutableTreeNode node = (DefaultMutableTreeNode) fileTree.getLastSelectedPathComponent();
        File folder = workspace;

        if (node != null && node.getUserObject() instanceof File) {
            File selected = (File) node.getUserObject();
            folder = selected.isDirectory() ? selected : selected.getParentFile();
        }

        String name = JOptionPane.showInputDialog(this, "File Name:");
        if (name == null || name.trim().isEmpty()) return;

        File file = new File(folder, name.trim());

        try {
            if (!file.getCanonicalFile().getParentFile().equals(folder.getCanonicalFile())) return;
            if (file.exists()) {
                JOptionPane.showMessageDialog(this, "File already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (file.createNewFile()) {
                updateExplorer();
                openFile(file);
            }
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Could not create file:\n" + e.getMessage(), "Create File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void markModified(Editor editor) {
        editor.putClientProperty("modified", true);

        JScrollPane scrollPane = (JScrollPane) SwingUtilities.getAncestorOfClass(JScrollPane.class, editor);
        if (scrollPane == null) return;

        int index = tabbedPane.indexOfComponent(scrollPane);
        if (index == -1) return;

        String title = (String) editor.getClientProperty("tabTitle");
        if (title == null) return;

        JPanel header = (JPanel) tabbedPane.getTabComponentAt(index);
        JLabel label = (JLabel) header.getComponent(0);
        label.setText(title + "*");
    }

    private void ChangeTheme(int theme) { 
        if (theme == 0 ) Themes.Dark();
        if (theme == 1 ) Themes.Pink();
        if (theme == 2 )  Themes.GruvboxLight();

        SwingUtilities.updateComponentTreeUI(this);

        for(int i = 0; i< tabbedPane.getTabCount(); i++ ) {
            Component component = tabbedPane.getComponentAt(i); 
            // Component component = tabbedPane.getTabComponentAt(i); 
            // Component view = ((JScrollPane) component).getViewport(i); 
            Component view = ((JScrollPane) component).getViewport().getView(); 

            if(view instanceof Editor) {
                ((Editor) view).setTheme();;
            }

            if (view instanceof HomePage) {
                ((HomePage) view).setTheme();
            }

            JScrollPane scrollPane = (JScrollPane) component; 
            JViewport rowHeader = scrollPane.getRowHeader();

            if (rowHeader != null && rowHeader.getView() instanceof Gutter) {
                ((Gutter) rowHeader.getView()).setTheme();  // hope to work :, 
            }

        }

        emptyPage.setTheme();
        setExplorerTheme();
        setToolbarTheme();
        setMenuTheme();
        setTabHeaderTheme();
        setEditorScrollTheme();
        repaint(); 
    }

    // private void ChangeTheme(int theme) {
    //     if (theme == 0) Themes.Dark();
    //     if (theme == 1) Themes.Pink();
    //     if (theme == 2) Themes.GruvboxLight();

    //     for (int i = 0; i < tabbedPane.getTabCount(); i++) {
    //         Component component = tabbedPane.getComponentAt(i); 
// possible TabCount ? > Componets and :>: CompostsAt -> Count maybe 
    //         Component view = ((JScrollPane) component).getViewport().getView();

    //         if (view instanceof Editor) {
    //             ((Editor) view).setTheme();
    //         }

    //         if (view instanceof HomePage) {
    //             ((HomePage)view).setTheme();
    //         }

    //         if (component instanceof JScrollPane) {
    //             JScrollPane scrollPane = (JScrollPane) component;
    //             JViewport rowHeader = scrollPane.getRowHeader();

    //             if (rowHeader != null && rowHeader.getView() instanceof Gutter) {
    //                 Gutter gutter = (Gutter) rowHeader.getView();
    //                 gutter.setTheme();
    //             }
    //             emptyPage.setTheme();
    //         }
    //     }

    //     // Teme calls 
    //     setExplorerTheme(); 
    //     setToolbarTheme(); 
    //     setMenuTheme(); 
    //     setTabHeaderTheme(); 
    //     setEditorScrollTheme(); 
    //     SwingUtilities.updateComponentTreeUI(this); 
    //     repaint(); 
    // }
     
    private void setExplorerTheme() {
        explorerPanel.setBackground(Themes.panel);
        explorerPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Themes.border));

        for (Component component : explorerPanel.getComponents()) {
            if (component instanceof JPanel) {
                component.setBackground(Themes.panel);

                for (Component child : ((JPanel) component).getComponents()) {
                    if (child instanceof JLabel) {
                        JLabel label = (JLabel) child;

                        if (label == folderName) {
                            label.setForeground(Themes.foreground);
                        } 
                        else {
                            label.setForeground(Themes.secondary);
                        }
                    }

                    if (child instanceof JPanel) {
                        child.setBackground(Themes.panel);

                        for (Component button : ((JPanel) child).getComponents()) {
                            if (button instanceof JButton) {
                                button.setBackground(Themes.panel);
                                button.setForeground(Themes.foreground);
                                ((JButton) button).setBorder(BorderFactory.createLineBorder(Themes.border));
                            }
                        }
                    }
                }
            }
        }

        fileTree.setBackground(Themes.panel);
        fileTree.setForeground(Themes.foreground);

        JScrollPane treeScroll = (JScrollPane) explorerPanel.getComponent(1);
        treeScroll.setBackground(Themes.panel);
        treeScroll.getViewport().setBackground(Themes.panel);

        fileTree.repaint();
        explorerPanel.repaint();
    }

    private void setMenuTheme() {
        menuBar.setBackground(Themes.panel);
        menuBar.setForeground(Themes.foreground); 

        for( Component component : menuBar.getComponents()) {
            if (component instanceof JMenu){ 
        //         JMenu menu = (JMenu) component; 
        //         menu.setBackground(Themes.panel);
        //         menu.setForeground(Themes.foreground);

        //         for (Component item : menu.getMenuComponents())  {
        //             if(item instanceof JMenuItem) {
        //                 item.setBackground(Themes.panel);
        //                 item.setForeground(Themes.foreground);

        //             }
        //         }

                applyMenuTheme((JMenu) component);
            }
        }

        // MenuBar.r 
        menuBar.repaint();
    }

    private void applyMenuTheme(JMenu menu) {
        menu.setBackground(Themes.panel);
        menu.setForeground(Themes.foreground);

        for(Component item : menu.getMenuComponents()) {
            item.setBackground(Themes.panel);
            item.setForeground(Themes.foreground);

            if(item instanceof JMenu) {
                applyMenuTheme((JMenu) item);
            }
        }
    }

    private void setTabHeaderTheme() {
        for(int i = 0; i < tabbedPane.getTabCount(); i++) {
            Component component = tabbedPane.getTabComponentAt(i); 

            if (!(component instanceof JPanel)) continue; 
            JPanel header = (JPanel) component; 
            boolean selected = tabbedPane.getSelectedIndex() == i ; 
            header.setBackground(selected ? Themes.background : Themes.panel);

            for(Component child : header.getComponents() ) {
                if (child instanceof JLabel) {
                    child.setForeground( selected ?  Themes.foreground : Themes.secondary);
                }

                if(child instanceof JButton ) {
                    JButton button = (JButton) child;
                    button.setForeground(Themes.secondary);
                    button.setBackground(selected ? Themes.background : Themes.panel);
                }
            }
        }

        tabbedPane.repaint();
    }

    private void setEditorScrollTheme() {
        for ( int i = 0; i < tabbedPane.getTabCount(); i++) {
            Component component = tabbedPane.getComponentAt(i); 

            if(!(component instanceof JScrollPane)) continue; 

            JScrollPane scrollPane = (JScrollPane) component;
            scrollPane.setBackground(Themes.panel);
            scrollPane.getViewport().setBackground(Themes.background);
            scrollPane.getVerticalScrollBar().setBackground(Themes.panel); 
            scrollPane.getHorizontalScrollBar().setBackground(Themes.panel);

            JViewport rowHeader = scrollPane.getRowHeader(); 

            if(rowHeader != null ) {
                rowHeader.setBackground(Themes.panel);
            }

        }
    }

    private void closeStudio () {
        int choice = JOptionPane.showConfirmDialog(this, "Sure to exit YSH Studio?", "Exit YSH Studio", JOptionPane.YES_NO_CANCEL_OPTION);

        if (  choice == JOptionPane.YES_OPTION) System.exit(0);
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}

import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;

public class MainFrame extends JFrame {

    JTextPane editor;
    JTextPane nums;

    public MainFrame() {
        setTitle("YSH Studio");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        editor = new JTextPane();
        editor.setFont(new Font("Monospaced", Font.PLAIN, 16));
        editor.setMargin(new Insets(12, 12, 12, 12));
        editor.setCaretColor(Color.BLACK);
        editor.setBackground(Color.WHITE);
        editor.setForeground(Color.BLACK);

        nums = new JTextPane();
        nums.setFont(editor.getFont());
        nums.setMargin(new Insets(12, 8, 12, 8));
        nums.setEditable(false);
        nums.setFocusable(false);
        nums.setBackground(new Color(245, 245, 245));
        nums.setForeground(Color.GRAY);
        nums.setBorder(null);

        JScrollPane scroll = new JScrollPane(editor);
        scroll.setBorder(null);
        scroll.setRowHeaderView(nums);

        editor.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updateNums();
            }

            public void removeUpdate(DocumentEvent e) {
                updateNums();
            }

            public void changedUpdate(DocumentEvent e) {
                updateNums();
            }
        });

        updateNums();

        add(scroll, BorderLayout.CENTER);

        setVisible(true);
        editor.requestFocusInWindow();
    }

    void updateNums() {
        int count = editor.getDocument()
                .getDefaultRootElement().getElementCount();

        StringBuilder text = new StringBuilder();

        for (int i = 1; i <= count; i++) {
            text.append(i);

            if (i < count) {
                text.append("\n");
            }
        }

        nums.setText(text.toString());

        int width = nums.getFontMetrics(nums.getFont()).stringWidth(String.valueOf(count)) + 24;

        nums.setPreferredSize(new Dimension( width, editor.getPreferredSize().height ));
        nums.revalidate();
        nums.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}

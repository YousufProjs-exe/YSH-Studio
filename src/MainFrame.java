import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;

public class MainFrame extends JFrame {

    JTextPane editor;

    public MainFrame() {
        setTitle("YSH Studio");
        setSize(1450, 900);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        editor = new JTextPane();
        editor.setFont(new Font("Monospaced", Font.PLAIN, 16));
        editor.setMargin(new Insets(12, 12, 12, 12));
        editor.setCaretColor(Color.BLACK);
        editor.setBackground(Color.WHITE);
        editor.setForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(editor);
        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
        editor.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
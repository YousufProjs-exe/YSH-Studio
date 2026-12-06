
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    Editor editor;

    public MainFrame() {
        setTitle("YSH Studio");
        setSize(1100, 700);
        setMinimumSize(new Dimension(800, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        editor = new Editor();

        JScrollPane scrollPane = new JScrollPane(editor);
        scrollPane.setBorder(null);
        scrollPane.setRowHeaderView(new LineNumberView(editor));
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
        editor.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}

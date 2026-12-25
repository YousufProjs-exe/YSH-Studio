import javax.swing.*;
import java.awt.*;

public class YSHTerminal extends JPanel {

    private JTextArea output;

    public YSHTerminal() {
        setLayout(new BorderLayout());
        setBackground(Themes.background);

        output = new JTextArea();
        output.setEditable(false);
        output.setBackground(Themes.background);
        output.setForeground(Themes.foreground);
        output.setCaretColor(Themes.foreground);
        output.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JScrollPane scrollPane = new JScrollPane(output);
        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);
    }
    
}

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;

public class YSHTerminal extends JPanel {

    // private JTextArea output;
    private JTextArea terminal;
    private int promptPosition;

    public YSHTerminal() {
        setLayout(new BorderLayout());
        setBackground(Themes.background);

        terminal = new JTextArea();
        terminal.setFont(new Font("Monospaced", Font.PLAIN, 13));
        terminal.setEditable(false);
        terminal.setBackground(Themes.background);
        terminal.setForeground(Themes.foreground);
        terminal.setCaretColor(Themes.foreground);
        terminal.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        terminal.setLineWrap(true);

        add(new JScrollPane(terminal), BorderLayout.CENTER);
        printPrompt();
    }

    private void printPrompt() {
        terminal.append("ysh/> ");
        promptPosition = terminal.getDocument().getLength();
        terminal.setCaretPosition(promptPosition);
    }
    
}

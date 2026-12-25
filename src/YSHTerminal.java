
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
        ((AbstractDocument) terminal.getDocument()).setDocumentFilter(new TerminalFilter());

        terminal.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    e.consume();
                    terminal.append("\n");

                    String command = terminal.getText().substring(promptPosition).trim();
                }
            }
        });

        add(new JScrollPane(terminal), BorderLayout.CENTER);
        printPrompt();
    }

    private void printPrompt() {
        terminal.append("ysh/> ");
        promptPosition = terminal.getDocument().getLength();
        terminal.setCaretPosition(promptPosition);
    }

    private class TerminalFilter extends DocumentFilter {
    
        @Override
        public void insertString(FilterBypass fb, int offset, String text, AttributeSet attr) throws BadLocationException {
            if (offset >= promptPosition) {
                super.insertString(fb, offset, text, attr);
            }
        }

        @Override
        public void remove(FilterBypass fb, int offset, int length) throws BadLocationException {
            if (offset >= promptPosition) {
                super.remove(fb, offset, length);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            if (offset >= promptPosition) {
                super.replace(fb, offset, length, text, attrs);
            }
        }

    }
    
}

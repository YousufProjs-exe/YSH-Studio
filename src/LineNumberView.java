import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;

public class LineNumberView extends JTextArea {
    private final JTextArea editor;

    public LineNumberView(JTextArea editor) {
        this.editor = editor;

        setEditable(false);
        setFocusable(false);
        setHighlighter(null);
        setFont(editor.getFont());
        setBackground(new Color(245, 245, 245));
        setForeground(new Color(130, 130, 130));
        setMargin(editor.getMargin());
        setBorder(null);
        setLineWrap(false);
        setWrapStyleWord(false);
        setTabSize(editor.getTabSize());

        updateNumbers();

        editor.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateNumbers(); }
            public void removeUpdate(DocumentEvent e) { updateNumbers(); }
            public void changedUpdate(DocumentEvent e) { updateNumbers(); }
        });
    }

    private void updateNumbers() {
        int count = editor.getLineCount();
        int digits = Math.max(2, String.valueOf(count).length());
        StringBuilder numbers = new StringBuilder();

        for (int i = 1; i <= count; i++) {
            if (i > 1) numbers.append('\n');
            numbers.append(String.format("%" + digits + "d", i));
        }

        setText(numbers.toString());
        setCaretPosition(0);

        FontMetrics fm = getFontMetrics(getFont());
        int width = fm.charWidth('0') * (digits + 2)
                  + getMargin().left + getMargin().right;

        setPreferredSize(new Dimension(
            width, editor.getPreferredSize().height
        ));

        revalidate();
        repaint();
    }
}

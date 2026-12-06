
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.geom.*;

public class LineNumberView extends JComponent {

    JTextArea editor;

    public LineNumberView(JTextArea editor) {
        this.editor = editor;

        setFont(editor.getFont());
        setBackground(new Color(245, 245, 245));
        setForeground(new Color(130, 130, 130));
        setOpaque(true);

        editor.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updateWidth();
            }

            public void removeUpdate(DocumentEvent e) {
                updateWidth();
            }

            public void changedUpdate(DocumentEvent e) {
                updateWidth();
            }
        });

        updateWidth();
    }

    private void updateWidth() {
        int lines = editor.getLineCount();
        int digits = String.valueOf(lines).length();

        FontMetrics fm = editor.getFontMetrics(editor.getFont());
        int width = fm.charWidth('0') * (digits + 2) + 12;

        setPreferredSize(new Dimension(width, 0));
        revalidate();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setFont(editor.getFont());
        g2.setColor(getForeground());

        FontMetrics fm = g2.getFontMetrics();
        Element root = editor.getDocument().getDefaultRootElement();
        Rectangle visible = editor.getVisibleRect();
        int firstLine = editor.viewToModel2D(new Point(0, visible.y));
        int lastLine = editor.viewToModel2D(new Point(0, visible.y + visible.height));

        firstLine = root.getElementIndex(firstLine);
        lastLine = root.getElementIndex(lastLine);

        for (int i = firstLine; i <= lastLine; i++) {
            Element line = root.getElement(i);

            try {
                Rectangle2D position = editor.modelToView2D(line.getStartOffset());

                if (position != null) {
                    String number = String.valueOf(i + 1);
                    int x = getWidth() - fm.stringWidth(number) - 8;
                    int y = (int) position.getY() + fm.getAscent();

                    g2.drawString(number, x, y);
                }
            } catch (BadLocationException e) {
                e.printStackTrace();
            }
        }

        g2.dispose();
    }
}

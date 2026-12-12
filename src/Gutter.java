
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.geom.*;

public class Gutter extends JComponent {

    Editor editor;

    public Gutter(Editor editor) {
        this.editor = editor;

        setOpaque(true);
        setTheme();

        editor.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                update();
            }

            public void removeUpdate(DocumentEvent e) {
                update();
            }

            public void changedUpdate(DocumentEvent e) {
                update();
            }
        });

        update();
    }

    public void setTheme() {
        setBackground(Themes.panel);
        setForeground(Themes.secondary);
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Themes.border));
        repaint();
    }

    private void update() {
        int lines = editor.getLineCount();
        int digits = String.valueOf(lines).length();
        FontMetrics fm = editor.getFontMetrics(editor.getFont());
        int width = fm.charWidth('0') * (digits + 2) + 12;
        int height = Math.max(editor.getPreferredSize().height, editor.getInsets().top + editor.getInsets().bottom + lines * fm.getHeight());

        setPreferredSize(new Dimension(width, height));
        revalidate();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(getBackground());
        g.fillRect(0, 0, getWidth(), getHeight());

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setFont(editor.getFont());
        g2.setColor(getForeground());

        FontMetrics fm = g2.getFontMetrics();
        Element root = editor.getDocument().getDefaultRootElement();
        Rectangle visible = editor.getVisibleRect();

        int firstLine = root.getElementIndex(editor.viewToModel2D(new Point(0, visible.y)));
        int lastLine = root.getElementIndex(editor.viewToModel2D(new Point(0, visible.y + visible.height)));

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
            }
            catch (BadLocationException e) {
                e.printStackTrace();
            }
        }

        g2.dispose();
    }
}

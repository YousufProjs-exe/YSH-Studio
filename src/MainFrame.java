
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;

public class MainFrame extends JFrame {

    JTextPane editor;

    public MainFrame() {
        setTitle("YSH Studio");
        // setSize(1450, 900);
        setSize(1000, 650);
        // setMinimumSize(new Dimension(1000, 650));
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
        scrollPane.setRowHeaderView(new LineNumberView(editor));

        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
        editor.requestFocusInWindow();
    }

    class LineNumberView extends JComponent {

        JTextPane editor;

        LineNumberView(JTextPane editor) {
            this.editor = editor;

            setFont(editor.getFont());
            setForeground(Color.GRAY);
            setBackground(new Color(245, 245, 245));
            setOpaque(true);

            editor.getDocument().addDocumentListener(new DocumentListener() { 
                public void insertUpdate(DocumentEvent e) {
                    updateNumbers();
                }

                public void removeUpdate(DocumentEvent e) {
                    updateNumbers();
                }

                public void changedUpdate(DocumentEvent e) {
                    updateNumbers();
                }
            });
        }

        void updateNumbers() {
            revalidate();
            repaint();
        }

        @Override
        public Dimension getPreferredSize() { 
            int lines = editor.getDocument().getDefaultRootElement().getElementCount();

            int digits = String.valueOf(lines).length();
            int width = getFontMetrics(getFont()).charWidth('0') * digits + 20;

            return new Dimension(width, editor.getPreferredSize().height);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
        
            Element root = editor.getDocument().getDefaultRootElement();
        
            g.setColor(getForeground());
            g.setFont(editor.getFont());
        
            FontMetrics metrics = g.getFontMetrics();
        
            for (int i = 0; i < root.getElementCount(); i++) {
                Element line = root.getElement(i);
            
                try {
                    Rectangle2D position = editor.modelToView2D(line.getStartOffset());
                
                    if (position == null) {
                        continue;
                    }
                
                    Point point = SwingUtilities.convertPoint(editor, 0, (int) position.getY(), this );
                
                    String number = String.valueOf(i + 1);
                
                    int x = getWidth() - metrics.stringWidth(number) - 10;
                    int y = point.y + metrics.getAscent();
                
                    g.drawString(number, x, y);
                
                } catch (BadLocationException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}

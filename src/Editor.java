import javax.swing.*;
import java.awt.*;

public class Editor extends JTextArea {

    public Editor() {
        setFont(new Font("Monospaced", Font.PLAIN, 16));
        setBackground(Color.WHITE);
        setForeground(Color.BLACK);
        setCaretColor(Color.BLACK);
        setSelectionColor(new Color(180, 210, 255));
        setSelectedTextColor(Color.BLACK);

        setMargin(new Insets(12, 12, 12, 12));
        setTabSize(4);
        setLineWrap(false);
        setWrapStyleWord(false);
    }
}
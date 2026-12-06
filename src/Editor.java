
import javax.swing.*;
import java.awt.*;

public class Editor extends JTextArea {

    public Editor() {
        setFont(new Font("Monospaced", Font.PLAIN, 16));
        setBackground(new Color(255, 255, 255));
        setForeground(new Color(35, 35, 35));
        setCaretColor(Color.BLACK);

        setSelectionColor(new Color(190, 215, 255));
        setSelectedTextColor(Color.BLACK);

        setMargin(new Insets(12, 12, 12, 12));
        setTabSize(4);
        setLineWrap(false);
        setWrapStyleWord(false);
    }
}

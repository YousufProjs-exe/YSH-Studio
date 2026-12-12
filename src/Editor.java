import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Editor extends JTextArea {
    private File file;

    public Editor() {
        // setFont(new Font("Monospaced", Font.PLAIN, 16));
        // setFont(new Font("Cascadia Code", Font.PLAIN, 14));
        setFont(new Font("Menlo", Font.PLAIN, 14));
        setBackground(new Color(30, 30, 30));
        setForeground(new Color(212, 212, 212));
        setCaretColor(new Color(174, 174, 174));
        setSelectionColor(new Color(38, 79, 120));
        setSelectedTextColor(Color.WHITE);
        setMargin(new Insets(12, 12, 12, 12));
        setTabSize(4);
        setLineWrap(false);
        setWrapStyleWord(false);
    }

    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
    }
}

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Editor extends JTextArea {
    private File file;

    public Editor() {
        // setFont(new Font("Monospaced", Font.PLAIN, 16));
        // setFont(new Font("Cascadia Code", Font.PLAIN, 14));
        setFont(new Font("Menlo", Font.PLAIN, 14));
        setMargin(new Insets(12, 12, 12, 12));
        setTabSize(4);
        setLineWrap(false);
        setWrapStyleWord(false);
        setTheme();
    }

    public void setTheme() {
        setBackground(Themes.background);
        setForeground(Themes.foreground);
        setCaretColor(Themes.secondary);
        setSelectionColor(Themes.selection);
        setSelectedTextColor(Themes.foreground);
        repaint();
    }

    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
    }
}

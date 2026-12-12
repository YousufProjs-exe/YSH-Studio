
import javax.swing.*;
import java.awt.*;

public class Themes {

    public static void Dark() {
        Color background = new Color(30, 30, 30);
        Color panel = new Color(37, 37, 38);
        Color foreground = new Color(212, 212, 212);
        Color border = new Color(62, 62, 66);

        UIManager.put("Panel.background", background);
        UIManager.put("Label.foreground", foreground);
        UIManager.put("Button.background", panel);
        UIManager.put("Button.foreground", foreground);
        UIManager.put("Button.border", BorderFactory.createLineBorder(border));
        UIManager.put("MenuBar.background", panel);
        UIManager.put("MenuBar.foreground", foreground);
        UIManager.put("Menu.background", panel);
        UIManager.put("Menu.foreground", foreground);
        UIManager.put("MenuItem.background", panel);
        UIManager.put("MenuItem.foreground", foreground);
        UIManager.put("TabbedPane.background", background);
        UIManager.put("TabbedPane.foreground", foreground);
        UIManager.put("TabbedPane.selected", panel);
        UIManager.put("Tree.background", panel);
        UIManager.put("Tree.foreground", foreground);
        UIManager.put("Tree.selectionBackground", new Color(55, 55, 61));
        UIManager.put("Tree.selectionForeground", foreground);
        UIManager.put("ScrollPane.background", background);
        UIManager.put("Viewport.background", background);
    }
}

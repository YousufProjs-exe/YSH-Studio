
import javax.swing.*;
import java.awt.*;

public class Themes {
    public static Color background = new Color(30, 30, 30);
    public static Color panel = new Color(37, 37, 38);
    public static Color foreground = new Color(212, 212, 212);
    public static Color secondary = new Color(133, 133, 133);
    public static Color border = new Color(62, 62, 66);
    public static Color accent = new Color(0, 122, 204);
    public static Color selection = new Color(55, 55, 61 );

    public static void Dark() {
        background = new Color(30, 30, 30);
        panel = new Color(37,37, 38);
        foreground = new Color(212, 212, 212);
        secondary = new Color(133, 133, 133);
        border = new Color(62, 62, 66); 
        accent = new Color(0, 122, 204);
        selection = new Color(55, 55, 61);

        Apply();
    }

    public static void Pink (){
        background = new Color(35, 25, 32);
        panel = new Color(48, 34, 44);
        foreground = new Color(245, 220, 235);
        secondary = new Color(180, 145, 165);
        border = new Color(85, 57, 75);
        accent = new Color(235, 105, 170);
        selection = new Color(90, 50, 75);

        Apply();
    }
    
    public static void GruvboxLight() {
        background = new Color(251, 241, 199);
        panel = new Color(235, 219, 178);
        foreground = new Color(60, 56, 54);
        secondary = new Color(124, 111, 100);
        border = new Color(213, 196, 161);
        accent = new Color(69, 133, 136);
        selection = new Color(213, 196, 161);
    
        Apply();
    }    

    public static void Apply() {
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
        UIManager.put("Tree.selectionBackground", selection);
        UIManager.put("Tree.selectionForeground", foreground);
        UIManager.put("ScrollPane.background", background);
        UIManager.put("Viewport.background", background);
        UIManager.put("TextArea.background", background);
        UIManager.put("TextArea.foreground", foreground);
        UIManager.put("TextField.background", panel);
        UIManager.put("TextField.foreground", foreground);
        UIManager.put("OptionPane.background", panel);
        UIManager.put("OptionPane.messageForeground", foreground);
        UIManager.put("Separator.foreground", border);
    }
}

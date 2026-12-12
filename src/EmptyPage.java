
import javax.swing.*;
import java.awt.*;

public class EmptyPage extends JPanel{ 

    public EmptyPage(Runnable newFile, Runnable openFile, Runnable openFolder) { 
        setLayout(new GridBagLayout());
        setBackground(new Color(18, 18, 18));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        JLabel logo = new JLabel("YSH Studio"); 
        logo.setFont(new Font("Menlo", Font.BOLD, 140));
        logo.setForeground(new Color(212, 212, 212));
        setBackground(new Color(30, 30, 30) );
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("with YSH & Qery");
        subtitle.setFont(new Font("Monospace", Font.PLAIN, 16));
        subtitle.setForeground(new Color(110, 110,110 ));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel actions = new JPanel();
        actions.setLayout(new BoxLayout(actions, BoxLayout.Y_AXIS));
        actions.setOpaque(false);
 
        addAction(actions, "New File", "Ctrl + N", newFile);
        addAction(actions, "Open File", "Ctrl + O", openFile);
        addAction(actions, "Open Folder", "Ctrl + K  Ctrl + O", openFolder);

        content.add(logo);
        content.add(Box.createVerticalStrut(5));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(45));
        content.add(actions);

        add(content);
        setTheme();
    }

    private void addAction(JPanel panel, String name, String shortcut, Runnable action) {
        JPanel row = new JPanel(new BorderLayout(25, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(350, 30));

        JButton button = new JButton(name); 
        button.setFont(new Font("Menlo", Font.PLAIN, 13));
        button.setForeground(new Color(190, 190, 190));
        button.setBackground(new Color(18, 18, 18));
        button.setBorderPainted(false);
        // button.setCursor(getCursor());
        button.setContentAreaFilled(false);
        // button.setVerticalAlignment(SwingConstants.RIGHT);
        button.setHorizontalAlignment(SwingConstants.LEFT); 
        button.addActionListener(e -> action.run());

        JLabel shortcutLabel = new JLabel(shortcut);
        shortcutLabel.setFont(new Font("Menlo", Font.PLAIN, 11));
        shortcutLabel.setForeground(new Color(110, 110, 110));

        row.add(button, BorderLayout.CENTER);
        row.add(shortcutLabel, BorderLayout.EAST);

        panel.add(row);
        panel.add(Box.createVerticalStrut(10));
    }

    public void setTheme() {
        setBackground(Themes.background);

        for (Component component : getComponents()) {
            applyTheme(component);
        }

        repaint();
    }

    private void applyTheme(Component component) {
        if (component instanceof JLabel) {
            JLabel label = (JLabel) component;

            if (label.getFont().getSize() <= 11) {
                label.setForeground(Themes.secondary);
            } 
            else if (label.getFont().getSize() == 140) {
                label.setForeground(Themes.foreground);
            } 
            else {
                label.setForeground(Themes.secondary);
            }
        }

        if (component instanceof JButton) {
            component.setForeground(Themes.foreground);
        }

        if (component instanceof Container) {
            for (Component child : ((Container) component).getComponents()) {
                applyTheme(child);
            }
        }
    }
}

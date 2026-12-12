import javax.swing.*;
import java.awt.*;

public class HomePage extends JPanel{
    public HomePage(Runnable newFIle, Runnable openFile, Runnable openFolder) {
        setLayout(new GridBagLayout());
        setBackground(new Color(30, 30, 30));

        // title.setForeground(new Color(212, 212, 212));

        JPanel content = new JPanel(new BorderLayout(0, 35));
        content.setOpaque(false);
        // content.setPreferredSize(getPreferredSize());
        content.setPreferredSize(new Dimension(600, 300));

        JLabel title = new JLabel("YSH Studio");
        title.setFont(new Font("Menlo", Font.BOLD, 36));
        
        JLabel subtitle = new JLabel("Yo! try building something on YSH Studio");
        subtitle.setFont(new Font("Menlo", Font.PLAIN, 14));

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(Box.createVerticalStrut(8));
        heading.add(subtitle);

        JPanel sections = new JPanel(new GridLayout(1, 2, 60, 0));
        sections.setOpaque(false);

        JPanel start = new JPanel();
        start.setLayout(new BoxLayout(start, BoxLayout.Y_AXIS));
        start.setOpaque(false);

        JLabel startTitle = new JLabel("Maybe Start today");
        startTitle.setFont(new Font("Menlo", Font.BOLD, 17));

        JButton newButton = new JButton("New File");
        JButton openButton = new JButton("Open File");
        JButton folderButton = new JButton("Open Folder");

        newButton.addActionListener(e -> newFIle.run());
        openButton.addActionListener(e -> openFile.run());
        folderButton.addActionListener(e -> openFolder.run());

        start.add(startTitle);
        start.add(Box.createVerticalStrut(15));
        start.add(newButton);
        start.add(Box.createVerticalStrut(8));
        start.add(openButton);
        start.add(Box.createVerticalStrut(8));
        start.add(folderButton);

        JPanel recent = new JPanel();
        recent.setLayout(new BoxLayout(recent, BoxLayout.Y_AXIS));
        recent.setOpaque(false);  

        JLabel recentTitle = new JLabel("Recent");
        recentTitle.setFont(new Font("Menlo", Font.BOLD, 17));

        JLabel recentText = new JLabel("No recent project, work on something new today!");
        recentText.setFont(new Font("Menlo", Font.PLAIN, 13));

        recent.add(recentTitle);
        recent.add(Box.createVerticalStrut(15));
        recent.add(recentText);

        sections.add(start);
        sections.add(recent);

        content.add(heading, BorderLayout.NORTH);
        content.add(sections, BorderLayout.CENTER);

        add(content);
        setTheme();
    }

    public void setTheme() {
        setBackground(Themes.background);

        for( Component component : getComponents()) {
            applyTheme(component);
        }

        repaint();
    }

    public void applyTheme(Component component) {
        if (component instanceof JLabel) {
            component.setForeground(Themes.foreground);
        }

        if (component instanceof JButton) {
            component.setBackground(Themes.panel);
            component.setForeground(Themes.foreground);
            ((JButton) component).setBorder(BorderFactory.createLineBorder(Themes.border));
        }

        if( component instanceof Container) {
            for(Component child : ((Container) component).getComponents()) {
                applyTheme(child);
            }
        }
    }
}
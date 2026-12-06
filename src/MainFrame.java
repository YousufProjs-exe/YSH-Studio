import javax.swing.JFrame;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("YSH Studio");
        setSize(1450, 900);
        setMinimumSize(new java.awt.Dimension(1000, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}
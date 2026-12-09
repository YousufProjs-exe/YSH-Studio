import javax.swing.*;
import java.awt.Component;
import java.io.File;
import java.nio.file.Files;

public class FileManager {
    public static File chooseOpenFile(Component parent) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(parent) != JFileChooser.APPROVE_OPTION) return null;
        // if (chooser.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION) return;
        return chooser.getSelectedFile();
    }

    public static boolean load(Component parent, Editor editor, File file){ 
        if (file == null || !file.isFile()) return false;

        try {
            editor.setText(Files.readString(file.toPath()));
            editor.setCaretPosition(0);
            editor.setFile(file);
            // return 
            return true;
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Could not open file:\n" + e.getMessage(), "Open File Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public static boolean save(Component parent, Editor editor) {
        File file = editor.getFile();
        return file == null ? saveAs(parent, editor) : write(parent, editor, file);
    }

    public static boolean saveAs(Component parent, Editor editor) {
        JFileChooser chooser = new JFileChooser();
        if (editor.getFile() != null) chooser.setSelectedFile(editor.getFile());
        if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) return false;

        File file = chooser.getSelectedFile();

        if (file.exists()) {
            int choice = JOptionPane.showConfirmDialog(parent, "File already exists. Replace it?", "Confirm Save", JOptionPane.YES_NO_OPTION);
            if (choice != JOptionPane.YES_OPTION) return false;
        }

        return write(parent, editor, file);
    }

    private static boolean write(Component parent, Editor editor, File file) {
        try {
            Files.writeString(file.toPath(), editor.getText());
            editor.setFile(file);
            return true;
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Could not save file:\n" + e.getMessage(), "Save File Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
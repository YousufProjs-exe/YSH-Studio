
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

        getInputMap().put(KeyStroke.getKeyStroke("ENTER"), "autoIndent"); 
        getActionMap().put("autoIndent", new AbstractAction() {
            public void actionPerformed(java.awt.event.ActionEvent e) { 
                String text = getText(); 
                int caret = getCaretPosition();

                int Linestart = (caret == 0 ? -1 : text.lastIndexOf('\n', caret -1)) +1;
                int index = Linestart; 

                while (index < text.length()  ) { 
                    char ch = text.charAt(index); 
                    if( ch != ' ' && ch != '\t') break; 
                    index++; 
                    
                }

                String indentation = text.substring(Linestart, index);  
                if( getSelectionStart() == getSelectionEnd() && caret > 0 && caret < text.length() && text.charAt(caret - 1 ) == '{' && text.charAt(caret) == '}'  ) { 
                    String innerIndent = indentation + "    "; 
                    String insertion = '\n' + innerIndent + "\n" + indentation ; 
                    replaceSelection(insertion);
                    setCaretPosition(caret + 1 + innerIndent.length()); 

                }
                 else{  
                    replaceSelection('\n' + indentation); 

                 }
            }
        }); 

        getInputMap().put(KeyStroke.getKeyStroke('{'), "openBrace");
        getActionMap().put("openBrace", new AbstractAction() {
            public void actionPerformed(java.awt.event.ActionEvent e ){ 
                int start = getSelectionStart(); 

                replaceSelection("{}"); 
                setCaretPosition(start + 1 );
            }
        }); 

        getInputMap().put(KeyStroke.getKeyStroke("}"), "closeBrace");
        getActionMap().put("closeBrace", new AbstractAction() {
            public void actionPerformed(java.awt.event.ActionEvent e ) { 
                int caret = getCaretPosition();

                if(caret < getDocument().getLength() && getText().charAt(caret) == '}') { 
                    setCaretPosition(caret + 1);
                }
                else { 
                    replaceSelection("}");
                }
            }
        });
        
        // addKeyListener(new java.awt.event.KeyAdapter() {
        //     public void KeyTyped(java.awt.event.KeyEvent e) { 
        //         char ch = e.getKeyChar(); 
        //         //  if ( ch equals('{') ) {      ch != string actually 
        //         if ( ch == '{') { 
        //            int start = getSelectionStart(); 
        //            replaceSelection("{}"); 
        //            setCaretPosition(start + 1);
        //            e.consume();
        //         }
        //         else if ( ch == '}' && getCaretPosition() < getDocument().getLength() && getText().charAt(getCaretPosition()) == '}') {
        //             setCaretPosition(getCaretPosition() + 1 );
        //             e.consume();
        //         }
        //     }
        // });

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

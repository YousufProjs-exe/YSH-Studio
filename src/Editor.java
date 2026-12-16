
import javax.sound.sampled.Line;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Editor extends JTextArea {
    private File file;
    private static int indentSize = 4;

    public Editor() {
        // setFont(new Font("Monospaced", Font.PLAIN, 16));
        // setFont(new Font("Cascadia Code", Font.PLAIN, 14));
        setFont(new Font("Menlo", Font.PLAIN, 14));
        setMargin(new Insets(12, 12, 12, 12));
        setTabSize(indentSize);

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
                // if( getSelectionStart() == getSelectionEnd() && caret > 0 && caret < text.length() && text.charAt(caret - 1 ) == '{' && text.charAt(caret) == '}'  ) { 
                char before = caret > 0 ? text.charAt(caret - 1) : '\0';
                char after = caret < text.length() ? text.charAt(caret) : '\0';

                boolean betweenPair =
                        (before == '{' && after == '}') ||
                        (before == '[' && after == ']') ||
                        (before == '(' && after == ')') ||
                        (before == '<' && after == '>') ||
                        (before == '"' && after == '"') ||
                        (before == '\'' && after == '\'') ||
                        (before == '`' && after == '`');
                        
                if( getSelectionStart() == getSelectionEnd() && betweenPair)
                {
                    // String innerIndent = indentation + "    "; 
                    // String innerIndent = indentation + " ".repeat(size);
                    String innerIndent = indentation + " ".repeat(indentSize);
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
        
        addPair('(', ')');
        addPair('[', ']');
        addPair('"', '"');
        addPair('\'', '\'');
        addPair('`', '`');
        addPair('<', '>');
        addPair('{', '}');

        setFocusTraversalKeysEnabled(false);
        getInputMap().put(KeyStroke.getKeyStroke("TAB"), "indent");
        getActionMap().put("indent", new AbstractAction() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
        //         replaceSelection("    ");
                changeIndent(true);
            }
        });

        getInputMap().put(KeyStroke.getKeyStroke("shift TAB"), "unindent");
        getActionMap().put("unindent", new AbstractAction() {
            public void actionPerformed(java.awt.event.ActionEvent e) { 
        //         int caret = getCaretPosition(); 
        //         String text = getText();
        //         int Linestart = text.lastIndexOf('\n', caret - 1) + 1; 
        //         int spaces = 0; 

        //         while (spaces < 4 && Linestart + spaces < text.length() && text.charAt(Linestart + spaces) == ' ') {
        //             spaces++; 
        //         }

        //         if(spaces > 0 ) { 
        //             select(Linestart, Linestart + spaces);
        //             replaceSelection("");
        //         }
                changeIndent(false);
            }
        });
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

    public static int getIndentSize() { 
        return indentSize;
    }

    public static void setIndentSize(int size) { 
        if ( size < 1 || size > 8) return ; 
        indentSize = size;
    }

    private void refreshindentSize() { 
        setTabSize(indentSize);
    }

    private void changeIndent(boolean indent) { 
        int start = getSelectionStart(); 
        int end = getSelectionEnd();
        String text = getText();

        if(start == end) {
            int Linestart = text.lastIndexOf('\n', start - 1) + 1; 

            if ( indent ) { 
                // replaceSelection("    ");
                replaceSelection(" ".repeat(indentSize));

            }
            else 
            {
                int spaces = 0; 
                while(spaces < indentSize && Linestart + spaces < text.length() && text.charAt(Linestart + spaces) == ' ') { 
                    // for i = 4 
                    spaces++; 
                }

                if ( spaces > 0 ){
                    select(Linestart, Linestart + spaces);
                    replaceSelection("");
                }
            }

            return ;
        }

        int firstLine = text.lastIndexOf('\n', start - 1)+ 1 ; 
        int lastLine = text.lastIndexOf('\n', end -1 ) + 1;
        int totalChanges = 0;

        for ( int i = lastLine; i >= firstLine; ) { 
            if ( indent) {
                replaceRange("".repeat(indentSize), i, i);
                totalChanges += indentSize; 

            }
            else { 
                int spaces = 0; 

                while (spaces < indentSize && i + spaces < text.length() && text.charAt(i + spaces) == ' ') { 
                    spaces++;
                }

                if(spaces > 0) { 
                    replaceRange("", i, i + spaces);
                    totalChanges -= spaces;
                }
            }

            if (i == firstLine) break;
            i = text.lastIndexOf('\n', i - 2) + 1;
        }

        select(firstLine + (indent ? indentSize : 0), end + totalChanges);
    }

    private void addPair(char open, char close) { 
        String openAction = "open-" + (int) open; 
        String closeAction = "close-" + (int) close; 

        getInputMap().put(KeyStroke.getKeyStroke(open), openAction); 
        getActionMap().put(openAction, new AbstractAction() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                int start = getSelectionStart(); 
                int end = getSelectionEnd();
                String selected = getSelectedText(); 

                if(open == close && start == end && start < getDocument().getLength() && getText().charAt(start) == close) { 
                    setCaretPosition(start + 1);
                    return ; 
                }

                if (selected != null ) { 
                    replaceSelection(open + selected + close);
                    setCaretPosition(start + selected.length() + 2 );

                }

                else { 
                    replaceSelection("" + open + close);
                    setCaretPosition(start + 1);
                }
            }
        });

        if ( open != close) { 
            getInputMap().put(KeyStroke.getKeyStroke(close), closeAction); 
            getActionMap().put(closeAction, new AbstractAction() {
                public void actionPerformed(java.awt.event.ActionEvent e) { 
                    int caret = getCaretPosition(); 

                    if( getSelectionStart() == getSelectionEnd() && caret < getDocument().getLength() && getText().charAt(caret) == close ) { 
                        setCaretPosition(caret + 1);

                    }
                    else 
                    { 
                        replaceSelection("" + close);
                    }
                }
            });
        }
    }
}

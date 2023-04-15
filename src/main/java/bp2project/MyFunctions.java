package bp2project;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MyFunctions {
    void acceptOnlyLetter(JTextField textField) {
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                char c = e.getKeyChar();

                if (Character.isDigit(c)) {
                    e.consume();
                }
            }
        });
    }

    void acceptOnlyDigit(JTextField textField) {
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && !(c == '.')) {
                    e.consume();
                }
            }
        });
    }

    boolean isEmailValid(String email) {
        return email != null && email.matches("^(.+)@(.+)$");
    }
}

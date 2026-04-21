package ui;

import javax.swing.*;
import service.AuthService;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Login");
        setSize(300,250);
        setLayout(null);

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();

        JButton login = new JButton("Login");
        JButton register = new JButton("Register");

        add(new JLabel("Username")).setBounds(30,40,100,25);
        user.setBounds(120,40,130,25);

        add(new JLabel("Password")).setBounds(30,80,100,25);
        pass.setBounds(120,80,130,25);

        login.setBounds(50,130,80,30);
        register.setBounds(150,130,100,30);

        add(user); add(pass); add(login); add(register);

        login.addActionListener(e -> {
            if (AuthService.login(user.getText(), new String(pass.getPassword()))) {
                new CategoryFrame();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Login");
            }
        });

        register.addActionListener(e -> new RegisterFrame());

        setVisible(true);
    }
}


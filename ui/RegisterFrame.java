package ui;

import javax.swing.*;
import service.AuthService;

public class RegisterFrame extends JFrame {

    public RegisterFrame() {
        setTitle("Register");
        setSize(300,200);
        setLayout(null);

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();
        JButton reg = new JButton("Register");

        add(new JLabel("Username")).setBounds(30,40,100,25);
        user.setBounds(120,40,130,25);

        add(new JLabel("Password")).setBounds(30,80,100,25);
        pass.setBounds(120,80,130,25);

        reg.setBounds(100,120,100,30);
        add(user); add(pass); add(reg);

        reg.addActionListener(e -> {
            if (AuthService.register(user.getText(), new String(pass.getPassword()))) {
                JOptionPane.showMessageDialog(this,"Registered Successfully");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"User already exists");
            }
        });

        setVisible(true);
    }
}


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
//file2
class FormAppointment {

    public void open() {

        // Create Frame
        JFrame f2 = new JFrame("Welcome Page");

        f2.setSize(700, 600);
        f2.getContentPane().setBackground(Color.WHITE);
        f2.setLayout(null);



        JLabel label2 = new JLabel("Welcome to the Pet Care Center!!!");

        label2.setBounds(180, 20, 400, 40);
        label2.setFont(new Font("Arial", Font.BOLD, 25));

        f2.add(label2);

        JButton ContinueButton = new JButton("Continue");

        ContinueButton.setBounds(200, 470, 250, 40);

        ContinueButton.setBackground(Color.BLACK);
        ContinueButton.setForeground(Color.WHITE);

        f2.add(ContinueButton);



        ContinueButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {



                JOptionPane.showMessageDialog(f2, "Welcome!");
            }
        });


    

        f2.setVisible(true);
    }
}
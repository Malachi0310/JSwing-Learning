import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ClickMe{
    public static void main(String[] args){

        // Creating instance of Jframe
        JFrame frame = new JFrame();

        // Creating instance of JButton
        JButton button = new JButton("Click Me!");

        // x.axis, y.axis, width, height
        button.setBounds(150, 200, 220, 50);

        // Adding an ActionListener to the button
        button.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                // This is what will run when button is clicked

                JOptionPane.showMessageDialog(frame, "Hello World");
            }
        });

        // Adding button to JFRAME
        frame.add(button);

        // Width, Height
        frame.setSize(500, 600);

        // Using no layout Managers
        frame.setLayout(null);

        // Making the frame visible
        frame.setVisible(true);

    }
}

import javax.swing.*;

class Frame_testing {

    public static void main(String[] args){


        // Created a new instance of JFrame
        JFrame frame = new JFrame();

        // Creating instance of button
        JButton button = new JButton("Hello World");

        // Setting the dimensions and location of button on frame
        button.setBounds(150, 200, 220, 50);

        // Adding button to the frame
        frame.add(button);

        // Setting size of the Frame
        frame.setSize(500, 600);

        // Using no layout managers
        frame.setLayout(null);



        // Made the frame visible
        frame.setVisible(true);


    }
}

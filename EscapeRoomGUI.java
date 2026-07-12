import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EscapeRoomGUI extends JFrame {

    private int lives = 3;
    private JLabel livesLabel, questionLabel;
    private JTextField answerField;
    private JButton submitButton;
    private int currentRoom = 1;

    public EscapeRoomGUI() {
        setTitle("Escape Room Game");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        livesLabel = new JLabel("Lives: " + lives);
        questionLabel = new JLabel("Room 1: Guess number (1-5)");
        answerField = new JTextField(10);
        submitButton = new JButton("Submit");

        add(livesLabel);
        add(questionLabel);
        add(answerField);
        add(submitButton);

        submitButton.addActionListener(e -> checkAnswer());

        setVisible(true);
    }

    private void checkAnswer() {
        String input = answerField.getText();

        try {
            switch (currentRoom) {
                case 1:
                    if (Integer.parseInt(input) == 3) nextRoom();
                    else wrongAnswer();
                    break;

                case 2:
                    if (Integer.parseInt(input) == 10) nextRoom();
                    else wrongAnswer();
                    break;

                case 3:
                    if (input.equalsIgnoreCase("AVAJ")) nextRoom();
                    else wrongAnswer();
                    break;

                case 4:
                    if (Integer.parseInt(input) == 3) winGame();
                    else wrongAnswer();
                    break;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }

        answerField.setText("");
    }

    private void nextRoom() {
        currentRoom++;
        JOptionPane.showMessageDialog(this, "Correct!");

        if (currentRoom == 2)
            questionLabel.setText("Room 2: Sum of [1,2,3,4] ?");
        else if (currentRoom == 3)
            questionLabel.setText("Room 3: Reverse JAVA");
        else if (currentRoom == 4)
            questionLabel.setText("Room 4: Inheritance keyword?\n1.this 2.super 3.extends 4.implements");
    }

    private void wrongAnswer() {
        lives--;
        livesLabel.setText("Lives: " + lives);

        if (lives <= 0) {
            JOptionPane.showMessageDialog(this, "Game Over!");
            System.exit(0);
        } else {
            JOptionPane.showMessageDialog(this, "Wrong Answer!");
        }
    }

    private void winGame() {
        JOptionPane.showMessageDialog(this, "🎉 YOU ESCAPED!");
        System.exit(0);
    }

    public static void main(String[] args) {
        new EscapeRoomGUI();
    }
}
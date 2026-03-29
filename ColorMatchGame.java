package com.ColorMatch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class ColorMatchGame extends JFrame implements ActionListener {

    JLabel colorLabel, scoreLabel, timerLabel;
    JButton[] buttons;
    String[] colors = {"RED", "BLUE", "GREEN", "YELLOW"};
    Color[] colorValues = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW};

    int correctIndex;
    int score = 0;
    int timeLeft = 20;

    Timer timer;
    Random random = new Random();

    public ColorMatchGame() {

        setTitle("🎨 Color Matching Game");
        setSize(400, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        colorLabel = new JLabel("", JLabel.CENTER);
        colorLabel.setFont(new Font("Arial", Font.BOLD, 30));

        scoreLabel = new JLabel("Score: 0");
        timerLabel = new JLabel("Time: 20");

        JPanel topPanel = new JPanel();
        topPanel.add(scoreLabel);
        topPanel.add(timerLabel);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2));

        buttons = new JButton[4];

        for (int i = 0; i < 4; i++) {
            buttons[i] = new JButton(colors[i]);
            buttons[i].setBackground(colorValues[i]);
            buttons[i].setForeground(Color.WHITE);
            buttons[i].addActionListener(this);
            buttonPanel.add(buttons[i]);
        }

        add(topPanel, BorderLayout.NORTH);
        add(colorLabel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time: " + timeLeft);

            if (timeLeft <= 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "⏳ Game Over! Score: " + score);
            }
        });

        nextRound();
        timer.start();

        setVisible(true);
    }

    public void nextRound() {
        correctIndex = random.nextInt(4);

        // Trick: label text random color me dikhate hain
        int textColorIndex = random.nextInt(4);

        colorLabel.setText(colors[correctIndex]);
        colorLabel.setForeground(colorValues[textColorIndex]);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 4; i++) {
            if (e.getSource() == buttons[i]) {

                if (i == correctIndex) {
                    score++;
                    scoreLabel.setText("Score: " + score);
                } else {
                    score--;
                    scoreLabel.setText("Score: " + score);
                }

                nextRound();
            }
        }
    }

    public static void main(String[] args) {
        new ColorMatchGame();
    }
}
package PROJECTFINAL;

import javax.swing.*;
import java.awt.*;

public class QuizGameGUI {

    public JFrame frame = new JFrame();

    public JTextField textfield = new JTextField();
    public JTextArea textarea = new JTextArea();

    public JButton buttonA = new JButton();
    public JButton buttonB = new JButton();
    public JButton buttonC = new JButton();
    public JButton buttonD = new JButton();

    public JLabel answer_labelA = new JLabel();
    public JLabel answer_labelB = new JLabel();
    public JLabel answer_labelC = new JLabel();
    public JLabel answer_labelD = new JLabel();

    public JLabel time_label = new JLabel();
    public JLabel seconds_left = new JLabel();

    public JTextField number_right = new JTextField();
    public JTextField percentage = new JTextField();

    public QuizGameGUI() {
        setupFrame();
        setupComponents();
        addComponents();
    }

    private void setupFrame() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(650, 650);
        frame.getContentPane().setBackground(new Color(50, 50, 50));
        frame.setLayout(null);
        frame.setResizable(false);

        // IMPORTANT: DO NOT ADD HERE WITHOUT BOUNDS
    }

    private void setupComponents() {

        textfield.setBounds(0, 0, 650, 50);
        textfield.setBackground(new Color(25, 25, 25));
        textfield.setForeground(new Color(25, 255, 0));
        textfield.setFont(new Font("MV Boli", Font.BOLD, 30));
        textfield.setHorizontalAlignment(JTextField.CENTER);
        textfield.setEditable(false);

        textarea.setBounds(0, 50, 650, 50);
        textarea.setBackground(new Color(25, 25, 25));
        textarea.setForeground(new Color(25, 255, 0));
        textarea.setFont(new Font("Ink Free", Font.BOLD, 25));
        textarea.setWrapStyleWord(true);
        textarea.setLineWrap(true);
        textarea.setEditable(false);

        setupButton(buttonA, "A", 100);
        setupButton(buttonB, "B", 200);
        setupButton(buttonC, "C", 300);
        setupButton(buttonD, "D", 400);

        setupLabel(answer_labelA, 100);
        setupLabel(answer_labelB, 200);
        setupLabel(answer_labelC, 300);
        setupLabel(answer_labelD, 400);

        time_label.setBounds(535, 475, 100, 25);
        time_label.setText("Time Left:");
        time_label.setForeground(Color.RED);
        time_label.setHorizontalAlignment(JTextField.CENTER);

        seconds_left.setBounds(535, 510, 100, 100);
        seconds_left.setForeground(Color.RED);
        seconds_left.setFont(new Font("Ink Free", Font.BOLD, 60));
        seconds_left.setHorizontalAlignment(JTextField.CENTER);

        // ✅ FIXED RESULT LABELS (IMPORTANT)
        number_right.setBounds(200, 250, 250, 50);
        number_right.setBackground(new Color(25, 25, 25));
        number_right.setForeground(Color.WHITE);
        number_right.setFont(new Font("Ink Free", Font.BOLD, 40));
        number_right.setHorizontalAlignment(JTextField.CENTER);
        number_right.setEditable(false);

        percentage.setBounds(200, 320, 250, 50);
        percentage.setBackground(new Color(25, 25, 25));
        percentage.setForeground(Color.WHITE);
        percentage.setFont(new Font("Ink Free", Font.BOLD, 40));
        percentage.setHorizontalAlignment(JTextField.CENTER);
        percentage.setEditable(false);

        number_right.setVisible(false);
        percentage.setVisible(false);
    }

    private void setupButton(JButton button, String text, int y) {
        button.setBounds(0, y, 100, 100);
        button.setText(text);
        button.setFont(new Font("MV Boli", Font.BOLD, 35));
        button.setFocusable(false);
    }

    private void setupLabel(JLabel label, int y) {
        label.setBounds(125, y, 500, 100);
        label.setForeground(new Color(25, 255, 0));
        label.setFont(new Font("MV Boli", Font.PLAIN, 35));
    }

    private void addComponents() {
        frame.add(textfield);
        frame.add(textarea);

        frame.add(buttonA);
        frame.add(buttonB);
        frame.add(buttonC);
        frame.add(buttonD);

        frame.add(answer_labelA);
        frame.add(answer_labelB);
        frame.add(answer_labelC);
        frame.add(answer_labelD);

        frame.add(time_label);
        frame.add(seconds_left);

        // ADD ONCE ONLY (safe now because bounds exist)
        frame.add(number_right);
        frame.add(percentage);

        frame.setVisible(true);
    }
}
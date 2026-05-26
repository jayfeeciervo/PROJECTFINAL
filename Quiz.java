package PROJECTFINAL;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.sound.sampled.*;
import java.io.File;

public class Quiz extends main implements ActionListener {

    // DATA FROM QUIZDATA
    String[] questions = QuizData.getQuestions();
    String[][] options = QuizData.getOptions();
    char[] answers = QuizData.getAnswers();

    char answer;
    int index = 0;
    int correct_guesses = 0;
    int result;
    int seconds = 15;
    int total_questions;

    QuizGameGUI gui = new QuizGameGUI();
    FileHandler fileHandler = new FileHandler(); // ✅ ADDED

    Timer timer = new Timer(1000, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            seconds--;
            gui.seconds_left.setText(String.valueOf(seconds));

            if (seconds <= 0) {
                displayAnswer();
            }
        }
    });

    // CONSTRUCTOR
    public Quiz() {

        total_questions = questions.length;

        gui.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gui.frame.setSize(650, 650);
        gui.frame.setLayout(null);
        gui.frame.setResizable(false);
        gui.frame.setVisible(true);

        gui.number_right.setVisible(false);
        gui.percentage.setVisible(false);

        gui.buttonA.addActionListener(this);
        gui.buttonB.addActionListener(this);
        gui.buttonC.addActionListener(this);
        gui.buttonD.addActionListener(this);

        JOptionPane.showMessageDialog(
                gui.frame,
                "Welcome to the Philippine History Challenge!",
                "History Quiz",
                JOptionPane.INFORMATION_MESSAGE
        );

        nextQuestion();
    }

    // SOUND
    public void playSound(String filePath) {
        try {
            File file = new File(filePath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            System.out.println("Sound error: " + e.getMessage());
        }
    }

    // NEXT QUESTION
    public void nextQuestion() {

        if (index >= total_questions) {
            results();
            return;
        }

        gui.buttonA.setEnabled(true);
        gui.buttonB.setEnabled(true);
        gui.buttonC.setEnabled(true);
        gui.buttonD.setEnabled(true);

        seconds = 15;
        gui.seconds_left.setText(String.valueOf(seconds));

        gui.textfield.setText("Question " + (index + 1));
        gui.textarea.setText(questions[index]);

        gui.answer_labelA.setText(options[index][0]);
        gui.answer_labelB.setText(options[index][1]);
        gui.answer_labelC.setText(options[index][2]);
        gui.answer_labelD.setText(options[index][3]);

        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        timer.stop();

        gui.buttonA.setEnabled(false);
        gui.buttonB.setEnabled(false);
        gui.buttonC.setEnabled(false);
        gui.buttonD.setEnabled(false);

        if (e.getSource() == gui.buttonA) answer = 'A';
        if (e.getSource() == gui.buttonB) answer = 'B';
        if (e.getSource() == gui.buttonC) answer = 'C';
        if (e.getSource() == gui.buttonD) answer = 'D';

        if (answer == answers[index]) {
            correct_guesses++;
            playSound("correct1.wav");
        } else {
            playSound("wrong1.wav");
        }

        displayAnswer();
    }

    // SHOW ANSWER
    public void displayAnswer() {

        if (answers[index] != 'A') gui.answer_labelA.setForeground(Color.RED);
        if (answers[index] != 'B') gui.answer_labelB.setForeground(Color.RED);
        if (answers[index] != 'C') gui.answer_labelC.setForeground(Color.RED);
        if (answers[index] != 'D') gui.answer_labelD.setForeground(Color.RED);

        Timer pause = new Timer(2000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                gui.answer_labelA.setForeground(new Color(25, 255, 0));
                gui.answer_labelB.setForeground(new Color(25, 255, 0));
                gui.answer_labelC.setForeground(new Color(25, 255, 0));
                gui.answer_labelD.setForeground(new Color(25, 255, 0));

                index++;
                nextQuestion();
            }
        });

        pause.setRepeats(false);
        pause.start();
    }

    // RESULTS (FIXED + FILE SAVE)
    public void results() {

        timer.stop();

        gui.buttonA.setEnabled(false);
        gui.buttonB.setEnabled(false);
        gui.buttonC.setEnabled(false);
        gui.buttonD.setEnabled(false);

        result = (int) ((correct_guesses / (double) total_questions) * 100);

        gui.textfield.setText("RESULTS!");
        gui.textarea.setText("");

        gui.answer_labelA.setText("");
        gui.answer_labelB.setText("");
        gui.answer_labelC.setText("");
        gui.answer_labelD.setText("");

        gui.number_right.setText(correct_guesses + "/" + total_questions);
        gui.percentage.setText(result + "%");

        gui.number_right.setVisible(true);
        gui.percentage.setVisible(true);

        // ADD TO FRAME SAFELY (ONLY ONCE)
        if (gui.number_right.getParent() == null) {
            gui.frame.add(gui.number_right);
            gui.frame.add(gui.percentage);
        }

        gui.frame.revalidate();
        gui.frame.repaint();

        // ✅ SAVE RESULT TO FILE (THIS WAS MISSING BEFORE)
        fileHandler.saveResult(correct_guesses, total_questions, gui.frame);
    }

    public static void main(String[] args) {
        new Quiz();
    }
}
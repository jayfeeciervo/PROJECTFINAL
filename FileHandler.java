package PROJECTFINAL;

import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class FileHandler {

    public void saveResult(int correct_guesses, int total_questions, JFrame frame) {

        try {

            FileWriter writer = new FileWriter("result.txt", true);

            writer.write("Score: " + correct_guesses + "/" + total_questions + "\n");

            writer.close();

            JOptionPane.showMessageDialog(
                    frame,
                    "Score saved successfully!",
                    "Saved",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    frame,
                    "Error saving score!",
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
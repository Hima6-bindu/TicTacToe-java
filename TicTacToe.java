import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe {
    private JFrame frame;
    private JButton[] buttons = new JButton[9];
    private boolean xTurn = true;

    public TicTacToe() {
        frame = new JFrame("Tic Tac Toe");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(3, 3));

        // Create buttons
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 60));
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(new ButtonClickListener(i));
            frame.add(buttons[i]);
        }

        frame.setVisible(true);
    }

    private class ButtonClickListener implements ActionListener {
        private int index;

        public ButtonClickListener(int index) {
            this.index = index;
        }

        public void actionPerformed(ActionEvent e) {
            if (buttons[index].getText().equals("")) {
                buttons[index].setText(xTurn ? "X" : "O");
                buttons[index].setEnabled(false);
                checkWinner();
                xTurn = !xTurn;
            }
        }
    }

    private void checkWinner() {
        int[][] winningCombinations = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Columns
            {0, 4, 8}, {2, 4, 6}             // Diagonals
        };

        for (int[] combo : winningCombinations) {
            String b1 = buttons[combo[0]].getText();
            String b2 = buttons[combo[1]].getText();
            String b3 = buttons[combo[2]].getText();

            if (!b1.equals("") && b1.equals(b2) && b2.equals(b3)) {
                // Highlight winning line
                buttons[combo[0]].setBackground(Color.GREEN);
                buttons[combo[1]].setBackground(Color.GREEN);
                buttons[combo[2]].setBackground(Color.GREEN);

                // Disable all buttons
                for (JButton button : buttons) {
                    button.setEnabled(false);
                }

                showResultDialog(b1 + " wins!");
                return;
            }
        }

        // Check for draw
        boolean draw = true;
        for (JButton button : buttons) {
            if (button.getText().equals("")) {
                draw = false;
                break;
            }
        }

        if (draw) {
            showResultDialog("It's a draw!");
        }
    }

    private void showResultDialog(String message) {
        int option = JOptionPane.showConfirmDialog(frame, message + "\nPlay again?", "Game Over", JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {
            resetBoard();
        } else {
            frame.dispose(); // Close the window
        }
    }

    private void resetBoard() {
        for (int i = 0; i < 9; i++) {
            buttons[i].setText("");
            buttons[i].setEnabled(true);
            buttons[i].setBackground(null);
        }
        xTurn = true;
    }

    public static void main(String[] args) {
        new TicTacToe();
    }
}


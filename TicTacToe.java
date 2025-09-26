import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToe extends JFrame implements ActionListener {
    private JButton[][] buttons = new JButton[3][3];
    private boolean xTurn = true;
    private int moveCount = 0;
    
    
    private JLabel statusLabel;
    private JButton resetButton;
    
    public TicTacToe() {
        
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        
        statusLabel = new JLabel("X's Turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        statusLabel.setForeground(new Color(50, 50, 50));
        add(statusLabel, BorderLayout.NORTH);
        
        
        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3, 5, 5));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        boardPanel.setBackground(new Color(240, 240, 240));
        
        
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col] = new JButton("");
                buttons[row][col].setFont(new Font("Arial", Font.BOLD, 60));
                buttons[row][col].setFocusPainted(false);
                buttons[row][col].addActionListener(this);
                buttons[row][col].setBackground(Color.WHITE);
                buttons[row][col].setOpaque(true);
                buttons[row][col].setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100), 2));
                boardPanel.add(buttons[row][col]);
            }
        }
        
        add(boardPanel, BorderLayout.CENTER);
        
        
        resetButton = new JButton("Reset Game");
        resetButton.setFont(new Font("Arial", Font.BOLD, 16));
        resetButton.addActionListener(e -> resetGame());
        resetButton.setBackground(new Color(70, 130, 180));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFocusPainted(false);
        
        JPanel resetPanel = new JPanel();
        resetPanel.setBackground(new Color(240, 240, 240));
        resetPanel.add(resetButton);
        add(resetPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        
        
        if (!button.getText().equals("")) {
            return;
        }
        
        
        if (xTurn) {
            button.setText("X");
            button.setForeground(new Color(220, 20, 60)); 
            statusLabel.setText("O's Turn");
            statusLabel.setForeground(new Color(30, 144, 255)); 
        } else {
            button.setText("O");
            button.setForeground(new Color(30, 144, 255)); 
            statusLabel.setText("X's Turn");
            statusLabel.setForeground(new Color(220, 20, 60)); 
        }
        
        moveCount++;
        
        
        if (checkWin()) {
            String winner = xTurn ? "X" : "O";
            statusLabel.setText(winner + " Wins!");
            statusLabel.setForeground(xTurn ? new Color(220, 20, 60) : new Color(30, 144, 255));
            disableAllButtons();
            JOptionPane.showMessageDialog(this, winner + " wins the game!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
        } else if (moveCount == 9) {
            statusLabel.setText("It's a Draw!");
            statusLabel.setForeground(new Color(50, 50, 50));
            JOptionPane.showMessageDialog(this, "The game is a draw!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
        } else {
            
            xTurn = !xTurn;
        }
    }
    
    private boolean checkWin() {
        String symbol = xTurn ? "X" : "O";
        
        
        for (int row = 0; row < 3; row++) {
            if (buttons[row][0].getText().equals(symbol) &&
                buttons[row][1].getText().equals(symbol) &&
                buttons[row][2].getText().equals(symbol)) {
                return true;
            }
        }
        
        
        for (int col = 0; col < 3; col++) {
            if (buttons[0][col].getText().equals(symbol) &&
                buttons[1][col].getText().equals(symbol) &&
                buttons[2][col].getText().equals(symbol)) {
                return true;
            }
        }
        
        
        if (buttons[0][0].getText().equals(symbol) &&
            buttons[1][1].getText().equals(symbol) &&
            buttons[2][2].getText().equals(symbol)) {
            return true;
        }
        
        if (buttons[0][2].getText().equals(symbol) &&
            buttons[1][1].getText().equals(symbol) &&
            buttons[2][0].getText().equals(symbol)) {
            return true;
        }
        
        return false;
    }
    
    private void disableAllButtons() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setEnabled(false);
            }
        }
    }
    
    private void enableAllButtons() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setEnabled(true);
            }
        }
    }
    
    private void resetGame() {
        xTurn = true;
        moveCount = 0;
        
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setText("");
            }
        }
        
        enableAllButtons();
        statusLabel.setText("X's Turn");
        statusLabel.setForeground(new Color(220, 20, 60));
    }
    
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> new TicTacToe());
    }
}
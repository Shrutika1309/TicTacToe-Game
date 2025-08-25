package com.example.tictactoe;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button[][] buttons = new Button[3][3];
    private boolean playerXTurn = true;
    private int roundCount = 0;
    private TextView textViewStatus;
    private Button resetBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewStatus = findViewById(R.id.textViewStatus);
        resetBtn = findViewById(R.id.buttonReset);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                String btnID = "button_" + i + j;
                int resID = getResources().getIdentifier(btnID, "id", getPackageName());
                buttons[i][j] = findViewById(resID);

                buttons[i][j].setOnClickListener(v -> onButtonClick((Button) v));
            }
        }

        resetBtn.setOnClickListener(v -> resetGame());
    }

    private void onButtonClick(Button button) {
        if (!button.getText().toString().equals("")) {
            return;
        }

        button.setText(playerXTurn ? "X" : "O");
        roundCount++;

        if (checkForWin()) {
            if (playerXTurn) {
                showWinner("Player X wins!");
            } else {
                showWinner("Player O wins!");
            }
        } else if (roundCount == 9) {
            showWinner("Draw!");
        } else {
            playerXTurn = !playerXTurn;
            textViewStatus.setText(playerXTurn ? "X's Turn" : "O's Turn");
        }
    }

    private boolean checkForWin() {
        String[][] field = new String[3][3];

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                field[i][j] = buttons[i][j].getText().toString();

        for (int i = 0; i < 3; i++) {
            if (field[i][0].equals(field[i][1]) &&
                    field[i][0].equals(field[i][2]) &&
                    !field[i][0].equals("")) return true;

            if (field[0][i].equals(field[1][i]) &&
                    field[0][i].equals(field[2][i]) &&
                    !field[0][i].equals("")) return true;
        }

        if (field[0][0].equals(field[1][1]) &&
                field[0][0].equals(field[2][2]) &&
                !field[0][0].equals("")) return true;

        return field[0][2].equals(field[1][1]) &&
                field[0][2].equals(field[2][0]) &&
                !field[0][2].equals("");
    }

    private void showWinner(String winnerText) {
        textViewStatus.setText(winnerText);
        Toast.makeText(this, winnerText, Toast.LENGTH_SHORT).show();
        disableButtons();
    }

    private void disableButtons() {
        for (Button[] row : buttons)
            for (Button b : row)
                b.setEnabled(false);
    }

    private void resetGame() {
        for (Button[] row : buttons) {
            for (Button b : row) {
                b.setText("");
                b.setEnabled(true);
            }
        }

        roundCount = 0;
        playerXTurn = true;
        textViewStatus.setText("X's Turn");
    }
}

package com.example.gonoszharmas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // UI elemek
    private EditText editTextPlayer1, editTextPlayer2;
    private Button btnStartGame, btnRollPlayer1, btnRollPlayer2, btnNewGame;
    private TextView tvPlayer1Name, tvPlayer2Name, tvPlayer1Score, tvPlayer2Score;
    private TextView tvPlayer1Rolls, tvPlayer2Rolls, tvGameStatus, tvWinner;

    // Játék változók
    private String player1Name, player2Name;
    private int player1Score, player2Score;
    private int player1RollCount, player2RollCount;
    private boolean player1Eliminated, player2Eliminated;
    private boolean gameStarted;
    private Random random;

    ImageView imgDice;
    Random random1 = new Random();

    int[] diceImages = {
            R.drawable.dice_1,
            R.drawable.dice_2,
            R.drawable.dice_3,
            R.drawable.dice_4,
            R.drawable.dice_5,
            R.drawable.dice_6
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imgDice = findViewById(R.id.imgDice);


        initializeViews();
        random = new Random();
        resetGame();
    }

    private void initializeViews() {
        // Név bekérő mezők
        editTextPlayer1 = findViewById(R.id.editTextPlayer1);
        editTextPlayer2 = findViewById(R.id.editTextPlayer2);

        // Gombok
        btnStartGame = findViewById(R.id.btnStartGame);
        btnRollPlayer1 = findViewById(R.id.btnRollPlayer1);
        btnRollPlayer2 = findViewById(R.id.btnRollPlayer2);
        btnNewGame = findViewById(R.id.btnNewGame);

        // Szövegek
        tvPlayer1Name = findViewById(R.id.tvPlayer1Name);
        tvPlayer2Name = findViewById(R.id.tvPlayer2Name);
        tvPlayer1Score = findViewById(R.id.tvPlayer1Score);
        tvPlayer2Score = findViewById(R.id.tvPlayer2Score);
        tvPlayer1Rolls = findViewById(R.id.tvPlayer1Rolls);
        tvPlayer2Rolls = findViewById(R.id.tvPlayer2Rolls);
        tvGameStatus = findViewById(R.id.tvGameStatus);
        tvWinner = findViewById(R.id.tvWinner);

        // Eseménykezelők
        btnStartGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame();
            }
        });

        btnRollPlayer1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rollDice(1);
            }
        });

        btnRollPlayer2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rollDice(2);
            }
        });

        btnNewGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetGame();
            }
        });
    }

    private void startGame() {
        player1Name = editTextPlayer1.getText().toString().trim();
        player2Name = editTextPlayer2.getText().toString().trim();

        if (player1Name.isEmpty() || player2Name.isEmpty()) {
            Toast.makeText(this, "Kérlek add meg mindkét játékos nevét!", Toast.LENGTH_SHORT).show();
            return;
        }

        gameStarted = true;

        // Név mezők elrejtése
        editTextPlayer1.setVisibility(View.GONE);
        editTextPlayer2.setVisibility(View.GONE);
        btnStartGame.setVisibility(View.GONE);

        // Játék elemek megjelenítése
        tvPlayer1Name.setText(player1Name);
        tvPlayer2Name.setText(player2Name);
        tvPlayer1Name.setVisibility(View.VISIBLE);
        tvPlayer2Name.setVisibility(View.VISIBLE);
        tvPlayer1Score.setVisibility(View.VISIBLE);
        tvPlayer2Score.setVisibility(View.VISIBLE);
        tvPlayer1Rolls.setVisibility(View.VISIBLE);
        tvPlayer2Rolls.setVisibility(View.VISIBLE);
        btnRollPlayer1.setVisibility(View.VISIBLE);
        btnRollPlayer2.setVisibility(View.VISIBLE);
        tvGameStatus.setVisibility(View.VISIBLE);

        updateDisplay();
    }

    private void rollDice(int player) {
        // ... a rollDice metódusban



        if (!gameStarted) {
            Toast.makeText(this, "Először indítsd el a játékot!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (player == 1) {
            if (player1Eliminated) {
                Toast.makeText(this, player1Name + " kiesett a játékból!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (player1RollCount >= 5) {
                Toast.makeText(this, player1Name + " már befejezte az összes dobást!", Toast.LENGTH_SHORT).show();
                return;
            }
            int roll = random.nextInt(6) + 1; // 1-6 közötti szám
            imgDice.setImageResource(diceImages[roll - 1]); // Ezt a sort add hozzá!
            player1RollCount++;

            if (roll == 3) {
                player1Eliminated = true;
                Toast.makeText(this, player1Name + " dobott 3-ast! KIESETT!", Toast.LENGTH_LONG).show();
            } else {
                player1Score += roll;
                Toast.makeText(this, player1Name + " dobott: " + roll, Toast.LENGTH_SHORT).show();
            }

        } else {
            if (player2Eliminated) {
                Toast.makeText(this, player2Name + " kiesett a játékból!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (player2RollCount >= 5) {
                Toast.makeText(this, player2Name + " már befejezte az összes dobást!", Toast.LENGTH_SHORT).show();
                return;
            }

            int roll = random.nextInt(6) + 1; // 1-6 közötti szám
            imgDice.setImageResource(diceImages[roll - 1]); // És ide is add hozzá!
            player2RollCount++;

            if (roll == 3) {
                player2Eliminated = true;
                Toast.makeText(this, player2Name + " dobott 3-ast! KIESETT!", Toast.LENGTH_LONG).show();
            } else {
                player2Score += roll;
                Toast.makeText(this, player2Name + " dobott: " + roll, Toast.LENGTH_SHORT).show();
            }
        }

        updateDisplay();
        checkGameEnd();
    }

    private void updateDisplay() {
        tvPlayer1Score.setText("Pontszám: " + player1Score + (player1Eliminated ? " (KIESETT)" : ""));
        tvPlayer2Score.setText("Pontszám: " + player2Score + (player2Eliminated ? " (KIESETT)" : ""));
        tvPlayer1Rolls.setText("Dobások: " + player1RollCount + "/5");
        tvPlayer2Rolls.setText("Dobások: " + player2RollCount + "/5");

        btnRollPlayer1.setEnabled(!player1Eliminated && player1RollCount < 5);
        btnRollPlayer2.setEnabled(!player2Eliminated && player2RollCount < 5);
    }

    private void checkGameEnd() {
        boolean bothEliminated = player1Eliminated && player2Eliminated;
        boolean bothFinished = player1RollCount >= 5 && player2RollCount >= 5;
        boolean player1Done = player1Eliminated || player1RollCount >= 5;
        boolean player2Done = player2Eliminated || player2RollCount >= 5;

        if (bothEliminated || bothFinished || (player1Done && player2Done)) {
            endGame();
        }
    }

    private void endGame() {
        btnRollPlayer1.setEnabled(false);
        btnRollPlayer2.setEnabled(false);

        String winner;

        if (player1Eliminated && player2Eliminated) {
            winner = "Mindkét játékos kiesett! Nincs győztes.";
        } else if (player1Eliminated) {
            winner = player2Name + " GYŐZÖTT! (" + player2Score + " pont)";
        } else if (player2Eliminated) {
            winner = player1Name + " GYŐZÖTT! (" + player1Score + " pont)";
        } else if (player1Score > player2Score) {
            winner = player1Name + " GYŐZÖTT! (" + player1Score + " vs " + player2Score + " pont)";
        } else if (player2Score > player1Score) {
            winner = player2Name + " GYŐZÖTT! (" + player2Score + " vs " + player1Score + " pont)";
        } else {
            winner = "DÖNTETLEN! Mindkét játékos " + player1Score + " pontot ért el.";
        }

        tvWinner.setText(winner);
        tvWinner.setVisibility(View.VISIBLE);
        tvGameStatus.setText("Játék vége!");
        btnNewGame.setVisibility(View.VISIBLE);
    }

    private void resetGame() {
        player1Score = 0;
        player2Score = 0;
        player1RollCount = 0;
        player2RollCount = 0;
        player1Eliminated = false;
        player2Eliminated = false;
        gameStarted = false;

        // Név bekérő mezők megjelenítése
        editTextPlayer1.setVisibility(View.VISIBLE);
        editTextPlayer2.setVisibility(View.VISIBLE);
        editTextPlayer1.setText("");
        editTextPlayer2.setText("");
        btnStartGame.setVisibility(View.VISIBLE);

        // Játék elemek elrejtése
        tvPlayer1Name.setVisibility(View.GONE);
        tvPlayer2Name.setVisibility(View.GONE);
        tvPlayer1Score.setVisibility(View.GONE);
        tvPlayer2Score.setVisibility(View.GONE);
        tvPlayer1Rolls.setVisibility(View.GONE);
        tvPlayer2Rolls.setVisibility(View.GONE);
        btnRollPlayer1.setVisibility(View.GONE);
        btnRollPlayer2.setVisibility(View.GONE);
        tvGameStatus.setVisibility(View.GONE);
        tvWinner.setVisibility(View.GONE);
        btnNewGame.setVisibility(View.GONE);
    }

}

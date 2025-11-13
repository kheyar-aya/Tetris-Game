package view;

import javax.swing.*;
import javax.swing.border.Border; // BP: import inutilisé

import model.Game;
import model.PlateauPuzzle;
import piece.Coordinate;
import piece.PiecePuzzle;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList; // BP: import inutilisé

public class GrilleGUI extends JPanel implements ActionListener {
    private PiecePuzzle currentPiece;
    private JButton[][] cases;
    private PlateauPuzzle plateau;
    private Game game;

    public JButton[][] getCases() {
        return cases;
    }

    private Coordinate clickedButton;

    public GrilleGUI(PlateauPuzzle plateau) {
        super(new GridLayout(plateau.getHeight(), plateau.getHeight()));

        this.plateau = plateau;
        // initialisation de la grille avec des bouttons
        cases = new JButton[plateau.getHeight()][plateau.getHeight()];
        for (int i = 0; i < plateau.getHeight(); i++) {
            for (int j = 0; j < plateau.getHeight(); j++) {
                cases[i][j] = new JButton();
                cases[i][j].setBackground(Color.lightGray);

                add(cases[i][j]);
            }
        }
        clickedButton = new Coordinate();
    }

    public Coordinate getClickedButton() {
        return clickedButton;
    }

    public JButton[][] geButton() {
        return cases;
    }

    public void setClickedButton(Coordinate clickedButton) {
        this.clickedButton = clickedButton;
    }

    // Méthode pour récuperer les coordonnés du boutton cliqueé sur la grille du jeu
    public void clickedButton(ActionEvent e) {
        JButton source = (JButton) e.getSource();
        int row = -1, col = -1;
        for (int i = 0; i < plateau.getHeight(); i++) {
            for (int j = 0; j < plateau.getWidth(); j++) {
                if (cases[i][j] == source) {
                    row = i;
                    col = j;
                    break;
                }
            }
        }
        setClickedButton(new Coordinate(row, col));

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        clickedButton(e);
    }

    // permet de mettre a jour la grille en colorant les cases occupé par une piece
    // en bleu
    public void resetFonction(PlateauPuzzle plateau) {
        for (int i = 0; i < plateau.getHeight(); i++) {
            for (int j = 0; j < plateau.getWidth(); j++) {
                if (plateau.getGride().get(i).get(j)) {
                    cases[i][j].setBackground(Color.BLUE);

                } else {
                    cases[i][j].setBackground(Color.LIGHT_GRAY);
                }
            }
        }

        repaint();
    }

    @Override
    public void setEnabled(boolean enabled) {
        for (int i = 0; i < plateau.getHeight(); i++) {
            for (int j = 0; j < 20; j++) {
                cases[i][j].setEnabled(enabled);
            }
        }
    }

}

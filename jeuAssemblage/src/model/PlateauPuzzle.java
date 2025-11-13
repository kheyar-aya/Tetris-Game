package model;

import piece.*;
import java.util.*;

public class PlateauPuzzle {
    private int height, width;
    private ArrayList<ArrayList<Boolean>> tray; // representer le tableau sous forme dune liste booleene


    /**
     * Constructeur pour initialiser le plateau avec une hauteur et une largeur données.
     *
     * @param height La hauteur du plateau.
     * @param width  La largeur du plateau.
     * @require height > 0 && width > 0
     */

    public PlateauPuzzle(int height, int width) {
        this.height = height;
        this.width = width;
        tray = new ArrayList<>();
        //initialiser chaque ligne du plateau avec des cases vides
        for (int i = 0; i < height; i++) {
            ArrayList<Boolean> row = new ArrayList<Boolean>();
            for (int j = 0; j < width; j++) {
                row.add(false);
            }
            this.tray.add(row);
        }
    }

    public void setGride(ArrayList<ArrayList<Boolean>> tray) {
        this.tray = tray;
    }

    public ArrayList<ArrayList<Boolean>> getGride() {
        return this.tray;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    /**
     * Place une pièce sur le plateau en fonction du centre donné.
     *
     * @param piece  La pièce à placer.
     * @param center Les coordonnées du centre de la pièce.
     * @require piece != null && center != null
     * @ensure  La pièce est placée sur le plateau en fonction du centre donné.
     */
    //methode pour placer une pièce sur le plateau 
    public void putPiece(PiecePuzzle piece, Coordinate center) {
        Coordinate pointHautGauche;
        //on calcule le coin  supérieur gauche en fonction de la direction de la piece
        if (piece.getDirection() == Direction.VERTICAL_BAS || piece.getDirection() == Direction.VERTICAL_HAUT) {
            pointHautGauche = new Coordinate(center.getX() - 2, center.getY() - 1);
        } else {
            pointHautGauche = new Coordinate(center.getX() - 1, center.getY() - 2);
        }

        //on place la pièce sur le plateau
        for (int i = 0; i < piece.getHeight(); i++) {
            for (int j = 0; j < piece.getWidth(); j++) {
                if ((piece.estPlein(i, j))) {
                    
                    
                            //on marque la case comme occupé
                            tray.get(pointHautGauche.getX() + i).set(pointHautGauche.getY() + j, true);
                }
            }
        }
    }

    
    /*@param ligne   La ligne de la case à vérifier.
    * @param colonne La colonne de la case à vérifier.
    * @return true si la case est occupée, false sinon.
    * @require ligne >= 0 && colonne >= 0
    * @ensure  true est retourné si la case spécifique est occupée, false sinon.
    */
    //methode pour vérifier si une case d'un plateau est occupé
    public boolean trayEstPlein(int ligne, int colonne) {
        if (ligne < 0 || colonne < 0) {
            System.err.println("Vous avez dépasé les bordure");// modification san cérification
            return false;
        }
        return tray.get(ligne).get(colonne);
    }

}

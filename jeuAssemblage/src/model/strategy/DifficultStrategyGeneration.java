
package model.strategy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import model.PlateauPuzzle;


/**
 * La classe DifficultStrategyGeneration représente une stratégie de génération
 * de plateau de jeu et de pièces de puzzle pour un jeu d'assemblage.
 */
public class DifficultStrategyGeneration implements StrategyGeneration{
       private Random random; // BP: Variable inutilisée
    private HashMap<String, Integer> countMap = new HashMap<>();
    private int nbTotalPiece;
    private int heightPlateau;
    private int widthPlateau;
    private PlateauPuzzle plateauPuzzle;
    
    /**
     * Constructeur de la classe DifficultStrategyGeneration.
     *
     * @param nbTotalPiece Nombre total de pièces à générer.
     * @param heightPlateau Hauteur du plateau de jeu.
     * @param widthPlateau Largeur du plateau de jeu.
     */
    public DifficultStrategyGeneration(int nbTotalPiece,int heightPlateau,int widthPlateau){
        this.nbTotalPiece=nbTotalPiece;
        this.heightPlateau=heightPlateau;
        this.widthPlateau=widthPlateau;
        this.countMap = new HashMap<>();
        this.plateauPuzzle = new PlateauPuzzle(heightPlateau,widthPlateau);

    }
    
    /**
     * Obtient la hauteur du plateau de jeu.
     *
     * @return La hauteur du plateau de jeu.
     */
    public int getHeightPlateau() {
        return this.heightPlateau;
    }

    /**
     * Obtient la largeur du plateau de jeu.
     *
     * @return La largeur du plateau de jeu.
     */
    public int getWidthPlateau() {
        return this.widthPlateau;
    }

     /**
     * Obtient le nombre total de pièces à générer.
     *
     * @return Le nombre total de pièces à générer.
     */
    public int getNbTotalPiece() {
        return this.nbTotalPiece;
    }

    /**
     * Méthode d'interface pour obtenir le plateau de jeu généré.
     *
     * @return Le plateau de jeu généré.
     */
    @Override
    public PlateauPuzzle getPlateauPuzzle() {
        return gameGrideGeneration();
    }

     /**
     * Génère le plateau de jeu avec des cases aléatoirement remplies.
     *
     * @return Le plateau de jeu généré.
     */
    public PlateauPuzzle gameGrideGeneration(){
        ArrayList<ArrayList<Boolean>> tray=plateauPuzzle.getGride();
        for (int i = 0; i < (widthPlateau*heightPlateau)/15; i++) {
            int height = (int) (Math.random() * heightPlateau);
            int width = (int) (Math.random() * widthPlateau);
            tray.get(height).set(width,true);
        }
        return plateauPuzzle;
    }

    /**
     * Méthode d'interface pour obtenir le compte des différentes formes de pièces générées.
     *
     * @return Le compte des différentes formes de pièces générées.
     */
    @Override
    public HashMap<String, Integer> getCountMap() {
        return gameShapesGeneration();
    }

    /**
     * Génère aléatoirement un nombre de pièces de chaque forme spécifiée par le nombre total de pièces.
     *
     * @return Le compte des différentes formes de pièces générées.
     */
    public  HashMap<String, Integer> gameShapesGeneration() { // BP: C'est mieux de retourner un type plus générale (Map), même si ce que l'on retourne est une HashMap
        countMap.put("ShapeO", 0);
        countMap.put("ShapeL", 0);
        countMap.put("ShapeI", 0);
        countMap.put("ShapeU", 0);
        countMap.put("ShapeT", 0);

        for (int i = 0; i < nbTotalPiece; i++) {
            int type = (int) (Math.random() * 5); // BP: C'est mieux d'utiliser la variable random que vous avez déclaré plutôt que cette méthode statique
            switch (type) {
                case 0:
                    countMap.put("ShapeO", countMap.get("ShapeO") + 1);
                    break;
                case 1:
                    countMap.put("ShapeL", countMap.get("ShapeL") + 1);
                    break;
                case 2:
                    countMap.put("ShapeI", countMap.get("ShapeI") + 1);
                    break;
                case 3:
                    countMap.put("ShapeU", countMap.get("ShapeU") + 1);
                    break;
                case 4:
                    countMap.put("ShapeT", countMap.get("ShapeT") + 1);
                    break;
                default:
                    throw new IllegalArgumentException("Type de piece inconnu: "+type);
                
            }
        }
        return countMap;
    }    
}

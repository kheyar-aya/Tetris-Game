package model.strategy;
import java.util.HashMap;
import java.util.Random;
import model.PlateauPuzzle;

/**
 * La classe RandomStrategyGeneration représente une stratégie de génération
 * aléatoire de plateau de jeu et de pièces de puzzle pour un jeu d'assemblage.
 */
public class RandomStrategyGeneration implements StrategyGeneration {
    private Random random; // BP: Il faut l'utiliser à la place de `Math.random()`
    private HashMap<String, Integer> countMap = new HashMap<>();
    private int nbTotalPiece;
    private int heightPlateau;
    private int widthPlateau;
    private PlateauPuzzle plateauPuzzle;
    
    public RandomStrategyGeneration(int nbTotalPiece,int heightPlateau,int widthPlateau){
        this.nbTotalPiece=nbTotalPiece;
        this.heightPlateau=heightPlateau;
        this.widthPlateau=widthPlateau;
        this.countMap = new HashMap<>();
        this.plateauPuzzle = new PlateauPuzzle(heightPlateau,widthPlateau);

    }
    
    public int getHeightPlateau() {
        return this.heightPlateau;
    }

    public int getWidthPlateau() {
        return this.widthPlateau;
    }

    public int getNbTotalPiece() {
        return this.nbTotalPiece;
    }

    @Override
    public PlateauPuzzle getPlateauPuzzle() {
        return this.plateauPuzzle;
    }

    @Override
    public HashMap<String, Integer> getCountMap() {
        return gameShapesGeneration();
    }

    public  HashMap<String, Integer> gameShapesGeneration() { // BP: Même remarque que dans la classe EasyStrategyGeneration.java
        countMap.put("ShapeO", 0);
        countMap.put("ShapeL", 0);
        countMap.put("ShapeI", 0);
        countMap.put("ShapeU", 0);
        countMap.put("ShapeT", 0);

        for (int i = 0; i < nbTotalPiece; i++) {
            int type = (int) (Math.random() * 5); 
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

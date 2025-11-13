package model.strategy;

import java.util.HashMap;
import model.PlateauPuzzle;
/**
 * La classe EasyStrategyGeneration représente une stratégie de génération
 * facile de plateau de jeu et de pièces de puzzle pour un jeu d'assemblage.
 */
public class EasyStrategyGeneration implements StrategyGeneration{

    private HashMap<String, Integer> countMap = new HashMap<>();
    private int nbTotalPiece;
    private int heightPlateau;
    private int widthPlateau;
    private PlateauPuzzle plateauPuzzle;
    
    public EasyStrategyGeneration(int nbTotalPiece,int heightPlateau,int widthPlateau){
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

    public  HashMap<String, Integer> gameShapesGeneration() {
        countMap.put("ShapeL", nbTotalPiece/6);
        countMap.put("ShapeI", nbTotalPiece/3);
        countMap.put("ShapeT", nbTotalPiece/6);
        countMap.put("ShapeU", nbTotalPiece/6);
        int rest=nbTotalPiece-(nbTotalPiece/6+nbTotalPiece/3+nbTotalPiece/6+nbTotalPiece/6);
        countMap.put("ShapeO", rest);
        return countMap;        
    }
}
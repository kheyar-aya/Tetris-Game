package piece;

import java.util.ArrayList;

/**
 * La classe PiecePuzzleFactory est une fabrique de formes de puzzle.
 * Elle fournit des méthodes statiques pour créer différentes formes de pièces de puzzle.
 */

public class PiecePuzzleFactory{

    /**
     * Crée une pièce de puzzle de forme I avec la hauteur et la largeur spécifiées.
     *
     * @param height Hauteur de la pièce.
     * @param width  Largeur de la pièce.
     * @return Une pièce de puzzle de forme I.
     */
    public  static PiecePuzzle getShapeI(int height,int width){
        ArrayList<ArrayList<Boolean>> matrice = new ArrayList<ArrayList<Boolean>>();
        for (int i = 0; i < height; i++) {
            ArrayList<Boolean> row = new ArrayList<>();
            for (int j = 0; j < width; j++) {
                if (j == ((int)width/2)) {
                    row.add(true);  
                } else {
                    row.add(false); 
                }
            }
            matrice.add(row);
        }
        PiecePuzzle i=new PiecePuzzle(height,width,matrice,"ShapeI");
        return i;
    }

    /**
     * Crée une pièce de puzzle de forme L avec la hauteur et la largeur spécifiées.
     *
     * @param height Hauteur de la pièce.
     * @param width  Largeur de la pièce.
     * @return Une pièce de puzzle de forme L.
     */
    public  static PiecePuzzle getShapeL(int height,int width){
        ArrayList<ArrayList<Boolean>> matrice = new ArrayList<ArrayList<Boolean>>();
        for (int i = 0; i < height; i++) {
            ArrayList<Boolean> row = new ArrayList<>();
            for (int j = 0; j < width; j++) {
                if (i == (height-1) || (i < (height -1) && j == 0)) {
                    row.add(true);  
                } else {
                    row.add(false); 
                }
            }
            matrice.add(row);
        } 
        PiecePuzzle i=new PiecePuzzle(height,width,matrice,"ShapeL");
        return i;
    }


    /**
     * Crée une pièce de puzzle de forme O avec la hauteur et la largeur spécifiées.
     *
     * @param height Hauteur de la pièce.
     * @param width  Largeur de la pièce.
     * @return Une pièce de puzzle de forme O.
     */
    public  static PiecePuzzle getShapeO(int height,int width){
        int diffirence=Math.abs(height-width)/2;
        ArrayList<ArrayList<Boolean>> matrice = new ArrayList<ArrayList<Boolean>>();
        for (int i = 0; i < height; i++) {
            ArrayList<Boolean> row = new ArrayList<>();
            for (int j = 0; j < width; j++) {
                if(height>width){
                    if(i<diffirence || i>height-1-diffirence){
                        row.add(false);
                    }else{
                        row.add(true);  
                    }
                }else{
                    if(j<diffirence || j>height-1-diffirence){
                        row.add(false);
                    }else{
                        row.add(true);  
                    }   
                }
            }
            matrice.add(row);
        }
        PiecePuzzle i=new PiecePuzzle(height,width,matrice,"ShapeO");
        return i;
    }


    /**
     * Crée une pièce de puzzle de forme T avec la hauteur et la largeur spécifiées.
     *
     * @param height Hauteur de la pièce.
     * @param width  Largeur de la pièce.
     * @return Une pièce de puzzle de forme T.
     */
    public  static PiecePuzzle getShapeT(int height,int width){
        ArrayList<ArrayList<Boolean>> matrice = new ArrayList<ArrayList<Boolean>>();
        for (int i = 0; i < height; i++) {
            ArrayList<Boolean> row = new ArrayList<>();
            for (int j = 0; j < width; j++) {
                if ( i == 0 || j == Math.ceil(width / 2)) {
                    row.add(true);  
                } else {
                    row.add(false); 
                }
            }
            matrice.add(row);
        }
        PiecePuzzle i=new PiecePuzzle(height,width,matrice,"ShapeT");
        return i;
    }

    
    /**
     * Crée une pièce de puzzle de forme U avec la hauteur et la largeur spécifiées.
     *
     * @param height Hauteur de la pièce.
     * @param width  Largeur de la pièce.
     * @return Une pièce de puzzle de forme U.
     */
    public  static PiecePuzzle getShapeU(int height,int width){
        ArrayList<ArrayList<Boolean>> matrice = new ArrayList<ArrayList<Boolean>>();
        for (int i = 0; i < height; i++) {
            ArrayList<Boolean> row = new ArrayList<>();
            for (int j = 0; j < width; j++) {
                if (j == (width-1) || (i == (height -1)) || j == 0) {
                    row.add(true);  
                } else {
                    row.add(false); 
                }
            }
            matrice.add(row);
        }
        PiecePuzzle i=new PiecePuzzle(height,width,matrice,"ShapeU");
        return i;
    }

    
    
}

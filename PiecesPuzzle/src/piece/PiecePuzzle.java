package piece;
import java.util.ArrayList;
import java.util.Collections;
/**
 * La classe PiecePuzzle représente une pièce de puzzle générique.
 */
public class PiecePuzzle {
    protected ArrayList<ArrayList<Boolean>> matrice;
    protected int width,height;
    protected Direction direction;
    protected String name;
    
    /**
     * Constructeur de la classe PiecePuzzle.
     *
     * @param height  Hauteur de la pièce.
     * @param width   Largeur de la pièce.
     * @param matrice Matrice représentant la forme de la pièce.
     * @param name    Nom de la pièce.
     */
    public PiecePuzzle(int height, int width,ArrayList<ArrayList<Boolean>> matrice,String name) {
        this.name=name;
        this.matrice =matrice ;
        this.height=height;
        this.width=width;
        this.direction=Direction.VERTICAL_HAUT;
    }

    public String getName() {
        return name;
    }
    
    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public ArrayList<ArrayList<Boolean>> getMatrice() {
        return matrice;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getHeight() {
        return this.height;
    }
    
     /**
     * Vérifie si la case à la position spécifiée est pleine.
     *
     * @param ligne   L'indice de ligne.
     * @param colonne L'indice de colonne.
     * @return true si la case est pleine, false sinon.
     */
    public boolean estPlein(int ligne, int colonne) {
        return matrice.get(ligne).get(colonne);
    }

    /**
     * Obtient les coordonnées du centre de la pièce.
     *
     * @return Les coordonnées du centre de la pièce.
     */
    public Coordinate getCenter(){
        int midW = (int) Math.ceil(width / 2);
        int midH = (int) Math.ceil(height / 2);

        return new Coordinate(midH,midW);
    }
    


    /**
     * Effectue une rotation vers la droite de la pièce.
     */
    public void rotateToRight() {
        // pour le faire on fait matrice transposer
        ArrayList<ArrayList<Boolean>> transposed = new ArrayList<>();
        for (int i = 0; i < matrice.get(0).size(); i++) {
            ArrayList<Boolean> row = new ArrayList<>();
            for (int j = 0; j < matrice.size(); j++) {
                row.add(matrice.get(j).get(i));
            }
            transposed.add(row);
        }

        
        for (ArrayList<Boolean> row : transposed) {
            Collections.reverse(row);
        }

        matrice = transposed;
        int tmp=getHeight();
        setHeight(getWidth());
        setWidth(tmp);

        if(getDirection()==Direction.HORIZONTAL_GAUCHE){
            setDirection(Direction.VERTICAL_HAUT);
        }else if(getDirection()==Direction.VERTICAL_HAUT){
            setDirection(Direction.HORIZONTAL_DROITE);
        }else if(getDirection()==Direction.HORIZONTAL_DROITE){
            setDirection(Direction.VERTICAL_BAS);
        }else if(getDirection()==Direction.VERTICAL_BAS){
            setDirection(Direction.HORIZONTAL_GAUCHE);
        }
    }

    /**
     * Effectue une rotation vers la gauche de la pièce.
     */
    public void rotateToLeft() {
      
        ArrayList<ArrayList<Boolean>> transposed = new ArrayList<>();
        for (int i = 0; i < matrice.get(0).size(); i++) {
            ArrayList<Boolean> row = new ArrayList<>();
            for (int j = 0; j < matrice.size(); j++) {
                row.add(matrice.get(j).get(i));
            }
            transposed.add(row);
        }

      
        for (int i = 0; i < transposed.size() / 2; i++) {
            ArrayList<Boolean> trans = transposed.get(i);
            transposed.set(i, transposed.get(transposed.size() - 1 - i));
            transposed.set(transposed.size() - 1 - i, trans);
        }

        matrice = transposed;
        if(getDirection()==Direction.HORIZONTAL_GAUCHE){
            setDirection(Direction.VERTICAL_BAS);
        }else if(getDirection()==Direction.VERTICAL_BAS){
            setDirection(Direction.HORIZONTAL_DROITE);
        }else if(getDirection()==Direction.HORIZONTAL_DROITE){
            setDirection(Direction.VERTICAL_HAUT);
        }else if(getDirection()==Direction.VERTICAL_HAUT){
            setDirection(Direction.HORIZONTAL_GAUCHE);
        }

        int tmp=getHeight();
        setHeight(getWidth());
        setWidth(tmp);
    }
    
    @Override
    public String toString() {
        String st="";
        st+="\n";
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (estPlein(i, j)) {
                    st+="#";
                } else {
                   st+=".";
                }
            }
            st+="\n";
        }
        st+="\n";
        return st;
    }

}

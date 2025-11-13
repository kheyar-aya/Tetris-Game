package model;

import java.util.HashMap;
import java.util.Map.Entry;

import model.strategy.*;

import java.util.Scanner;
import piece.*;

import utils.AbstractModeleEcoutable;
import utils.EcouteurModele;

/**
 * La classe Game représente le jeu principal et gère la logique du jeu.
 * Elle étend la classe AbstractModeleEcoutable pour permettre la notification
 * des écouteurs en cas de changement.
 */
public class Game extends AbstractModeleEcoutable {
    public final static Scanner scanner = new Scanner(System.in); // BP: En java, on déclare les modificateurs dans cet ordre : `public static final`
    private boolean continueP; 
    public Player player; // BP: Pourquoi en public ?
    public PlateauPuzzle plateauPuzzle; // BP: Pareil
    public HashMap<String, Integer> mapPieces; // BP: Pareil
    
    private int heightShape;
    private int widthShape;

    /**
     * Constructeur de la classe Game.
     * @param player Le joueur actuel.
     * @param strategy La stratégie de génération du plateau.
     */
    public Game(Player player ,StrategyGeneration strategy){
        super();
        plateauPuzzle = strategy.getPlateauPuzzle();
        mapPieces=strategy.getCountMap();
        this.player=player;
        this.continueP=true;
        this.heightShape=5;
        this.widthShape=3;
        fireChangement();
    }
    

    public int getHeightShape() {
        return heightShape;
    }


    public void setHeightShape(int heightShape) {
        this.heightShape = heightShape;
    }


    public int getWidthShape() {
        return widthShape;
    }


    public void setWidthShape(int widthShape) {
        this.widthShape = widthShape;
    }


    public void setContinueP(boolean continueP) {
        this.continueP = continueP;
    }

    public PlateauPuzzle getPlateauPuzzle() {
        return plateauPuzzle;
    }


    public HashMap<String, Integer> getMapPieces() {
        return mapPieces;
    }

    public void setMapPieces(HashMap<String, Integer> mapPieces) {
        this.mapPieces = mapPieces;
    }

    /**
     * Place une pièce sur le plateau de jeu à une position donnée.
     * @param piecePuzzle La pièce à placer.
     * @param center Les coordonnées du centre de la pièce.
     */
    public void placeShape(PiecePuzzle piecePuzzle ,Coordinate center) {
        if(isValid(piecePuzzle, center)){
            plateauPuzzle.putPiece(piecePuzzle, center);

            int stock=mapPieces.get(piecePuzzle.getName());
            mapPieces.put(piecePuzzle.getName(),stock-1);

            player.setScore(calculScore());
            fireChangement();
        }
        fireChangement();
    }

    //Calcule le score du joueur en fonction du remplissage du plateau.
    public float calculScore(){
        float height=0; 
        for(int i=0; i<plateauPuzzle.getHeight();i++){
            for(int j=0;j<plateauPuzzle.getWidth();j++){
                if(plateauPuzzle.trayEstPlein(i, j)){
                    height++;
                }

            }
        }
        float score=0;
        score=(height/(plateauPuzzle.getHeight()*plateauPuzzle.getWidth()))*100;
        fireChangement();
        return score;
    }
    //Vérifie si le jeu est terminé en fonction de plusieurs conditions.
    public boolean isOver() {
        // BP: Vous pouvez faire un ou logique avec les trois conditions : `if (!continueP || stockEpuised() || !isPossibleToPutPiece()) return true;`
        if ( continueP==false ){
            return true;   
        }else if(stockEpuised()){
            return true;
        }if(!isPossibleToPutPiece()){
            return true;
        }
        return false;
    }

    /**
     * Vérifie s'il est possible de placer au moins une pièce sur le plateau.
     * @return true si au moins une pièce peut être placée, sinon false.
     */
    public boolean isPossibleToPutPiece(){
        // Warning: Cette méthode est beaucoup trop complexe, c'est un if dans un for dans un for dans un for dans un if dans un if dans un if dans un for... Faites plusieurs méthodes moins complexe
        for (Entry<String, Integer> piece : mapPieces.entrySet()) {
            if (piece.getValue()>0) {
                // BP: On aurait pu utiliser un switch case ici à la place de la cascade de if else-if else-if...
                if(piece.getKey()==("ShapeI")){
                    PiecePuzzle i = PiecePuzzleFactory.getShapeI(heightShape, widthShape);
                    for (int p = 0;  p<2; p++) {
                        for (int j = 0; j < plateauPuzzle.getHeight(); j++) {
                            for (int k = 0; k < plateauPuzzle.getWidth(); k++) {
                                if (isValid(i, new Coordinate(j,k))) {
                                    return true; 
                                }
                            }
                        }
                        i.rotateToLeft(); 
                    }
                }else if(piece.getKey()=="ShapeL"){
                    PiecePuzzle l = PiecePuzzleFactory.getShapeL(heightShape, widthShape);
                    for (int p = 0;  p<4; p++) {
                        for (int j = 0; j < plateauPuzzle.getHeight(); j++) {
                            for (int k = 0; k < plateauPuzzle.getWidth(); k++) {
                                if (isValid(l, new Coordinate(j,k))) {
                                    return true; 
                                }
                            }
                        }
                        l.rotateToLeft(); 
                    }
                }else if(piece.getKey()=="ShapeT"){
                    PiecePuzzle t = PiecePuzzleFactory.getShapeT(heightShape, widthShape);
                    for (int p = 0;  p<4; p++) {
                        for (int j = 0; j < plateauPuzzle.getHeight(); j++) {
                            for (int k = 0; k < plateauPuzzle.getWidth(); k++) {
                                if (isValid(t, new Coordinate(j,k))) {
                                    return true; 
                                }
                            }
                        }
                        t.rotateToLeft(); 
                    }
                }else if(piece.getKey()=="ShapeU"){
                    PiecePuzzle u = PiecePuzzleFactory.getShapeU(heightShape, widthShape);
                    for (int p = 0;  p<4; p++) {
                        for (int j = 0; j < plateauPuzzle.getHeight(); j++) {
                            for (int k = 0; k < plateauPuzzle.getWidth(); k++) {
                                if (isValid(u, new Coordinate(j,k))) {
                                    return true; 
                                }
                            }
                        }
                        u.rotateToLeft(); 
                    }
                }else if(piece.getKey()=="ShapeO"){
                    PiecePuzzle o = PiecePuzzleFactory.getShapeO(heightShape, widthShape);
                for (int p = 0;  p<1; p++) {
                        for (int j = 0; j < plateauPuzzle.getHeight(); j++) {
                            for (int k = 0; k < plateauPuzzle.getWidth(); k++) {
                                if (isValid(o, new Coordinate(j,k))) {
                                    return true; 
                                }
                            }
                        } 
                    }
                }
            }
        }

        return false; 
    }

    public boolean stockEpuised(){
        for (Entry<String, Integer> piecesEntry : mapPieces.entrySet()) {
            if (piecesEntry.getValue() != 0) {
                return false;
                
            }
        }
        return true;
    }

    public boolean isValid(PiecePuzzle piece,Coordinate center){
        // BP: utilisez un 'ou logique' (a.k.a `||`) plutôt que trois if avec le même effet
        if(stockEpuised()){
        
           return false; 
        }else if(!notDepasserGrille( piece,  center)){
        
            return false;
        }else if(!notHasCollision( piece, center)){
        
            return false;
        }
        return true;
    }
    
    public boolean notHasCollision(PiecePuzzle piece,Coordinate center){
        Coordinate pointHautGauche;
        if(piece.getDirection()==Direction.HORIZONTAL_GAUCHE || piece.getDirection()==Direction.HORIZONTAL_DROITE){
            pointHautGauche = new Coordinate(center.getX()-1, center.getY()-2);
        }else{
            pointHautGauche = new Coordinate(center.getX()-2, center.getY()-1); 
        }

        for(int i=0;i<piece.getHeight();i++){
            for(int j=0;j<piece.getWidth();j++){
                if((piece.estPlein(i, j))){
                    if(plateauPuzzle.trayEstPlein( pointHautGauche.getX()+i,pointHautGauche.getY()+j) && (piece.estPlein(i,j))){
                        return false;
                    }
                }
            }
        }
        return true;

    }


    public boolean notDepasserGrille(PiecePuzzle piece, Coordinate center){
        // Warning: Méthode trop complexe, à séparer en plusieurs plus petites
        if(piece.getName()=="ShapeU"||piece.getName()=="ShapeT"||piece.getName()=="ShapeL"){
            if(piece.getDirection()==Direction.VERTICAL_HAUT || piece.getDirection()==Direction.VERTICAL_BAS){
                if(center.getX()<2||center.getX()>=plateauPuzzle.getHeight()-2||center.getY()<1||center.getY()>=plateauPuzzle.getWidth()-1){
                    return false;
                }
            }else{
                if(center.getX()<1||center.getX()>=plateauPuzzle.getHeight()-1||center.getY()<2||center.getY()>=plateauPuzzle.getWidth()-2){
                    return false;
                }
            }

        }

        if(piece.getName()=="ShapeI"){
            if(piece.getDirection()==Direction.VERTICAL_HAUT || piece.getDirection()==Direction.VERTICAL_BAS){
                if(center.getX()<2 || center.getX()>=plateauPuzzle.getHeight()-2 || center.getY()<0|| center.getY()>plateauPuzzle.getWidth()-1){
                    return false;
                }
            }else{
                if(center.getX()<0 || center.getX()>=plateauPuzzle.getHeight()|| center.getY()<2|| center.getY()>plateauPuzzle.getWidth()-2){
                    return false;
                }
            }
        }
        
        if(piece.getName()=="ShapeO"){
            if(center.getX()<(int)piece.getWidth()/2 || center.getY()<(int)piece.getWidth()/2 ||center.getX()>=plateauPuzzle.getHeight()-(int)piece.getWidth()/2 || center.getY()>=plateauPuzzle.getWidth()-(int)piece.getWidth()/2){
                return false;
            }
        }
        return true;
    }

    /**
     * Génère une chaîne de caractères représentant les pièces disponibles avec leurs quantités restantes.
     * @return Une chaîne de caractères affichant les pièces disponibles et leur stock.
     */
    public String showPiecesAvailable(){
        // BP: On préfère un StringBuilder quand il s'agit de faire de la concaténation de string dans une boucle
        String st="";
        for (Entry<String, Integer> piece : this.mapPieces.entrySet()) {
            st+="\n\n\nle stock de la forme suivant est : "+piece.getValue()+"piece";
            // Crée une instance de pièce pour afficher ses caractéristiques
            if(piece.getKey()==("ShapeI")){
                PiecePuzzle i = PiecePuzzleFactory.getShapeI(heightShape, widthShape);
                st+=""+i;
            }else if(piece.getKey()=="ShapeO"){
                PiecePuzzle o = PiecePuzzleFactory.getShapeO(heightShape, widthShape);
                st+=""+o;
            }else if(piece.getKey()=="ShapeT"){
                PiecePuzzle t = PiecePuzzleFactory.getShapeT(heightShape, widthShape);
                st+=""+t;
            }else if(piece.getKey()=="ShapeL"){
                PiecePuzzle l = PiecePuzzleFactory.getShapeL(heightShape, widthShape);
                st+=""+l;
            }else if(piece.getKey()=="ShapeU"){
                PiecePuzzle u= PiecePuzzleFactory.getShapeU(heightShape, widthShape);
                st+=""+u;
            }
        }
        return st;
    }

    public String showPlateauPuzzle(){
        // BP: Pareil pour le StringBuilder
        String st="\n";
        st+="============ plateau du jeu ===========\n";
        for(int i=0;i<this.plateauPuzzle.getHeight();i++){
            for(int j=0;j<this.plateauPuzzle.getWidth();j++){
                if(this.plateauPuzzle.trayEstPlein(i,j)){
                    st+="# , ";
                }else{
                    st+="_ , ";
                }
            }
            st+="\n";
        }
        return st;
    } 



    public void setPlayer(Player player) {
        this.player = player;
    }


    public void setPlateauPuzzle(PlateauPuzzle plateauPuzzle) {
        this.plateauPuzzle = plateauPuzzle;
    }


    @Override
    protected void fireChangement() {
        for (EcouteurModele e : super.ecouteurs) {
            e.modelMisAJour(this);
        }
    }

}

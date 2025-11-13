package piece;
public class Main {
    public static void main(String[] args) {
        // Crée une pièce de puzzle de forme I avec une hauteur de 15 et une largeur de 7
        PiecePuzzle i = PiecePuzzleFactory.getShapeI(15, 7);
        System.out.println("Pièce I d'origine :");
        System.out.println(i);

        // Effectue une rotation vers la gauche de la pièce I
        i.rotateToLeft();
        System.out.println("Pièce I après rotation vers la gauche :");
        System.out.println(i);

        // Crée une pièce de puzzle de forme L avec une hauteur de 13 et une largeur de 3
        PiecePuzzle l = PiecePuzzleFactory.getShapeL(13, 3);
        System.out.println("Pièce L d'origine :");
        System.out.println(l);

        // Effectue une rotation vers la droite de la pièce L
        l.rotateToRight();
        System.out.println("Pièce L après rotation vers la droite :");
        System.out.println(l);

        // Crée une pièce de puzzle de forme O avec une hauteur de 5 et une largeur de 3
        PiecePuzzle o = PiecePuzzleFactory.getShapeO(5, 3);
        System.out.println("Pièce O :");
        System.out.println(o);

        // Crée une pièce de puzzle de forme T avec une hauteur de 7 et une largeur de 3
        PiecePuzzle t = PiecePuzzleFactory.getShapeT(7, 3);
        System.out.println("Pièce T :");
        System.out.println(t);

        // Crée une pièce de puzzle de forme U avec une hauteur de 3 et une largeur de 5
        PiecePuzzle u = PiecePuzzleFactory.getShapeU(3, 5);
        System.out.println("Pièce U :");
        System.out.println(u);
    }
}
     
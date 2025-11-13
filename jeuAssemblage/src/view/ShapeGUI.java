package view;

import javax.swing.*;

import model.Game;
import piece.*;
import java.awt.*;
import java.awt.event.*;

public class ShapeGUI extends JPanel implements ActionListener {
    protected JPanel selectedShapePanel; // Panel pour dessiner la forme sélectionnée
    protected PiecePuzzle currentPiece;
    protected Game game;

    public ShapeGUI(Game game) {
        setLayout(new GridLayout(3, 2, 20, 20)); // GridLayout avec 3 lignes et 2 colonnes, avec espacement
        this.game = game;
        createShapePanel(PiecePuzzleFactory.getShapeT(5, 3), "ShapeT");
        createShapePanel(PiecePuzzleFactory.getShapeI(5, 3), "ShapeI");
        createShapePanel(PiecePuzzleFactory.getShapeL(5, 3), "ShapeL");
        createShapePanel(PiecePuzzleFactory.getShapeO(5, 3), "ShapeO");
        createShapePanel(PiecePuzzleFactory.getShapeU(5, 3), "ShapeU");

        // Ajoutez un composant JPanel vide à la case (3, 2) pour la forme sélectionnée
        selectedShapePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (currentPiece != null) {
                    int cellSize = 20;
                    int centerX = getWidth() / 2 - cellSize * 3 / 2;
                    int centerY = getHeight() / 2 - cellSize * 5 / 2;
                    drawTetrisShape(g, currentPiece, centerX, centerY, currentPiece.getDirection());
                }
            }
        };
        add(selectedShapePanel);
    }

    public void updatePiece(PiecePuzzle newPiece) {
        setCurrentPiece(newPiece);
        repaint(); // Redessine le panneau avec la nouvelle pièce
    }

    public void updateLabel(String shapeName) {
        // modifier le label correspondant à la forme spécifiée
        for (Component component : getComponents()) {
            if (component instanceof JPanel) {
                JPanel shapePanel = (JPanel) component;
                for (Component innerComponent : shapePanel.getComponents()) {
                    if (innerComponent instanceof JLabel) {
                        JLabel nbPiecesLabel = (JLabel) innerComponent;
                        if (nbPiecesLabel.getText().startsWith(shapeName.substring(5))) {
                            // Mettre a jour le texte du label avec le nouveau nombre de pieces
                            nbPiecesLabel.setText(shapeName.substring(5) + ": " + game.getMapPieces().get(shapeName));
                            repaint(); // Redessiner le panneau pour refléter le changement
                        }
                    }
                }
            }
        }
    }

    // methode pour creer les 6 panneaux affichants les formes et la forme courrante
    private void createShapePanel(PiecePuzzle shape, String shapeName) {
        JPanel shapePanel = new JPanel();
        shapePanel.setLayout(new BorderLayout());

        JButton chooseButton = new JButton("choose");
        shapePanel.add(chooseButton, BorderLayout.SOUTH);
        chooseButton.addActionListener(new ActionListener() { // BP: Préférez l'utilisation d'une fonction anonyme (avec l'opérateur ->)
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == chooseButton) {
                    setCurrentPiece(shape);
                    // Redessinez le panneau de la forme sélectionnée
                    selectedShapePanel.repaint();
                }
            }
        });

        JLabel nbPieces = new JLabel(shapeName.substring(5) + ": " + game.getMapPieces().get(shapeName));

        JPanel drawingPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int cellSize = 20;
                int centerX = getWidth() / 2 - cellSize * 3 / 2;
                int centerY = getHeight() / 2 - cellSize * 5 / 2;
                drawTetrisShape(g, shape, centerX, centerY, shape.getDirection());
            }
        };

        shapePanel.add(drawingPanel, BorderLayout.CENTER);
        shapePanel.add(nbPieces, BorderLayout.EAST);
        add(shapePanel);
    }

    private void drawTetrisShape(Graphics g, PiecePuzzle shape, int x, int y, Direction dir) {
        int cellSize = 20;
        for (int i = 0; i < shape.getMatrice().size(); i++) {
            for (int j = 0; j < shape.getMatrice().get(0).size(); j++) {
                if (shape.getMatrice().get(i).get(j)) {
                    g.setColor(Color.GREEN);
                    g.fillRect(x + j * cellSize, y + i * cellSize, cellSize, cellSize);
                    g.setColor(Color.BLACK);
                    g.drawRect(x + j * cellSize, y + i * cellSize, cellSize, cellSize);
                } else {
                    g.setColor(Color.WHITE);
                    g.fillRect(x + j * cellSize, y + i * cellSize, cellSize, cellSize);
                    g.setColor(Color.BLACK);
                    g.drawRect(x + j * cellSize, y + i * cellSize, cellSize, cellSize);
                }
            }
        }
    }

    public PiecePuzzle getCurrentPiece() {
        return currentPiece;
    }

    public void setCurrentPiece(PiecePuzzle currentPiece) {
        this.currentPiece = currentPiece;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Tetris Shapes");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // BP: Préférez l'utilisation de `javax.swing.WindowConstants.EXIT_ON_CLOSE`
        frame.setSize(800, 200);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // ...
    }
}

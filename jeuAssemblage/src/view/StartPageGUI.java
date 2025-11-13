package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Game;
import model.Player;
import model.strategy.*;

public class StartPageGUI extends JFrame implements ActionListener {
    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 100;

    private JButton random, facile, difficile;
    private JLabel label;

    public StartPageGUI() {
        createAndShowGUI();
    }

    private void createAndShowGUI() {
        setSize(950, 400);
        setTitle("Choix du difficulté");
        setLocationRelativeTo(this);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Font font = new Font("Calibri", Font.PLAIN, 20);

        label = new JLabel("Veuillez choisir le mode de difficulté souhaité");
        label.setFont(font);

        JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        labelPanel.add(label);

        random = createButton("Aléatoire", font);
        random.setActionCommand("Random");

        facile = createButton("Facile", font);
        facile.setActionCommand("Facile");

        difficile = createButton("Difficile", font);
        difficile.setActionCommand("Difficile");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(random);
        buttonPanel.add(facile);
        buttonPanel.add(difficile);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(labelPanel);
        mainPanel.add(Box.createVerticalStrut(20)); // Espacement
        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createVerticalGlue());

        getContentPane().add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private JButton createButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT));
        button.addActionListener(this);
        button.setBackground(Color.white);
        button.setFont(font);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        StrategyGeneration strategy;

        switch (e.getActionCommand()) {
            case "Random":
                strategy = new RandomStrategyGeneration(25, 10, 10);
                break;
            case "Facile":
                strategy = new EasyStrategyGeneration(25, 10, 10);
                break;
            case "Difficile":
                strategy = new DifficultStrategyGeneration(25, 10, 10);
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + e.getActionCommand());
        }

        this.dispose();
        Game game = new Game(new Player("riad"), strategy);
        GUITetris window = new GUITetris(game);
        window.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StartPageGUI());
    }
}

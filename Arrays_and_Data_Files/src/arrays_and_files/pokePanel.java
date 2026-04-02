package arrays_and_files;

import java.util.*;
import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.io.File;
import java.io.FileNotFoundException;
import java.awt.Image;

public class pokePanel extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtEnterGuess;
    private JLabel feedbackLabel;
    private JLabel scoreLabel;
    private JLabel pokemon_image;

    private HashMap<String, Pokemon> dictionary = new HashMap<>();
    private ArrayList<Pokemon> pokemonArray = new ArrayList<>();
    private Pokemon chosenOne;
    private int score = 0;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    pokePanel frame = new pokePanel();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }


    private void loadFile() {
        File file = new File("src/arrays_and_files/pokemon.csv");
        try (Scanner scan = new Scanner(file)) {
            int i = 0;
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                if (i != 0) {
                    String data[] = line.split(",");
                    Pokemon p = new Pokemon(
                        Integer.parseInt(data[0]),
                        data[1], data[2], data[3],
                        Integer.parseInt(data[4]),
                        Integer.parseInt(data[5]),
                        Integer.parseInt(data[6]),
                        Integer.parseInt(data[7]),
                        data[8], data[9]
                    );
                    pokemonArray.add(p);
                }
                i++;
            }
            for (Pokemon element : pokemonArray) {
                dictionary.put(element.getName(), element);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }


    private void pickNewPokemon() {
        Random random = new Random();
        chosenOne = pokemonArray.get(random.nextInt(pokemonArray.size()));
        String imagePath = "src/arrays_and_files/" + chosenOne.getName() + ".png";
        ImageIcon icon = new ImageIcon(imagePath);
        Image scaled = icon.getImage().getScaledInstance(223, 100, Image.SCALE_SMOOTH);
        pokemon_image.setIcon(new ImageIcon(scaled));
        feedbackLabel.setText("Who's that Pokemon?");
        txtEnterGuess.setText("");
    }
    


    private void checkGuess() {
        String guess = txtEnterGuess.getText().trim();

        if (guess.equalsIgnoreCase(chosenOne.getName())) {
            score++;
            scoreLabel.setText("Score: " + score);
            feedbackLabel.setText("Correct! It was " + chosenOne.getName() + "!");
        } else {
            feedbackLabel.setText("Wrong! It was " + chosenOne.getName() + ".");
        }
    }

    public pokePanel() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 350);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel titleLabel = new JLabel("WHO'S THAT POKEMON???");
        titleLabel.setFont(new Font("Yu Gothic UI", Font.BOLD | Font.ITALIC, 24));
        titleLabel.setBounds(10, 11, 414, 60);
        contentPane.add(titleLabel);


        feedbackLabel = new JLabel("Who's that Pokemon?");
        feedbackLabel.setFont(new Font("Yu Gothic UI", Font.ITALIC, 13));
        feedbackLabel.setBounds(234, 120, 200, 20);
        contentPane.add(feedbackLabel);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Yu Gothic UI", Font.BOLD, 13));
        scoreLabel.setBounds(10, 120, 200, 20);
        contentPane.add(scoreLabel);

        pokemon_image = new JLabel();
        pokemon_image.setBounds(24, 120, 223, 180);
        contentPane.add(pokemon_image);


        txtEnterGuess = new JTextField();
        txtEnterGuess.setFont(new Font("Yu Gothic UI", Font.ITALIC, 12));
        txtEnterGuess.setText("");
        txtEnterGuess.setBounds(296, 145, 128, 20);
        contentPane.add(txtEnterGuess);
        txtEnterGuess.setColumns(10);


        
        JButton guessButton = new JButton("GUESS");
        guessButton.setFont(new Font("Yu Gothic UI", Font.BOLD, 12));
        guessButton.setBounds(335, 175, 89, 23);
        contentPane.add(guessButton);
        guessButton.addActionListener(e -> checkGuess());


        JButton nextButton = new JButton("NEXT");
        nextButton.setFont(new Font("Yu Gothic UI", Font.BOLD, 12));
        nextButton.setBounds(335, 210, 89, 23);
        contentPane.add(nextButton);
        nextButton.addActionListener(e -> pickNewPokemon());


        loadFile();
        pickNewPokemon();
    }
}
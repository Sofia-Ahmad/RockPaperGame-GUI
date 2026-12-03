import javax.swing.*;
import java.awt.*;
import java.util.Random;
public class RockPaperGame extends JFrame{
    private final Random random= new Random();
    private int playerscore=0;
    private int computerscore=0;
    private int draws=0;
    private  JLabel playerchoiceLabel;
    private  JLabel computerchoiceLabel;
    private  JLabel resultLabel;
    private  JLabel scoreLabel;
    public RockPaperGame(){
        setTitle("Rock paper scissors");
        setSize(600,500);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        JPanel mainpanel= new JPanel();
        mainpanel.setLayout(new BorderLayout(10,15));
        mainpanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        mainpanel.setBackground(new Color(240,245,255));
        JLabel titleLabel= new JLabel("ROCK PAPER SCISSORS GAME", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial",Font.BOLD,20));
        titleLabel.setForeground(new Color(25,55,110));
        mainpanel.add(titleLabel,BorderLayout.NORTH);
        JPanel centrePanel= new JPanel();
        centrePanel.setLayout(new GridLayout(3,1,10,15));
        centrePanel.setOpaque(false);
        JLabel instructionLabel= new JLabel("Choose your move!",JLabel.CENTER);
        instructionLabel.setFont(new Font("Arial",Font.BOLD,18));
        JPanel buttonpanel=new JPanel(new GridLayout(1,3,10,10));
        buttonpanel.setOpaque(false);
        JButton rockButton=new JButton("Rock");
        JButton paperButton=new JButton("Paper");
        JButton scissorButton=new JButton("Scissors");
        Font buttonFont=new Font("Arial",Font.BOLD,16);
        rockButton.setFont(buttonFont);
        paperButton.setFont(buttonFont);
        scissorButton.setFont(buttonFont);
        rockButton.addActionListener(e-> playgame(1));
        paperButton.addActionListener(e-> playgame(2));
        scissorButton.addActionListener(e-> playgame(3));
        buttonpanel.add(rockButton);
        buttonpanel.add(paperButton);
        buttonpanel.add(scissorButton);
        JPanel choicesPanel= new JPanel(new GridLayout(1,2,10,10));
        choicesPanel.setOpaque(false);
        playerchoiceLabel=new JLabel("Your Choice:",JLabel.CENTER);
        computerchoiceLabel=new JLabel("Computer's choice:",JLabel.CENTER);
        playerchoiceLabel.setFont(new Font("Arial",Font.BOLD,15));
        computerchoiceLabel.setFont(new Font("Arial",Font.BOLD,15));
        choicesPanel.add(playerchoiceLabel);
        choicesPanel.add(computerchoiceLabel);
        centrePanel.add(instructionLabel);
        centrePanel.add(buttonpanel);
        centrePanel.add(choicesPanel);
        mainpanel.add(centrePanel,BorderLayout.CENTER);
        JPanel bottomPanel=new JPanel(new GridLayout(3,1,5,8));
        bottomPanel.setOpaque(false);
        resultLabel=new JLabel("Make Your First Move!",JLabel.CENTER);
        resultLabel.setFont(new Font("Arial",Font.BOLD,17));
        resultLabel.setForeground(new Color(30,90,160));
        scoreLabel=new JLabel("You:0 Computer:0 Draws:0",JLabel.CENTER);
        scoreLabel.setFont(new Font("Arial",Font.BOLD,16));
        JButton newGameButton=new JButton("New Game");
        newGameButton.setFont(buttonFont);
        newGameButton.addActionListener(e-> resetgame());
        bottomPanel.add(resultLabel);
        bottomPanel.add(scoreLabel);
        bottomPanel.add(newGameButton);
        mainpanel.add(bottomPanel,BorderLayout.SOUTH);
        add(mainpanel);
        setVisible(true);
    }
    private void playgame(int playerchoice){
        int computerchoice=random.nextInt(3)+1;
        playerchoiceLabel.setText("Your Choice"+getchoicename(playerchoice));
        computerchoiceLabel.setText("Computer's choice"+getchoicename(computerchoice));
        if(playerchoice==computerchoice){
            resultLabel.setText("It's a draw");
            draws++;
        }else if((playerchoice==1 && computerchoice==3)|| (playerchoice==2 && computerchoice==1) || (playerchoice==3 && computerchoice==2)){
            resultLabel.setText("You win this round!");;
            playerscore++;
        }
        else{
            resultLabel.setText("Opponent win this round");
            computerscore++;
        }
        updateScore();
    }
    private String getchoicename(int choice){
        switch (choice) {
            case 1:
                return "Rock";
            case 2:
                return "Paper";
            case 3:
                return "Scissors";
            default:
                return "Unknown";
        }
    }
    private void updateScore(){
        scoreLabel.setText("You:"+playerscore+"Computer:"+computerscore+"Draws"+draws);
    }
    private void resetgame(){
        playerscore=0;
        computerscore=0;
        draws=0;
        playerchoiceLabel.setText("Your choice:");
        computerchoiceLabel.setText("Computer choice:");
        resultLabel.setText("New Game Started!");
        updateScore();
    }
    public static void main(String[] args){
        new RockPaperGame();
    }
}

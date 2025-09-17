package faculdade.jogo_de_dados;

import java.util.ArrayList;

public class Player {
	
	private String name;
	private int score;
	//private ArrayList<Dice> dices = new ArrayList<Dice>();
	Dice dice;
	
	public Player(String playerName) {
		name = playerName;
	} 
	
	public void setDice(int numFaces) {
		dice = new Dice(numFaces);
	}
	
	public String getName() {
		return name;
	}
	
	public Dice getDice() {
		return dice;
	}

	public void setScore(int score) {
		this.score = score;
	}
	
	public int getScore() {
		return score;
	}
	
}

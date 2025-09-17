package faculdade.jogo_de_dados;

import java.util.Scanner;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class Game {

	Menu menuHandler = new Menu();
	
	Scanner in = new Scanner(System.in);
	
	ArrayList<Player> players = new ArrayList<Player>();
	ArrayList<Integer> scores = new ArrayList<Integer>();
	
	public Game() {
		start();
	}
	
	public static void main(String [] args) {
		new Game();
	}
	
	private void getPlayersInput() {
		players = menuHandler.setPlayersName();
		
		menuHandler.setPlayersDices(players);
	}
	
	private boolean verifyIsDraw(ArrayList<Player> players) {
		for(int x = 1; x < players.size(); x++) {
			if(players.get(x).getScore() == players.get(x-1).getScore()) {
				return true;
			}
		}
		return false;
	}
	
	public void mainLoop() {
		int scoreWinner;
		boolean isWinner = false;
		while (isWinner == false) {
			//Adicionando os scores dos jogadores
			for (int x = 0; x < players.size(); x++) {
				players.get(x).setScore(players.get(x).getDice().rool());
			}
			
			System.out.println("Verificando a existencia de empate");
			if (verifyIsDraw(players)) {
				System.out.println("Empate identificado, reiniciando...");
				//Demonstrando a lista de dados de todos os jogadores
				for (int x = 0; x < players.size(); x++) {
					System.out.println("Dados do jogador " + players.get(x).getName() + ": " + players.get(x).getScore());
				}
				continue;
			}
			
			//Classificando os scores
			for(int x = 0; x < players.size(); x++) {
				scores.add(players.get(x).getScore());
			}
			
			//Demonstrando a lista de dados de todos os jogadores
			for (int x = 0; x < players.size(); x++) {
				System.out.println("Dados do jogador " + players.get(x).getName() + ": " + players.get(x).getScore());
			}
			
			//Verificando o vencendor
			scoreWinner = Collections.max(scores);
			for(int x = 0; x < players.size(); x++) {
				if (players.get(x).getScore() == scoreWinner) {
					System.out.println("Nome do jogador vencendor: " + players.get(x).getName());
					System.exit(0);
				}
			}
		}
	}
	
	private void start() {
		System.out.println("Iniciando o jogo...");
		System.out.println();
		System.out.println();
	
		getPlayersInput();
		
		mainLoop();
	}
	
	
}

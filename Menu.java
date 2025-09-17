package faculdade.jogo_de_dados;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

	Scanner in = new Scanner(System.in);
	
	private String getUserInput(String message) {
		System.out.print(message);
		return in.nextLine();
	}
	
	public ArrayList<Player> setPlayersName() {
		int playerIndex = 1;
		ArrayList<Player> playerList = new ArrayList<Player>();
		
		String userInput;
		while (true) {
			System.out.println("Digite o nome do jogador " + playerIndex);
			userInput = getUserInput("#>");
			
			playerList.add(new Player(userInput + "_" + playerIndex));
			
			System.out.println("Você deseja adicionar outro jogador S/N");
			userInput = getUserInput("#>");
			
			if(userInput.equals("N") || userInput.equals("n")) {
				break;
			}
			else if (userInput.equals("S") || userInput.equals("s")) {
				System.out.println("Adicionando outro jogador...");
			}
			else {
				System.out.println("Comando não identificado");
				System.out.println("Saindo...");
				System.exit(1);
			}
			
			playerIndex += 1;
		}
		
		if (playerList.size() < 2) {
			System.out.println("Erro, é necessário ter no minimo dois jogadores, foram registrados apenas " + playerIndex);
			System.out.println("Saindo...");
			System.exit(1);
		}
		
		return playerList;
	}
	
	public void setPlayersDices(ArrayList<Player> players) {
		int userInput;
		for (int x = 0; x < players.size(); x++) {
			System.out.println("Digite o numero de faces do jogador " + players.get(x).getName());
			
			System.out.print("#>");
			userInput = in.nextInt();
			players.get(x).setDice(userInput);
		}
		System.out.println("Dados definidos com sucesso");
	}
}

package faculdade.jogo_de_dados;

import java.util.Random;

public class Dice {

	private static final int MIN_FACE = 1;
	
	private int faces;
	
	Random rand = new Random();
	
	public Dice(int faces) {
		if (faces < 2 || faces > 6) {
			System.out.println("Erro ao adicionar a quantidade de faces do dados. A quantidade de ver ser entre 2 e 6. Quantidade fornecida: " + faces);
			System.out.println("Saindo...");
			System.exit(1);
		}
		
		this.faces = faces;
	}
	
	public int rool() {
		return rand.nextInt((faces - MIN_FACE) + 1) + MIN_FACE;
	}
	
	public int getFaces() {
		return faces;
	}
}

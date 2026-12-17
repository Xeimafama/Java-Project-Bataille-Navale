package batailleNavale;

public class TestJouerText {

	public TestJouerText() {
	}
	public static void jouer() {
		int [] taillesNavires = {5, 4, 3, 3, 2};
		// Construire grille
		GrilleNavale g1 = new GrilleNavale(10,taillesNavires);
		GrilleNavale g2 = new GrilleNavale(10,taillesNavires);
		// Joueur 1
		JoueurTexte joueur1 = new JoueurTexte(g1, "Xeima");
		// Joueur 2
		JoueurTexte joueur2 = new JoueurTexte(g2, "Hau");
		// Commencer la partie
		joueur1.jouerAvec(joueur2);	
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		jouer();
	}

}

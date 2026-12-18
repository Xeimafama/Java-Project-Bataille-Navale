package batailleNavale;

import java.util.Scanner;

public class JoueurTexte extends JoueurAvecGrille {
	private Scanner sc;

	private StringBuffer grilleCashe = new StringBuffer("   ");

	public JoueurTexte(GrilleNavale g, String nom) {
		super(g, nom); // 1. Appeler le constructeur de la classe mère
		Scanner clavier = new Scanner(System.in); // 2. Créer un Scanner connecté à System.in
		this.sc = clavier; // 3. Affecter le Scanner à l'attribut sc

		// initialiser grille cashe
		for (int i = 0; i < g.getTaille(); i++) {
			char lettre = (char) ('A' + i);
			grilleCashe.append(" " + lettre + " ");
		}
		grilleCashe.append("\n");

		// Grille vide : rempli la grille de .
		for (int j = 0; j < g.getTaille(); j++) {

			if (j < 9)
				grilleCashe.append(" " + (1 + j) + " ");
			else
				grilleCashe.append((1 + j) + " ");

			for (int i = 0; i < g.getTaille(); i++) {
				grilleCashe.append(" . ");
			}
			grilleCashe.append("\n");
		}
	}

	public JoueurTexte(GrilleNavale g) {
		super(g);
		this.sc = new Scanner(System.in);

		// initialiser grille cashe
		for (int i = 0; i < g.getTaille(); i++) {
			char lettre = (char) ('A' + i);
			grilleCashe.append(" " + lettre + " ");
		}
		grilleCashe.append("\n");

		// Grille vide : rempli la grille de .
		for (int j = 0; j < g.getTaille(); j++) {

			if (j < 9)
				grilleCashe.append(" " + (1 + j) + " ");
			else
				grilleCashe.append((1 + j) + " ");

			for (int i = 0; i < g.getTaille(); i++) {
				grilleCashe.append(" . ");
			}
			grilleCashe.append("\n");
		}
	}

	@Override
	protected void retourAttaque(Coordonnee c, int etat) {
		String position = c.toString(); // 1. Convertir la coordonnée en chaîne
		String message = null;

		// Remplace les points par #, X ou O si nécessaire
		int indiceChar = 0; // Indice du caractère à modifier
		int premPoint = 3 * super.getTailleGrille() + 8; // Premier point (Coordonée A1)
		// + 8 pour le nb d'espace et le retour à la ligne
		int separCol = 3; // Décalage entre deux colonnes
		int separLig = 3 * super.getTailleGrille() + 4; // Décalage entre deux lignes
		// + 4 pour le nb d'espace et le retour à la ligne
		indiceChar = premPoint + separCol * c.getColonne() + separLig * c.getLigne();

		switch (etat) {
		case TOUCHE:
			grilleCashe.setCharAt(indiceChar, 'X');
			System.out.println(grilleCashe);
			message = position + " : Touché !";
			break;
		case COULE:
			grilleCashe.setCharAt(indiceChar, 'X');
			System.out.println(grilleCashe);
			message = position + " : Coulé !";
			break;
		case A_L_EAU:
			grilleCashe.setCharAt(indiceChar, 'O');
			System.out.println(grilleCashe);
			message = position + " : À l'eau !";
			break;
		case GAMEOVER:
			grilleCashe.setCharAt(indiceChar, 'X');
			System.out.println(grilleCashe);
			message = position + " : Tu as gagné !";
			break;
		default:
			message = "État inconnu";
		}
		System.out.println(message); // l'affichage à la console
	}

	@Override
	protected void retourDefense(Coordonnee c, int etat) {
		String position = c.toString();
		String message;
		switch (etat) {
		case TOUCHE:
			System.out.println("Joueur " + super.getNom() + " à toi :");
			message = position + " : Ton navire est touché ! !";
			break;
		case COULE:
			System.out.println("Joueur " + super.getNom() + " à toi :");
			message = position + " : Ton navire est Coulé !";
			break;
		case A_L_EAU:
			System.out.println("Joueur " + super.getNom() + " à toi :");
			message = position + " : Le tir est dans l'eau !";
			break;
		case GAMEOVER:
			System.out.println("Joueur " + super.getNom() + " à toi :");
			message = position + " : Tu as perdu !";
			break;
		default:
			message = "État inconnu";
		}
		System.out.println(message); // l'affichage à la console
	}

	@Override
	public Coordonnee choixAttaque() {
		Coordonnee c = null;
		System.out.println("Saisir une coordonnée à attaquer : ");
		String saisie = this.sc.next();
		try {
			c = new Coordonnee(saisie);
			return c;
		} catch (IllegalArgumentException e) {
			System.out.println("Saisie incorrecte. " + e.getMessage());
			return choixAttaque();
		}
	}

	//

}
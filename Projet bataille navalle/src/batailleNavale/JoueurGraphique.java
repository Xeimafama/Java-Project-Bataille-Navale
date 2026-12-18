package batailleNavale;

import java.awt.Color;
import javax.swing.JOptionPane;

public class JoueurGraphique extends JoueurAvecGrille {
	
	private GrilleGraphique grilleTirs;
	
	public JoueurGraphique(GrilleNavaleGraphique grilleDefense, GrilleGraphique grilleTirs, String nom) {
		super(grilleDefense, nom);
		this.grilleTirs = grilleTirs;
	}
	
	public JoueurGraphique(GrilleNavaleGraphique grilleDefense, GrilleGraphique grilleTirs) {
		super(grilleDefense);
		this.grilleTirs = grilleTirs;
	}

	
	//choixAttaque récupère les coordonnees choisi depuis grilleTirs
	public Coordonnee choixAttaque() {
		return grilleTirs.getCoordonneeSelectionnee();
	}

	protected void retourDefense(Coordonnee c, int etat) {
		switch (etat) {
		
		case TOUCHE:
			//JOptionPane.showMessageDialog(grilleTirs, "Un de vos navire a été touché en " + c);
			break;
		
		case COULE:
			JOptionPane.showMessageDialog(grilleTirs, "Votre navire en " + c + " a été coulé.");
			break;
		
		case GAMEOVER:
			JOptionPane.showMessageDialog(grilleTirs, "Vous avez perdu !");
			break;
		}	
		
	}
	// Variables Couleurs
		Color violet = new Color(110, 2, 111);
		Color bleu = new Color(171, 218, 220);
		Color creme = new Color(241, 230, 201);
		Color orange = new Color(250, 137, 26);
		
	protected void retourAttaque(Coordonnee c, int etat) {
			Color couleur = etat == A_L_EAU ? bleu : orange;
			grilleTirs.colorie(c, couleur);
			switch (etat) {
			case TOUCHE:
				//JOptionPane.showMessageDialog(grilleTirs, "Vous avez touché un navire en " + c);
				break;
			case COULE:
				JOptionPane.showMessageDialog(grilleTirs, "Vous avez coulé un navire en " + c);
				break;
			case GAMEOVER:
				JOptionPane.showMessageDialog(grilleTirs, "Vous avez gagné!!!");
			}
	}
}

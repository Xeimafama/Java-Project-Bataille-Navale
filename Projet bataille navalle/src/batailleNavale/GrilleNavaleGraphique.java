package batailleNavale;

import java.awt.Color;

public class GrilleNavaleGraphique extends GrilleNavale {

	private GrilleGraphique grille;
	
	// Constructeur
	public GrilleNavaleGraphique(int taille) {
		super(taille, (taille/2 + 1)*(taille/2 + 1 ));
		this.grille = new GrilleGraphique(taille); 
	}
	//New constructeur
	public GrilleNavaleGraphique(int taille, int[] taillesNavires) {
		super(taille, taillesNavires);
		this.grille = new GrilleGraphique(taille);
		placementAuto(taillesNavires);
	}
	// Variables Couleurs
		Color violet = new Color(110, 2, 111);
		Color bleu = new Color(171, 218, 220);
		Color creme = new Color(241, 230, 201);
		Color orange = new Color(250, 137, 26);
	
	// Methodes
	public GrilleGraphique getGrilleGraphique() {
		return this.grille;
	}
	
	public boolean ajouteNavire(Navire n) {
		/* Spécialisation de la méthode héritée :
		  Les cases correspondant au navire ajouté doivent être coloriées
		 */
		if (super.ajouteNavire(n)) {
			int cColDeb = n.getDebut().getColonne();
			int cLigDeb = n.getDebut().getLigne();
			int cColFin = n.getFin().getColonne();
			int cLigFin = n.getFin().getLigne();
			// vertical
			if( cColDeb == cColFin) {
				for (int i = cLigDeb; i <= cLigFin; i++ ) {
					Coordonnee green = new Coordonnee(i, n.getDebut().getColonne());
					grille.colorie(green, violet); 
				}
			}
			// horizontal
			else if( cLigDeb == cLigFin) {
				for (int j = cColDeb; j <= cColFin; j++ ) {
					Coordonnee green = new Coordonnee(n.getDebut().getLigne(), j);
					grille.colorie(green, violet); 
				}
			}
			return true;
		}
		return false;
	}
	public boolean recoitTir(Coordonnee c) {
		/*Spécialisation de la méthode héritée :
		 La case correspondant au tir doit
		être coloriée en Color.RED si le tir a touché un navire 
		ou en Color.BLUE s'il est à l'eau. */
		
		boolean touche = super.recoitTir(c);

		if(touche) {
			grille.colorie(c , orange); 
		}
		else if(super.estALEau(c)) {
			grille.colorie(c , bleu);
		}
		
		return touche;
	}

}

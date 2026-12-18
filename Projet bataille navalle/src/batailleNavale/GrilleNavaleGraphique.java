package batailleNavale;

import java.awt.Color;

public class GrilleNavaleGraphique extends GrilleNavale {

	private GrilleGraphique grille;
	
	// Constructeur
	public GrilleNavaleGraphique(int taille) {
		super(taille, (taille/2 + 1)*(taille/2 + 1 ));
		this.grille = new GrilleGraphique(); 
	}
	//New constructeur
	public GrilleNavaleGraphique(int taille, int[] taillesNavires) {
		super(taille, taillesNavires);
		this.grille = new GrilleGraphique(); 
	}
	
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
					grille.colorie(green, Color.GREEN); 
				}
			}
			// horizontal
			else if( cLigDeb == cLigFin) {
				for (int j = cColDeb; j <= cColFin; j++ ) {
					Coordonnee green = new Coordonnee(n.getDebut().getLigne(), j);
					grille.colorie(green, Color.GREEN); 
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
		
		if(super.recoitTir(c)) {
			grille.colorie(c , Color.RED); 
			return true;
		}
		else if(super.estALEau(c)) {
			grille.colorie(c , Color.BLUE);
			return true;
		}
		
		return false;
	}

}

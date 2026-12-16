package batailleNavale;

import java.awt.Color;

public class GrilleNavaleGraphique extends GrilleNavale {

	private GrilleGraphique grille;
	
	// Constructeur
	public GrilleNavaleGraphique(int taille) {
		// TODO vérifier nombre navires
		super(taille, (taille/2 + 1)*(taille/2 + 1 ));
	}
	
	// Methodes
	public GrilleGraphique getGrilleGraphique() {
		return this.grille;
	}
	public boolean ajouteNavire(Navire n) {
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
		}
		return super.ajouteNavire(n);
	}
	public boolean recoitTir(Coordonnee c) {
		if(super.recoitTir(c)) {
			grille.colorie(c , Color.RED); 
		}
		else if(super.estALEau(c)) {
			grille.colorie(c , Color.BLUE);
		}
		
		return super.recoitTir(c);
	}

}

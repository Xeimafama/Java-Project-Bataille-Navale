package batailleNavale;

public abstract class JoueurAvecGrille extends Joueur{

	private GrilleNavale grille;
	
	// Constructeurs
	public JoueurAvecGrille(GrilleNavale g, String nom) {
		super(g.getTaille(), nom);
	}
	public JoueurAvecGrille(GrilleNavale g) {
		super(g.getTaille());
	}
	
	// Methodes
	public int defendre(Coordonnee c) {
		int res = 0;
		// retourne 1 si touche 
		if (this.grille.estTouche(c))
			res = super.TOUCHE;
		// retourne 2 si coule
		if (this.grille.estCoule(c))
			res = super.COULE;
		// retourne 3 si a l'eau 
		if (this.grille.estALEau(c))
			res = super.A_L_EAU;
		// retourne 4 si gameover
		if (this.grille.perdu())
			res = super.GAMEOVER;
		
		return res;
	}

}

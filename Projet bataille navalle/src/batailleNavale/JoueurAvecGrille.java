package batailleNavale;

public abstract class JoueurAvecGrille extends Joueur{

	private GrilleNavale grille;
			

	// Constructeurs
	public JoueurAvecGrille(GrilleNavale g, String nom) {
		super(g.getTaille(), nom);
		this.grille = g;		
	}
	public JoueurAvecGrille(GrilleNavale g) {
		super(g.getTaille());
		this.grille = g;		
	}
	
	// Methodes
	public int defendre(Coordonnee c) {
		
				
		// Vérifier si le tir touche un navire
	    if (this.grille.recoitTir(c)) {

	        // Retourner GAMEOVER si tous les navires sont coulés
	        if (this.grille.perdu()) {
	            return GAMEOVER;
	        }

	        // Retourner COULE si le navire touché est coulé
	        if (this.grille.estCoule(c)) {
	            return COULE;
	        }

	        // Retourner TOUCHE si le navire est touché
	        return TOUCHE;
	    }

	    // Vérifier si le tir est à l'eau
	    if (this.grille.estALEau(c)) {
	        return A_L_EAU;
	    }
	    
	    return 0;
	}
	public GrilleNavale getGrille() {
	    return grille;
	}
}

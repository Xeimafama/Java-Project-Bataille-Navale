package batailleNavale;

public class GrilleNavale {

	private Navire[] navires;
		// Représente les navires placés sur la grille
	private int nbNavires;
		// Représente le nombre de navires
	private int taille;
		// Représente la taille de la grille
	private Coordonnee[] tirsRecus;
		// Regroupe les coordonnées où des tirs ont été effectués
	private int nbTirsRecus;
		// Représente le nombre de tir effectué
	
	// Constructeur
	
	//Constructeur grille vide
	public GrilleNavale(int taille, int nbNavires) {
		this.taille = taille;
		this.navires = new Navire[nbNavires];
		this.nbNavires = 0;
		this.tirsRecus = new Coordonnee[taille * taille];
		this.nbTirsRecus = 0;
	}
	
	//Constructeur placement navire
	public GrilleNavale(int taille, int[] taillesNavires) {
		this(taille, taillesNavires.length); // appel constructeur grille vide
		placementAuto(taillesNavires);
	}
	
	// Méthodes
	
	public String toString() {

	    //En-tête : A B C avec trois espace avant pour l'alignement
	    StringBuffer grille = new StringBuffer("   ");

	    for (int i = 0; i < taille; i++) {
	        char lettre = (char) ('A'+ i);
	        grille.append(" " + lettre + " ");    
	    }
	    grille.append("\n");

	    //Grille vide : rempli la grille de .
	    for (int j = 0; j < taille; j++) {

	        if (j < 9) grille.append(" " + (1 + j) + " ");
	        else grille.append((1 + j) + " ");

	        for (int i = 0; i < taille; i++) {
	            grille.append(" . ");
	        }
	        grille.append("\n");
	    }

	    //Remplace les points par #, X ou O si nécessaire
	    int indiceChar = 0; // Indice du caractère à modifier
	    int premPoint = 3 * taille + 8; // Premier point (Coordonée A1)
	    // + 8 pour le nb d'espace et le retour à la ligne
	    int separCol = 3; // Décalage entre deux colonnes
	    int separLig = 3 * taille + 4; // Décalage entre deux lignes
	    // + 4 pour le nb d'espace et le retour à la ligne

	    for (int i = 0; i < taille; i++) {
	        for (int j = 0; j < taille; j++) {
	            indiceChar = premPoint + separCol*i + separLig*j;
	            Coordonnee c = new Coordonnee(j, i);

	            for (int k = 0; k < nbNavires; k++) {
	                if (navires[k].contient(c)) grille.setCharAt(indiceChar, '#');
	            }

	            if (estDansTirsRecus(c)) {
	                if (grille.charAt(indiceChar) == '#') grille.setCharAt(indiceChar, 'X');
	                else grille.setCharAt(indiceChar, 'O');
	            }
	        }
	    }    

	    return grille.toString();
	}
		
	public int getTaille() {
		return this.taille;
	}
	
	public int[] getTaillesNavires() {

	    int[] taillesNavires = new int[nbNavires];

	    for (int i = 0; i < nbNavires; i++) {

	        Coordonnee debut = navires[i].getDebut();
	        Coordonnee fin = navires[i].getFin();

	        int differenceLigne = Math.abs(fin.getLigne() - debut.getLigne());
	        int differenceColonne = Math.abs(fin.getColonne() - debut.getColonne());

	        taillesNavires[i] = differenceLigne + differenceColonne + 1;
	    }

	    return taillesNavires;
	}

	public boolean ajouteNavire(Navire n) {
		if (!(estDansGrille(n.getDebut()) && estDansGrille(n.getFin()))) {
			return false;
		}
			
		if (nbNavires == navires.length) return false;
		
		for (int i = 0; i < nbNavires; i++) {
			if (n.touche(navires[i]) || n.chevauche(navires[i])) return false;
		
		}
		navires[nbNavires] = n;
		nbNavires = nbNavires+1;
		
		return true;
	}	
	
	public void placementAuto(int[] taillesNavires) {

		for (int i = 0; i < taillesNavires.length; i++) {
			
			boolean estPlace = false;
			int longueur = taillesNavires[i];
			int tentative = 0;
			
			while (estPlace == false && tentative < 1001) {
			
				tentative += 1;
				boolean estVertical =  (Math.random() > 0.5);
				int ligne = (int)(Math.random()*(estVertical ? taille-longueur+1 : taille));
				int colonne = (int)(Math.random()*(estVertical ? taille : taille-longueur+1));
			
				Coordonnee debut = new Coordonnee(ligne, colonne);
				Navire n = new Navire(debut, longueur, estVertical);
			
				
				estPlace = ajouteNavire(n);
			}
			
			if (estPlace == false) {
				throw new IllegalStateException("Le placement du " + (i+1) + " ème navire a échoué");
			}
		}
	}
	
	private boolean estDansGrille(Coordonnee c) {
		if (c.getLigne() >= 0 && c.getLigne()<taille && 
			c.getColonne() >= 0 && c.getColonne() <taille) {
			return true;
		}
		return false;
	}
	
	private boolean estDansTirsRecus(Coordonnee c) {
		for (int i = 0; i < nbTirsRecus; i++) {
			if (c.equals(tirsRecus[i])) return true;
		}
		return false;
	}
	
	private boolean ajouteDansTirsRecus(Coordonnee c) {
	
		if (!(estDansTirsRecus(c))) {
			tirsRecus[nbTirsRecus]=c;
			nbTirsRecus = nbTirsRecus+1;
			return true;
			}	
		
		return false;
	}
	
	public boolean recoitTir(Coordonnee c) {
		if (!estDansGrille(c)) return false;
		if (!ajouteDansTirsRecus(c)) return false;
				
		for (int i = 0; i < nbNavires; i++) {
			if (navires[i].recoitTir(c))return true;
		}
		
		return false;
	}
	
	public boolean estTouche(Coordonnee c) {
		for (int i = 0; i < nbNavires; i++){
			if (navires[i].estTouche(c)){
				return true;
			}
		}
		return false;
	}
	
	public boolean estALEau(Coordonnee c) {
		// 1. Vérifier si un tir a été reçu
	    boolean tirRecu = estDansTirsRecus(c);

	   // 2. Vérifier si un navire a été touché
	    boolean navireTouche = estTouche(c);

	    // 3. Vérifier si le tir est à l'eau
	    if (tirRecu && !navireTouche) {
	    	return true;
	    }
		
	    return false;

	}
	
	public boolean estCoule(Coordonnee c) {
		for (int i =0; i < nbNavires; i++) {
			// 1. Vérifier si le navire est touché en c
			boolean navireTouche = navires[i].estTouche(c);

			// 2. Vérifier si le navire est coulé
			boolean navireCoule = navires[i].estCoule();
					
			if (navireTouche && navireCoule) {
				return true;
		    }
		}
		
		return false;
	}
	
	public boolean perdu() {
		for (int i = 0; i < nbNavires; i++) {
			if (!navires[i].estCoule()) {
				return false;
			}
		}
		return true;	

	}
	


	//Nouvelle méthode

	public boolean contientNavire(Coordonnee c) {
		for (int i = 0; i < nbNavires; i++){
			if (navires[i].contient(c)){
				return true;
			}
		}
		return false;
	}
	
}
package batailleNavale;

public class Coordonnee implements Comparable<Coordonnee> {
	private int ligne;
	private int colonne;
	
	// Constructeurs
	public Coordonnee(int ligne, int colonne) {
		// Pas de cordonnées négatives ou nulles
		if (ligne < 0 || colonne < 0 ) {
			throw new IllegalArgumentException("les cordonnées ne peuvent "
					+ "pas avoir des valeurs négatives !");
		}
		// Pas de cordonnées qui dépassent 26
				if (ligne > 25 || colonne > 25 ) {
					throw new IllegalArgumentException("les cordonnées ne peuvent "
							+ "pas dépasser 25 !");
				}
		// Initialiser	(le premier est un programmeur)	
		this.ligne = ligne ;
		this.colonne = colonne; 
		
	}
	
	public Coordonnee(String s) {
		if (s == null || s.length() < 2)
		    throw new IllegalArgumentException("Coordonnée incomplète");
		// On récupére la lettre qui représente les colonnes
		char colLettre = s.charAt(0);
		// On convertie la lettre en indice Java (pas besoin de -1)
		int j = colLettre - 'A';  
		// Exception premier caractére n'est pas une lettre majuscule
		if (j > 25 || j < 0 ) {
			throw new IllegalArgumentException("Le premier caractère doit être une lettre en majuscule");
		}
		
		// On récupère la valeur numérique de la ligne
		int i = Integer.valueOf(s.substring(1)); 
		// Pas de cordonnées négatives 
			if (i <= 0 || i > 26) {
				throw new IllegalArgumentException("les cordonnées ne peuvent "
						+ "pas avoir des valeurs nulles, négatives ou très grandes !");
			}
		// Initialisation
		this.ligne = i - 1;
		this.colonne = j;
	}
	
	// Méthodes
	public String toString() {
		//Retourne une String exprimant this dans le système 
		//de coordonnée de la bataille navale
			// Recuperer lettre de colonne
		char colonne = (char) (this.colonne + 'A');
		// Renvoyer String de forme "C12"
		return "" + colonne + (this.ligne + 1); 
	}
	
	public int getLigne() {
		// Accesseur en lecture pour l'indice de ligne (indice Java)
		return this.ligne;
	}
	
	public int getColonne() {
		//Accesseur en lecture pour l'indice de colonne ((indice Java)
		return this.colonne;
	}
	
	public boolean equals(Object obj) {
		// Retourne true si et seulement si this est équivalent à obj
		if(obj instanceof Coordonnee 
				&& this.ligne == ((Coordonnee)obj).ligne
				&& this.colonne == ((Coordonnee)obj).colonne) 
			return true;
		// Pas equivalents
		else return false; 
	}
	
	public boolean voisine(Coordonnee c) {
		// Retourne true si et seulement si this est une coordonnée voisine de c
		// Verticallement (même indice de colonne)
		if (this.colonne == c.colonne && 
				(this.ligne == c.ligne + 1 || this.ligne == c.ligne - 1))
			{return true;}
		// Horizontalement (même indice de ligne)
		else if (this.ligne == c.ligne && 
				(this.colonne == c.colonne + 1 || this.colonne == c.colonne - 1))
			{return true;}
		// Pas voisins
		else return false; 
	}
	
	public int compareTo(Coordonnee c) {
		// Retourne le résultat de la comparaison de this et de c
		// Comparaison 
			// même ligne 
		if (this.ligne == c.ligne) {
			return this.colonne - c.colonne;
		}
			//lignes différentes
		else {
			return this.ligne - c.ligne;
		}
	}
}

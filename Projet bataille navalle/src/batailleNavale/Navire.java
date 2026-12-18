package batailleNavale;

public class Navire {
	
	private Coordonnee debut;
	private Coordonnee fin;
	private Coordonnee[] partiesTouchees;
	private int nbTouchees;
	
	public Navire(Coordonnee debut, int longueur, boolean estVertical) { //si true le bateau est à la verticale sinon il est à l'horizontale
		if (longueur<1 || longueur>10) //le navire n'est pas d'une logueur acceptable
			throw new IllegalArgumentException();
		if (debut.getLigne()>25 || debut.getColonne()>25) //le navire est en dehors de la grille
			throw new IllegalArgumentException();
		
		this.debut=debut;
		if (estVertical) {
			if (debut.getLigne()+longueur-1>25) //le navire est en dehors de la grille
				throw new IllegalArgumentException();
			this.fin = new Coordonnee(debut.getLigne()+longueur-1,debut.getColonne()); //on considére que l'indice de fin est sous l'indice de début
		}
		else {
			if (debut.getColonne()+longueur-1>25) //le navire est en dehors de la grille
				throw new IllegalArgumentException();
			this.fin = new Coordonnee(debut.getLigne(),debut.getColonne()+longueur-1); //on considére que l'indice de fin est à droite de l'indice de début
		}
		this.nbTouchees=0;
		this.partiesTouchees = new Coordonnee[longueur];
		// ajouter "collisions"
	}
	
	public String toString() {
		
		// Longueur du navire : Si le navire est vertical = fin de la colonne - le début de la colonne + 1 ; Si horizontal = fin de la ligne - le début de la ligne + 1.
		int longueur = (fin.getColonne() - debut.getColonne()) + (fin.getLigne() - debut.getLigne()) + 1;
		
		// Orientation du navire : Si les indices de fin et de début sont équivalent sur une même ligne, le navire est horizontal, s'ils sont équivalent sur une même colonnes, le navire est horizontal.
		String orientation = "";
			if (fin.getLigne() == debut.getLigne()){
				orientation = "horizontal";
			}
			else if (fin.getColonne() == debut.getColonne()) {
				orientation = "vertical";
			}
		
		return "Navire(" + debut + ", " + longueur + ", " + orientation +")";
	}
	// Accesseur en lecture du debut du navire
	public Coordonnee getDebut() {
		return this.debut;
	}
	// Accesseur en lecture de la fin du navire
	public Coordonnee getFin() {
		return this.fin;
	}
	public boolean contient(Coordonnee c) {
		if (c.getLigne()>25 || c.getColonne()>25) //c est en dehors de la grille
			throw new IllegalArgumentException();
		if (debut.getColonne()==fin.getColonne()) // le bateau est à la verticale
			return (c.getColonne()==debut.getColonne() && c.getLigne()>= debut.getLigne() && c.getLigne() <=fin.getLigne()); //c est dans la bonne colonne et est compris entre debut et fin
		else // le bateau est à l'horizontale
			return (c.getLigne()==debut.getLigne() && c.getColonne()>= debut.getColonne() && c.getColonne() <=fin.getColonne()); //c est dans la bonne ligne et est compris entre debut et fin
	}
	public boolean touche(Navire n) {
		int n1cd = debut.getColonne();
		int n1cf = fin.getColonne();
		int n1ld = debut.getLigne();
		int n1lf = fin.getLigne();
		int n2cd = n.debut.getColonne();
		int n2cf = n.fin.getColonne();
		int n2ld = n.debut.getLigne();
		int n2lf = n.fin.getLigne();
		// quand touche sur ligne et chevauche sur colonne ou quand touche sur colonne et chevauche sur ligne
		return (((n1cf >= n2cd && n1cd <= n2cf)&&(n1ld == n2lf + 1 || n2ld == n1lf + 1))||((n1lf >= n2ld && n1ld <= n2lf)&&(n1cd == n2cf + 1 || n2cd == n1cf + 1)));
	}
	public boolean chevauche(Navire n) {
		int n1cd = debut.getColonne();
		int n1cf = fin.getColonne();
		int n1ld = debut.getLigne();
		int n1lf = fin.getLigne();
		int n2cd = n.debut.getColonne();
		int n2cf = n.fin.getColonne();
		int n2ld = n.debut.getLigne();
		int n2lf = n.fin.getLigne();
		// quand chevauche sur ligne et chevauche sur colonne
		return ((n1cf>=n2cd && n1cd<=n2cf) && (n1lf>=n2ld && n1ld<=n2lf));
	}
	// Retourne true si et seulement si this contient c
		public boolean recoitTir(Coordonnee c) {
			
			if (estTouche(c)) return true;
			
			if (this.contient(c)) {
				partiesTouchees[nbTouchees] = c;
				nbTouchees ++;
				return true;
			}
			else {
				return false;
			}
					
		}
		
		// Retourne true si et seulement si this a été touché par un tir en c.
		// On parcours l'ensembles des cases touchées (nbTouchees) ; On compare chaque case du tab partiesTouchees à c ; Si c apparait alors true, sinon false.
		public boolean estTouche(Coordonnee c) {
			
			for (int i = 0; i < nbTouchees; i++) {
				if (partiesTouchees[i].equals(c)) {
					return true;
				}
			}
			return false;
				
		}
		
		// Retourne true si et seulement si this a au moins une partie touchée.
		// Si le nombre de partie touchées du navire est supérieur ou égal à 1, on retourne true, sinon false.
		public boolean estTouche() {
			if (this.nbTouchees >= 1) {
				return true;
			}
			else return false;
		}
		
		// Retourne true si et seulement si this est coulé, c'est-à-dire que toutes ses parties ont été touchées.
		// On récupère l'ensemble des cases du navire qui corresponde à la taille du tableau ; on les compares aux cases réelemnt touchées ; si les deux sont égaux c'est que toutes les cases du navire ont été touchées, il est donc coulé.
		public boolean estCoule() {
			if (partiesTouchees.length == nbTouchees) {
				return true;
			}
			else return false;
		}
}
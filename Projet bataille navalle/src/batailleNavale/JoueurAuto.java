package batailleNavale;

public class JoueurAuto extends JoueurAvecGrille {
	
	// Attributs
	private Coordonnee[] attaquesMenees; // Regroupe les coordonnées où des tirs ont été effectués
	private Coordonnee[] attaquesReussies; // Représente le nombre de tir qui ont touché
	private Coordonnee[] casesExclues;
	private int[] taillesNaviresRestants;
	private int nbAttaquesMenees; // Représente le nombre de tir effectué
	private int nbAttaquesReussies;
	private int nbCasesExclues;
	private int difficulte = 1;
	private int taille = getTailleGrille();
	
	// Constructeurs
	public JoueurAuto(GrilleNavale g, String nom) {
		super(g, nom);
		
		this.attaquesMenees = new Coordonnee[taille * taille];
		this.attaquesReussies = new Coordonnee[taille * taille];
		this.casesExclues = new Coordonnee[taille * taille];
		this.taillesNaviresRestants = g.getTaillesNavires();
		this.nbAttaquesMenees = 0;
		this.nbAttaquesReussies = 0;
		this.nbCasesExclues = 0;
	}
	public JoueurAuto(GrilleNavale g) {
		super(g);
		
		this.attaquesMenees = new Coordonnee[taille * taille];
		this.attaquesReussies = new Coordonnee[taille * taille];
		this.casesExclues = new Coordonnee[taille * taille];
		this.taillesNaviresRestants = g.getTaillesNavires();
		this.nbAttaquesMenees = 0;
		this.nbAttaquesReussies = 0;
		this.nbCasesExclues = 0;
	}
	public JoueurAuto(GrilleNavale g, String nom, int difficulte) {
		this(g, nom);
		if (difficulte < 1 || difficulte > 9) {
			throw new IllegalArgumentException("Ce niveau n'existe pas, choisir une difficulte entre 1 et 9");	
			}
		this.difficulte = difficulte;
	}

	// Méthodes
	private boolean estDansAttaquesMenees(Coordonnee c) {
		for (int i = 0; i < nbAttaquesMenees; i++) {
			if (c.equals(attaquesMenees[i])) return true;
		}
		return false;
	}
	private boolean estDansGrille(Coordonnee c) {
		if (c.getLigne() >= 0 && c.getLigne()<taille && 
			c.getColonne() >= 0 && c.getColonne() <taille) {
			return true;
		}
		return false;
	}
	private boolean estDansCasesExclues(Coordonnee c) {
		for (int i = 0; i < nbCasesExclues; i++) {
			if (c.equals(casesExclues[i])) return true;
		}
		return false;
	}
	private boolean estAttaquePossible(Coordonnee c) {
		if (c==null) return false;
		
		if (estDansAttaquesMenees(c)) return false;
		else if (!estDansGrille(c)) return false;
		else if (difficulte > 3 && estDansCasesExclues(c)) return false;
		return true;
	}
	private boolean peutContenirNavire(Coordonnee c) {

		int longueurMax = taillesNaviresRestants[0];

		for (int n = 1; n < taillesNaviresRestants.length; n++) {
			if (longueurMax < taillesNaviresRestants[n]) longueurMax = taillesNaviresRestants[n];
		}
		
		if (!estAttaquePossible(c)) return false;
		
		int ligne = c.getLigne();
		int colonne = c.getColonne();
		
		int nbDessus = 0;
		int nbDessous = 0;
		int nbDroite = 0;
		int nbGauche = 0;
		
		for (int i = 1; i < longueurMax; i++) {
			Coordonnee suite = creerCoordonnee((ligne+i), colonne);
			if (estAttaquePossible(suite)) nbDessous++;
			else break;
		}
		
		for (int i = 1; i < longueurMax; i++) {
			Coordonnee suite = creerCoordonnee((ligne-i), colonne);
			if (estAttaquePossible(suite)) nbDessus++;
			else break;
		}
		
		for (int i = 1; i < longueurMax; i++) {
			Coordonnee suite = creerCoordonnee(ligne, (colonne+i));
			if (estAttaquePossible(suite)) nbDroite++;
			else break;
		}
		
		for (int i = 1; i < longueurMax; i++) {
			Coordonnee suite = creerCoordonnee(ligne, (colonne-i));
			if (estAttaquePossible(suite)) nbGauche++;
			else break;
		}
		
		int longueurVerticaleDispo = nbDessus + nbDessous + 1;
		int longueurHorizontaleDispo = nbDroite + nbGauche + 1;
		
		if (longueurVerticaleDispo >= longueurMax || longueurHorizontaleDispo >= longueurMax) return true;
		return false;
	}
	private void ajouteCaseExclue(Coordonnee c) {
		if (c==null) return;
		
		if (estDansGrille(c) && !estDansCasesExclues(c) &&!estDansAttaquesMenees(c)) {
			casesExclues[nbCasesExclues] = c;
			nbCasesExclues += 1;
		}
	}
	private void exclureCasesAdjacentes(Coordonnee c) {
		int ligne = c.getLigne();
		int colonne = c.getColonne();
		for (int i = -1; i != 2; i++) {
			for (int j = -1; j != 2; j++) {
				if (i != 0 && j != 0) continue;
				Coordonnee adjacent = creerCoordonnee((ligne+i),(colonne+j));
				ajouteCaseExclue(adjacent);
			}
		}
	}
	private boolean estPlacementPossible(Coordonnee debut, int longueur, boolean estVertical) {
		int ligne = debut.getLigne();
		int colonne = debut.getColonne();
		
		for (int i =0; i<longueur; i++) {
			
			Coordonnee c;
			
			if (estVertical) c = creerCoordonnee(ligne+i, colonne);
			else c = creerCoordonnee(ligne, colonne+i);
			
			if (!estAttaquePossible(c)) return false;
		}
		
		return true;
	}
	private void ajouteScorePlacement(int[][] score, Coordonnee debut, int longueur, boolean estVertical) {
		
		if (!estPlacementPossible(debut, longueur, estVertical)) return;
		
		int ligne = debut.getLigne();
		int colonne = debut.getColonne();
		
		for (int i = 0; i < longueur; i++) {
			
			if (estVertical) score[ligne+i][colonne]++;
			else score[ligne][colonne+i]++;
		}
		
	}
	private Coordonnee creerCoordonnee(int ligne, int colonne) {
		if (ligne < 0 || ligne >= taille ||
		        colonne < 0 || colonne >= taille) {
		        return null;
		    }

		    return new Coordonnee(ligne, colonne);
	}
	private Coordonnee attaqueStrategique() {
		double[][] proba = new double[taille][taille];
		Coordonnee meilleureAttaque = null;
		
		for (int i = 0; i < taillesNaviresRestants.length ; i++) {
			if (taillesNaviresRestants[i]==0) continue;
			
			int[][] score = new int[taille][taille];
			int nbPlacementsPossibles = 0;
			
			for (int j = 0; j < taille; j++) {
				for (int k = 0; k < taille; k++) {
					Coordonnee debut = new Coordonnee(j, k);
					if (estPlacementPossible(debut, taillesNaviresRestants[i], true)) {
						ajouteScorePlacement(score, debut, taillesNaviresRestants[i], true);
						nbPlacementsPossibles +=1;
					}
					
					if (estPlacementPossible(debut, taillesNaviresRestants[i], false)) {
						ajouteScorePlacement(score, debut, taillesNaviresRestants[i], false);
						nbPlacementsPossibles +=1;
					}
					
				}
			}
			
			if (nbPlacementsPossibles == 0) {
			    throw new IllegalStateException("Aucun placement possible trouvé");
			}

			for (int j = 0; j < taille; j++) {
			    for (int k = 0; k < taille; k++) {

			        double probaNavire = (double) score[j][k] / nbPlacementsPossibles;

			        proba[j][k] = 1 - (1 - proba[j][k]) * (1 - probaNavire);

			    }
			}
		}
		
		double ecartMin = Double.MAX_VALUE;
		double meilleureProba = 0;

		for (int j = 0; j < taille; j++) {
		    for (int k = 0; k < taille; k++) {

		        Coordonnee c = new Coordonnee(j, k);

		        if (!estAttaquePossible(c)) continue;
		        if (proba[j][k] == 0) continue;

		        double ecart = Math.abs(proba[j][k] - 0.5);

		        if (ecart < ecartMin || (ecart == ecartMin && proba[j][k] > meilleureProba)) {
		            ecartMin = ecart;
		            meilleureProba = proba[j][k];
		            meilleureAttaque = c;
		        }
		    }
		}

		if (meilleureAttaque != null) return meilleureAttaque;

		throw new IllegalStateException("Aucune attaque possible trouvée");
	}
	
	// Différentes Stratégies
	
		// Niveau 1 : Attaque aléatoire sans doublons	
		private Coordonnee attaqueNiv1() {
	
				Coordonnee attaqueNiv1;
				
				do {
					int ligne = (int) (Math.random()*taille);
					int colonne = (int) (Math.random()*taille);
					attaqueNiv1 = new Coordonnee(ligne, colonne);
				} while(!estAttaquePossible(attaqueNiv1));	
				
				return attaqueNiv1;
		}
		
		// Niveau 2 : Attaque aléatoire puis recherche ciblé si touché		
		private Coordonnee attaqueNiv2() {
			
			Coordonnee attaqueNiv2;
			Coordonnee attaquePrec;
			
			for (int i = nbAttaquesReussies-1; i >= 0; i--) {	
				attaquePrec = attaquesReussies[i];
				int colonne = attaquePrec.getColonne();
				int ligne = attaquePrec.getLigne();
				
				Coordonnee dessus = creerCoordonnee((ligne-1), colonne);
				Coordonnee droite = creerCoordonnee(ligne, (colonne+1));
				Coordonnee dessous = creerCoordonnee((ligne+1), colonne);
				Coordonnee gauche = creerCoordonnee(ligne, (colonne-1));
				
				
				if (estAttaquePossible(dessus)) {
					attaqueNiv2 = dessus;
					return attaqueNiv2;
		
				}
				
				else if (estAttaquePossible(droite)) {
					attaqueNiv2 = droite;
					return attaqueNiv2;
				}
				
				else if (estAttaquePossible(dessous)) {
					attaqueNiv2 = dessous;
					return attaqueNiv2;
				}
				
				else if(estAttaquePossible(gauche)) {
					attaqueNiv2 = gauche;
					return attaqueNiv2;
				}
			}
			if(difficulte == 5) attaqueNiv2 = attaqueNiv5();
			else if(difficulte == 6) attaqueNiv2 = attaqueNiv6();
			else attaqueNiv2 = attaqueNiv1();
			return attaqueNiv2;
		
		}

		// Niveau 3 : Attaque aléatoire puis dès deux case touchée comprend sens du navire
		private Coordonnee attaqueNiv3() {
			
			Coordonnee attaqueNiv3 = null;
			
			int ligneMin = attaquesReussies[0].getLigne();
			int ligneMax = attaquesReussies[0].getLigne();
			int colonneMin = attaquesReussies[0].getColonne();
			int colonneMax = attaquesReussies[0].getColonne();
			
			for (int i = 0; i < nbAttaquesReussies; i++) {
				if (attaquesReussies[i].getLigne() < ligneMin) ligneMin = attaquesReussies[i].getLigne();
				if (attaquesReussies[i].getLigne() > ligneMax) ligneMax = attaquesReussies[i].getLigne();
				if (attaquesReussies[i].getColonne() < colonneMin) colonneMin = attaquesReussies[i].getColonne();
				if (attaquesReussies[i].getColonne() > colonneMax) colonneMax = attaquesReussies[i].getColonne();
			}
			
			if (colonneMin == colonneMax) {
				Coordonnee dessus = creerCoordonnee((ligneMin-1), colonneMin);
				Coordonnee dessous = creerCoordonnee((ligneMax+1), colonneMax);
				
				if (estAttaquePossible(dessus)) {
					attaqueNiv3 = dessus;
				}
				
				else if (estAttaquePossible(dessous)) {
					attaqueNiv3 = dessous;
				}
				
			}
			
			else if (ligneMin == ligneMax) {
				Coordonnee droite = creerCoordonnee(ligneMax, (colonneMax+1));
				Coordonnee gauche = creerCoordonnee(ligneMin, (colonneMin-1));
			
				if (estAttaquePossible(droite)) {
					attaqueNiv3 = droite;
				}
				
				else if(estAttaquePossible(gauche)) {
					attaqueNiv3 = gauche;
				}
			}

			if (attaqueNiv3 != null) return attaqueNiv3;
			else return attaqueNiv2();
		}
		
		// Niveau 4 : Attaque aléatoire en fonction des cases restantes disponibles dès le premier bateau coulé
			// Identique à Niv1, estAttaquePossible gère la différence
		
		// Niveau 5 : Attaque logique selon le plus gros bateau restant
		private Coordonnee attaqueNiv5() {
			
			Coordonnee attaqueNiv5;
			int longueurNavMax = taillesNaviresRestants[0];
			
			for (int n = 1; n < taillesNaviresRestants.length; n++) {
				if (longueurNavMax < taillesNaviresRestants[n]) longueurNavMax = taillesNaviresRestants[n];
			}
				
			for (int i = 0; i < taille; i++) {
				for (int j = 0; j < taille; j++) {
					if ((i%longueurNavMax) == (j%longueurNavMax)) {
					attaqueNiv5 = new Coordonnee(j, i);
						if (estAttaquePossible(attaqueNiv5)) {
							return attaqueNiv5;
						}
					}

				}
			}
			
			throw new IllegalStateException("Aucune attaque possible trouvée");
		
		}
		
		// Niveau 6 : Attaque logique avancée (vérifie si le bateau peut tenir)
		private Coordonnee attaqueNiv6() {
			Coordonnee attaqueNiv6;
			int longueurNavMax = taillesNaviresRestants[0];
			
			for (int n = 1; n < taillesNaviresRestants.length; n++) {
				if (longueurNavMax < taillesNaviresRestants[n]) longueurNavMax = taillesNaviresRestants[n];
			}
			
			for (int i = 0; i < taille; i++) {
				for (int j = 0; j < taille; j++) {
					if ((i%longueurNavMax) == (j%longueurNavMax)) {
					attaqueNiv6 = new Coordonnee(j, i);
						if (estAttaquePossible(attaqueNiv6) && peutContenirNavire(attaqueNiv6)) {
							return attaqueNiv6;
						}
					}

				}
			}
			
			throw new IllegalStateException("Aucune attaque possible trouvée");
		
		}
		
		// Niveau 8 : Probabilité de placements
		private Coordonnee attaqueNiv8() {
			
			System.out.println("Taille grille : " + taille);
			System.out.println("Navires restants : " + java.util.Arrays.toString(taillesNaviresRestants));
			
			int[][] score = new int[taille][taille];
			Coordonnee attaqueNiv8 = null;
			
			for (int n = 0; n < taillesNaviresRestants.length; n++) {
				if (taillesNaviresRestants[n]==0) continue;
				
				for (int i = 0; i < taille; i++) {
					for (int j = 0; j < taille; j++) {
						Coordonnee debut = new Coordonnee (i, j);
						ajouteScorePlacement(score, debut, taillesNaviresRestants[n], true);
						ajouteScorePlacement(score, debut, taillesNaviresRestants[n], false);
					}
				}
			}
			
			if (nbAttaquesReussies ==1) {
				return attaqueCibleNiv8(score);
			}
			
			int scoreMax = 0;
			
			for (int i = 0; i < taille; i++) {
				for (int j = 0; j < taille; j++) {
					if (score[i][j]>scoreMax) {
						scoreMax = score[i][j];
						attaqueNiv8 = new Coordonnee(i, j);
					}
				}
			}
			
			if (attaqueNiv8!= null) return attaqueNiv8;
			else throw new IllegalStateException("Aucune attaque possible trouvée");
		
		}
		
		private Coordonnee attaqueCibleNiv8(int[][] score) {
			
			Coordonnee attaqueCibleNiv8 = null;
			Coordonnee attaquePrec = attaquesReussies[nbAttaquesReussies-1];
			
			int colonne = attaquePrec.getColonne();
			int ligne = attaquePrec.getLigne();
				
			Coordonnee dessus = creerCoordonnee((ligne-1), colonne);
			Coordonnee droite = creerCoordonnee(ligne, (colonne+1));
			Coordonnee dessous = creerCoordonnee((ligne+1), colonne);
			Coordonnee gauche = creerCoordonnee(ligne, (colonne-1));
			
			int scoreMax = -1;
				
			 if (estAttaquePossible(dessus) && score[ligne-1][colonne] > scoreMax) {
			        scoreMax = score[ligne-1][colonne];
			        attaqueCibleNiv8 = dessus;
			    }

			    if (estAttaquePossible(droite) && score[ligne][colonne+1] > scoreMax) {
			        scoreMax = score[ligne][colonne+1];
			        attaqueCibleNiv8 = droite;
			    }

			    if (estAttaquePossible(dessous) && score[ligne+1][colonne] > scoreMax) {
			        scoreMax = score[ligne+1][colonne];
			        attaqueCibleNiv8 = dessous;
			    }

			    if (estAttaquePossible(gauche) && score[ligne][colonne-1] > scoreMax) {
			        scoreMax = score[ligne][colonne-1];
			        attaqueCibleNiv8 = gauche;
			    }

			    if (attaqueCibleNiv8 != null) return attaqueCibleNiv8;
			    return attaqueNiv2();
			}

		// Niveau 7 : Attaque stratégie réduisant le plus de possiblité
			// Pas besoin de méthode
		
		// Niveau 9 : Niveau Triche
		private Coordonnee attaqueNiv9() {
			
			Joueur adversaire = getAdversaire();
			if (!(adversaire instanceof JoueurAvecGrille)) {
		        throw new IllegalStateException("Impossible de récupérer la grille adverse");
		    }

		    JoueurAvecGrille adversaireAvecGrille = (JoueurAvecGrille) adversaire;

		    GrilleNavale grilleAdv = adversaireAvecGrille.getGrille();
		
		    Coordonnee[] navAdv = new Coordonnee[taille*taille];
		    int nbCaseNavAdv = 0;
		  
		    for (int i = 0; i < taille; i++) {
		    	for (int j = 0; j < taille; j++) {
		    		
		    		Coordonnee temp = new Coordonnee(i,j);
		    		if(grilleAdv.contientNavire(temp) && estAttaquePossible(temp)) {
		    			
		    			navAdv[nbCaseNavAdv] = temp;
		    			nbCaseNavAdv += 1;
		    		}
		    	}
		    }
		    Coordonnee attaqueNiv9 = null;
		    
		    if (nbCaseNavAdv == 0) {
		        throw new IllegalStateException("Aucune attaque possible trouvée");
		    }
		    
		    int indice = (int) (Math.random()*nbCaseNavAdv);
		    attaqueNiv9 = navAdv[indice];
		
		    return attaqueNiv9;
		}
		
	// Choix de la stratégie :
	public Coordonnee choixAttaque() {
		
		Coordonnee attaque;
		
		if (difficulte == 1) {
			attaque = attaqueNiv1();
		}
		
		else if (difficulte == 2) {
			if (nbAttaquesReussies > 0) attaque = attaqueNiv2();
			else attaque = attaqueNiv1();
		}
		
		else if (difficulte == 3 || difficulte == 4) {
			if (nbAttaquesReussies > 1) attaque = attaqueNiv3();
			else if (nbAttaquesReussies == 1) attaque = attaqueNiv2();
			else attaque = attaqueNiv1();
		}
		
		else if (difficulte == 5) {
			if (nbAttaquesReussies > 1) attaque = attaqueNiv3();
			else if (nbAttaquesReussies == 1) attaque = attaqueNiv2();
			else attaque = attaqueNiv5();
		}
		
		else if (difficulte == 6) {
			if (nbAttaquesReussies > 1) attaque = attaqueNiv3();
			else if (nbAttaquesReussies == 1) attaque = attaqueNiv2();
			else attaque = attaqueNiv6();
		}
		
		else if (difficulte == 8) {
			if (nbAttaquesReussies > 1) attaque = attaqueNiv3();
			else attaque = attaqueNiv8();
		}
		
		else if (difficulte == 7) {
			if (nbAttaquesReussies > 1) attaque = attaqueNiv3();
			else if (nbAttaquesReussies == 1) attaque = attaqueNiv2();
			else attaque = attaqueStrategique();
		}
		else if (difficulte == 9) {
			attaque = attaqueNiv9();
		}
		
		else {
			throw new UnsupportedOperationException("Niveau non implémenté");
		}
		
		attaquesMenees[nbAttaquesMenees] = attaque;
		nbAttaquesMenees += 1;
			
		return attaque;	
		
	}
	
	protected void retourAttaque(Coordonnee c, int etat) {
		if (difficulte == 9) return;
		
		if (etat == TOUCHE) {
			attaquesReussies[nbAttaquesReussies] = c;
			nbAttaquesReussies += 1;
		}
		
		else if (etat == COULE || etat == GAMEOVER) {
			attaquesReussies[nbAttaquesReussies] = c;
			nbAttaquesReussies += 1;
			for (int i = 0; i < nbAttaquesReussies; i++)
				exclureCasesAdjacentes(attaquesReussies[i]);
			for (int i = 0; i < taillesNaviresRestants.length; i++) {
				if (nbAttaquesReussies == taillesNaviresRestants[i]) {
					taillesNaviresRestants[i] = 0;
					break;
				}
			}
			nbAttaquesReussies = 0;
		}
		

	}
	
	protected void retourDefense(Coordonnee c, int etat) {
		//if (etat == TOUCHE) System.out.println("Un navire a été touché en " + c);
		
		//else if (etat == COULE) System.out.println("Un navire a été coulé");

		//else if (etat == GAMEOVER) System.out.println("Tous vos navires ont été coulés : Game Over");
		
		//else if (etat == A_L_EAU) System.out.println("Un tir a été effectué en " + c + " mais n'a touché aucun de vos navires");
	}
}
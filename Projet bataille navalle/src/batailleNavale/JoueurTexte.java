package batailleNavale;

import java.util.Scanner;

public class JoueurTexte extends JoueurAvecGrille  {
	private Scanner sc; 
	 
	public JoueurTexte(GrilleNavale g, String nom) {
		super(g, nom);									// 1. Appeler le constructeur de la classe mère
		Scanner clavier = new Scanner(System.in);		// 2. Créer un Scanner connecté à System.in
	    this.sc 		= clavier; 						// 3. Affecter le Scanner à l'attribut sc
	} 
	public JoueurTexte(GrilleNavale g)  {
		super(g);
		this.sc = new Scanner(System.in);
	} 
	@Override
	protected void retourAttaque(Coordonnee c, int etat) {
		String position = c.toString();					 // 1. Convertir la coordonnée en chaîne
		String message = null;
		switch (etat) {
		case TOUCHE:
            message = position + " : Touché !";
            break;
        case COULE:
            message = position + " : Coulé !";
            break;
        case A_L_EAU:
            message = position + " : À l'eau !";
            break;
        case GAMEOVER:
            message = position + " : Tu as gagné !";
            break;
        default:
            message = "État inconnu";
    }
		System.out.println(message);					// l'affichage à la console
	} 
	@Override
	protected void retourDefense(Coordonnee c, int etat) {
		String position = c.toString();
		String message;
		switch (etat) {
		case TOUCHE:
            message = position + " : Ton navire est touché ! !";
            break;
        case COULE:
            message = position + " : Ton navire est Coulé !";
            break;
        case A_L_EAU:
            message = position + " : Le tir est dans l'eau !";
            break;
        case GAMEOVER:
            message = position + " : Tu as perdu !";
            break;
        default:
            message = "État inconnu";
    }
		System.out.println(message);					// l'affichage à la console
	} 
	@Override
	public Coordonnee choixAttaque() {
		System.out.println("Saisir une coordonnée à attaquer : ");
		String saisie = this.sc.next();
		Coordonnee c = new Coordonnee(saisie);
		return c;
	}
	
	// 
	
}

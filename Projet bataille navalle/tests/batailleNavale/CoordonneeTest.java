package batailleNavale;

public class CoordonneeTest {

	public CoordonneeTest() {
		// TODO Auto-generated constructor stub
	}

	public static void testeConst() {
		Coordonnee c1 = new Coordonnee(4, 7);
		if (c1.getColonne() != 7)
			System.out.println("ligne non correctement initialisée");
		if (c1.getLigne() != 4)
			System.out.println("colonne non correctement initialisée");
		// Test toString()
		System.out.println("Voir si c1 et c3 = H5");
		System.out.println("c1 = " + c1.toString());
		Coordonnee c3 = new Coordonnee("H5");
		System.out.println("c3 = " + c3.toString());


		try {
			Coordonnee c2 = new Coordonnee(-1, 3);
			System.out.println("Exception nombre négatif non déctectée.");
		} catch (IllegalArgumentException e) {
			System.out.println("Exception nombre négatig correctement levée : ");
			System.out.println(e);
		}

	}
	
	public static void testConst2() {
		Coordonnee c2 = new Coordonnee("C12");
		if (c2.getColonne() != 2)
			System.out.println("ligne non correctement initialisée");
		if (c2.getLigne() != 11)
			System.out.println("colonne non correctement initialisée");
		System.out.println(c2.toString());
		try {
			Coordonnee c3 = new Coordonnee("C-3");
			System.out.println("Exception nombre négatif non déctectée.");
		}catch(IllegalArgumentException e){
			System.out.println("Exception n négatif correctement levée");
			System.out.println(e);
		}
		try {
			Coordonnee c4 = new Coordonnee("b5");
			System.out.println("Exception lettre non majiscule non déctectée.");
			System.out.println(c4.toString());
		} catch (IllegalArgumentException e) {
			System.out.println("Exception correctement levée : ");
			System.out.println(e);
		}
	}
		
	public static void testVoisine() {
		Coordonnee c1 = new Coordonnee("C12");
		Coordonnee c2 = new Coordonnee("C11");
		if(c1.voisine(c2)) {
			System.out.println("Methode voisine fonctionne même colonne");
		}
		Coordonnee c3 = new Coordonnee("D11");
		Coordonnee c4 = new Coordonnee("C11");
		if(c3.voisine(c4)) {
			System.out.println("Methode voisine fonctionne même ligne");
		}
		Coordonnee c5 = new Coordonnee("C12");
		Coordonnee c6 = new Coordonnee("A4");
		if(! c5.voisine(c6)) {
			System.out.println("Methode voisine fonctionne coordonnées pas voisines");
		}
	}
		
	public static void testEquals() {
		Coordonnee c1 = new Coordonnee("C12");
		Coordonnee c2 = new Coordonnee("C12");
		if(c1.equals(c2)) {
			System.out.println("Methode equals() fonctionne ");
		}

	}

	public static void main(String[] args) {
		// Test contructeur Coordonnee(int ligne, int colonne)
		System.out.println("*****Test Constructeur 1 et geters *****");
		testeConst();
		System.out.println("*****Test Constructeur 2 et geters *****");
		testConst2();
		System.out.println("*****Test Methode voisine *****");
		testVoisine();
		System.out.println("*****Test Methode equals *****");
		testEquals();
	}

}

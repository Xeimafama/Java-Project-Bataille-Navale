package batailleNavale;

public class NavireTest {

	public NavireTest() {
	}
	
	public static void testConst() {
		//Premier navire
		Coordonnee debut1 = new Coordonnee(0, 0);
		Navire navire1 = new Navire(debut1, 2, true );

		if(!(navire1.getDebut()).equals(debut1)) {
			System.out.println("Coordonnées début non correctement initialisée");
		}
		else {
			System.out.println("yeeeey ! Coordonnées de début correctement initialisées!!");
		}
		// coordonnées fin attendues 
		Coordonnee fin1 = new Coordonnee(1, 0);
		if(!(navire1.getFin()).equals(fin1)) {
			System.out.println("Coordonnées fin non correctement initialisées lorsque navire vertical");
		}
		else {
			System.out.println("yeeeey ! Coordonnées de fin correctement initialisées lorsque navire vertical!!");
		}
		
		// Deuxième navire horizontal
		Coordonnee debut2 = new Coordonnee(2, 2);
		Navire navire2 = new Navire(debut2, 3, false );
		// coordonnées fin attendues 
		Coordonnee fin2 = new Coordonnee(2, 4);
		if(!(navire2.getFin()).equals(fin2)) {
			System.out.println("Coordonnées fin non correctement initialisée lorsque navire horizontal");
		}
		else {
			System.out.println("yeeeey ! Coordonnées de fin correctement initialisée lorsque navire horizontal!!");
		}
		// test toString()
		System.out.println("*****Test toString() *****");
		System.out.println("Vérifier si prochaine ligne = Navire(C3, 3, horizontal)");
		System.out.println(navire2.toString());	
		
		// test méthodes contient, touche, chevauche
		System.out.println("*****Test Méthode contient, touche, chevauche *****");
		Coordonnee testCont = new Coordonnee(2, 3);
		if (!(navire2.contient(testCont))) {
			System.out.println("test méthod contient() échoué");
		}
		else {
			System.out.println("yeeeey ! test méthod contient() succès !!");
		}
		
		// Troisième navire horizontal
		Coordonnee debut3 = new Coordonnee(1, 5);
		Navire navire3 = new Navire(debut3, 4, true );
		
		if (!(navire3.touche(navire2))) {
			System.out.println("test méthod touche() échoué");
		}
		else {
			System.out.println("yeeeey ! test méthod touche() succès !!");
		}
		// Ne se touchent pas
		if (!(navire1.touche(navire2))) {
			System.out.println("yeeeey ! test méthod touche() succès quand les navires ne se touchent pas !!");
		}
		else {
			System.out.println("test méthod touche() échoué quand les navires ne se touchent pas");
		}
		
		// Quatrième navire horizontal
		Coordonnee debut4 = new Coordonnee(4, 4);
		Navire navire4 = new Navire(debut4, 5, false );
		
		if (!(navire4.chevauche(navire3))) {
			System.out.println("test méthod chevauche() échoué");
		}
		else {
			System.out.println("yeeeey ! test méthod chevauche() succès !!");
		}
		// Ne se touchent pas
		if (!(navire1.chevauche(navire4))) {
			System.out.println("yeeeey ! test méthod chevauche() succès quand les navires ne se chevauchent pas !!");
		}
		else {
			System.out.println("test méthod touche() échoué quand les navires ne se chevauchent pas");
		}
	}

	public static void main(String[] args) {
		System.out.println("*****Test Constructeur et geters *****");
		testConst();
	}

}

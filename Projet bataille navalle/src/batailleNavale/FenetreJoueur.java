package batailleNavale;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.border.TitledBorder;

public class FenetreJoueur extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private GrilleGraphique grilleTirs;
	private GrilleNavaleGraphique grilleDefense; 

	
	//Constructor
	
	public FenetreJoueur() {
		this("Nom du joueur", 10);
	}
	
	public FenetreJoueur(String nom, int taille) {
		this(nom, taille, new int[] {5, 4, 3, 3, 2});
		
	}
	
	public FenetreJoueur(String nom, int taille, int[] tabNavire) {
		
		grilleTirs = new GrilleGraphique(taille);
		grilleDefense = new GrilleNavaleGraphique(taille);
		
		setTitle(nom);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(1, 2, 0, 0));
		
		JPanel panneauTir = new JPanel();
		panneauTir.setBorder(new TitledBorder(null, "Grille de tir", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panneauTir.setLayout(new GridLayout(0, 1, 0, 0));
		panneauTir.add(grilleTirs);
		
		contentPane.add(panneauTir);
		
		JPanel panneauDefense = new JPanel();
		panneauDefense.setBorder(new TitledBorder(null, "Grille de d\u00E9fense", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panneauDefense.add(grilleDefense.getGrilleGraphique());
		contentPane.add(panneauDefense);
		panneauDefense.setLayout(new GridLayout(1, 0, 0, 0));

		grilleDefense.placementAuto(tabNavire);
	}
		
	
	
	
	// Methodes
	// Accesseur en lecture pour grilleTirs
	public GrilleGraphique getGrilleTirs() {
		return this.grilleTirs;
	}
	
	// Accesseur en lecture pour grilleDefense
	public GrilleNavaleGraphique getGrilleDefense() {
		return this.grilleDefense;
	}
	
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FenetreJoueur frame = new FenetreJoueur();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

}

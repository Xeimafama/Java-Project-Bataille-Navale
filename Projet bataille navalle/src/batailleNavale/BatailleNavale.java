package batailleNavale;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.GridLayout;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;
import java.awt.FlowLayout;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JRadioButton;
import java.awt.BorderLayout;
import javax.swing.border.TitledBorder;
import javax.swing.ButtonGroup;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;

public class BatailleNavale {
	private Joueur joueur1, joueur2;
	private int tailleGrille;

	private void demarrerPartie() {
		new Thread() {
			public void run() {
				joueur1.jouerAvec(joueur2);
			}
		}.start();
	}

	private JFrame frame;
	private JTextField textFieldNomJ2;
	private JTextField textFieldNomJ1;
	private JTextField txtEntrezUnNumro;
	private final ButtonGroup buttonGroupJ1 = new ButtonGroup();
	private final ButtonGroup buttonGroupJ2 = new ButtonGroup();
	private JRadioButton rdJ2Gra;
	private JRadioButton rdJ2Txt;
	private JRadioButton rdJ2Aut;
	private JRadioButton rdJ1Gra;
	private JRadioButton rdJ1Txt;
	private JRadioButton rdJ1Aut;
	private JComboBox comboBoxModeJeu;
	private JComboBox comboBoxDifficultéJ1;
	private JComboBox comboBoxDifficultéJ2;
	private JLabel lblErreur;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BatailleNavale window = new BatailleNavale();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public BatailleNavale() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 772);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.SOUTH);
		panel.setLayout(new BorderLayout(0, 0));
		
		JButton btnLancerLaPartie = new JButton("Lancer la partie");
		panel.add(btnLancerLaPartie);
		
		lblErreur = new JLabel(" ");
		lblErreur.setForeground(Color.RED);
		panel.add(lblErreur, BorderLayout.NORTH);
		btnLancerLaPartie.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nomJ1 = textFieldNomJ1.getText();
				int typeJ1 = 0;
				if(rdJ1Gra.isSelected()) {
					typeJ1 = 1;
				}
				if(rdJ1Txt.isSelected()) {
					typeJ1 = 2;
				}
				if(rdJ1Aut.isSelected()) {
					typeJ1 = 3;
				}
				
				String nomJ2 = textFieldNomJ2.getText();
				int typeJ2 = 0;
				if(rdJ2Gra.isSelected()) {
					typeJ2 = 1;
				}
				if(rdJ2Txt.isSelected()) {
					typeJ2 = 2;
				}
				if(rdJ2Aut.isSelected()) {
					typeJ2 = 3;
				}
				String modeJeu = (String) comboBoxModeJeu.getSelectedItem();
				
				
				
				int [] tabNavire = new int[] {2,3,3,5};
				if (modeJeu.equals("Grille 10x10, 5 navires, tailles : 5, 4, 3, 3, 2")) {
					tailleGrille = 10;
					tabNavire = new int[] {2,3,3,4,5};
					}
				if (modeJeu.equals("Grille 10x10, 9 navires, tailles : 2, 2, 2, 2, 2, 2, 2, 2, 2")) {
					tailleGrille = 10;
					tabNavire = new int[] {2, 2, 2, 2, 2, 2, 2, 2, 2};
					}
				if (modeJeu.equals("Grille 10x10, 3 navires, tailles : 5, 5, 5")) {
					tailleGrille = 10;
					tabNavire = new int[] {5, 5, 5};
					}
				if (modeJeu.equals("Grille 15x15, 6 navires, tailles : 9, 8, 7, 5, 5, 4")) {
					tailleGrille = 15;
					tabNavire = new int[] {9, 8, 7, 5, 5, 4};
					}
				if (modeJeu.equals("Grille 20x20, 13 navires, tailles : 10, 8, 8, 6, 6, 5, 5, 4, 4, 4, 3, 3, 2")) {
					tailleGrille = 20;
					tabNavire = new int[] {10, 8, 8, 6, 6, 5, 5, 4, 4, 4, 3, 3, 2};
					}
				if (modeJeu.equals("Grille 6x6, 3 navires, tailles : 3, 2, 1")) {
					tailleGrille = 6;
					tabNavire = new int[] {3, 2, 1};
					}
				if (modeJeu.equals("Grille 5x5, 3 navires, tailles : 2, 2, 1")) {
					tailleGrille = 5;
					tabNavire = new int[] {2, 2, 1};
					}
				int difficulteJ1 = Integer.valueOf((String)comboBoxDifficultéJ1.getSelectedItem());
				int difficulteJ2 = Integer.valueOf((String)comboBoxDifficultéJ2.getSelectedItem());
				
				try {
					int tailleG = Integer.valueOf(txtEntrezUnNumro.getText());
					if (tailleG != tailleGrille) {
						System.out.println(tailleG);
						lblErreur.setText("Vous devez entrer une taille de grille qui correspond à votre mode de jeu !");
						}
					else {
						lblErreur.setText("Pas d'erreur !");
						
						if (typeJ1 == 1) {
							FenetreJoueur f1 = new FenetreJoueur(nomJ1, tailleGrille, tabNavire);
							f1.setVisible(true);
						    joueur1 = new JoueurGraphique(f1.getGrilleDefense(), f1.getGrilleTirs(), nomJ1);
						}

						if (typeJ1 == 2) {
							joueur1 = new JoueurTexte(new GrilleNavale(tailleGrille, tabNavire), nomJ1);
						}
						if (typeJ1 == 3) {
							joueur1 = new JoueurAuto(new GrilleNavale(tailleGrille, tabNavire), nomJ1, difficulteJ1);
						}
						if (typeJ2 == 1) {
							FenetreJoueur f2 = new FenetreJoueur(nomJ2, tailleGrille, tabNavire);
							f2.setVisible(true);
							joueur2 = new JoueurGraphique(f2.getGrilleDefense(), f2.getGrilleTirs(), nomJ2);
						}
						if (typeJ2 == 2) {
							joueur2 = new JoueurTexte(new GrilleNavale(tailleGrille, tabNavire), nomJ2);
						}
						if (typeJ2 == 3) {
							joueur2 = new JoueurAuto(new GrilleNavale(tailleGrille, tabNavire), nomJ2, difficulteJ2);
						}				
						demarrerPartie();
					}
					}
				catch (NumberFormatException w) { //NumberFormatException
					lblErreur.setText("Vous devez entrer un nombre et seulement un nombre pour la taille de grille !");
				}
				finally {
					lblErreur.setText("Il y a une autre erreur !");
					
				}
				
				
				System.out.println(modeJeu);
				System.out.println(typeJ1);
				System.out.println(typeJ2);
				System.out.println(difficulteJ2);
				System.out.println(tailleGrille);
				
				
				
				
				//---------------------------------
			}
		});
		
		JPanel taille_grille = new JPanel();
		frame.getContentPane().add(taille_grille, BorderLayout.NORTH);
		taille_grille.setLayout(new BorderLayout(0, 0));
		
		JTextArea txtrTailleGrille = new JTextArea();
		txtrTailleGrille.setText("Taille Grille :");
		taille_grille.add(txtrTailleGrille, BorderLayout.WEST);
		
		txtEntrezUnNumro = new JTextField();
		txtEntrezUnNumro.setText("Entrez un numéro");
		taille_grille.add(txtEntrezUnNumro);
		txtEntrezUnNumro.setColumns(10);
		
		comboBoxModeJeu = new JComboBox();
		comboBoxModeJeu.addActionListener(new ActionListener() {

	public void actionPerformed(ActionEvent e) {
			}
		});
		comboBoxModeJeu.setModel(new DefaultComboBoxModel(new String[] {"Grille 10x10, 5 navires, tailles : 5, 4, 3, 3, 2", "Grille 10x10, 9 navires, tailles : 2, 2, 2, 2, 2, 2, 2, 2, 2", "Grille 10x10, 3 navires, tailles : 5, 5, 5", "Grille 15x15, 6 navires, tailles : 9, 8, 7, 5, 5, 4", "Grille 20x20, 13 navires, tailles : 10, 8, 8, 6, 6, 5, 5, 4, 4, 4, 3, 3, 2", "Grille 6x6, 3 navires, tailles : 3, 2, 1", "Grille 5x5, 3 navires, tailles : 2, 2, 1"}));
		comboBoxModeJeu.setToolTipText("");
		taille_grille.add(comboBoxModeJeu, BorderLayout.SOUTH);
		
		JPanel panelCentre = new JPanel();
		frame.getContentPane().add(panelCentre, BorderLayout.CENTER);
		panelCentre.setLayout(new GridLayout(0, 1, 0, 0));
		
		JPanel joueur_1 = new JPanel();
		joueur_1.setBorder(new TitledBorder(null, "Joueur 1", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelCentre.add(joueur_1);
		joueur_1.setLayout(new BorderLayout(0, 0));
		
		JPanel nom_1 = new JPanel();
		FlowLayout flowLayout_4 = (FlowLayout) nom_1.getLayout();
		flowLayout_4.setAlignment(FlowLayout.LEFT);
		joueur_1.add(nom_1, BorderLayout.NORTH);
		
		JTextArea txtNomJ1 = new JTextArea();
		txtNomJ1.setText("Nom:");
		txtNomJ1.setBackground(Color.WHITE);
		nom_1.add(txtNomJ1);
		
		textFieldNomJ1 = new JTextField();
		textFieldNomJ1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		textFieldNomJ1.setText("Saisissez votre nom");
		textFieldNomJ1.setColumns(10);
		nom_1.add(textFieldNomJ1);
		
		JPanel type_joueur_1 = new JPanel();
		joueur_1.add(type_joueur_1, BorderLayout.CENTER);
		type_joueur_1.setLayout(new GridLayout(3, 0, 0, 0));
		
		rdJ1Gra = new JRadioButton("Joueur Graphique");
		rdJ1Gra.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		buttonGroupJ1.add(rdJ1Gra);
		rdJ1Gra.setSelected(true);
		type_joueur_1.add(rdJ1Gra);
		
		rdJ1Txt = new JRadioButton("Joueur Texte");
		rdJ1Txt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		buttonGroupJ1.add(rdJ1Txt);
		type_joueur_1.add(rdJ1Txt);
		
		JPanel auto_1 = new JPanel();
		FlowLayout flowLayout_3 = (FlowLayout) auto_1.getLayout();
		flowLayout_3.setHgap(0);
		flowLayout_3.setVgap(0);
		flowLayout_3.setAlignment(FlowLayout.LEFT);
		type_joueur_1.add(auto_1);
		
		rdJ1Aut = new JRadioButton("Joueur Auto");
		rdJ1Aut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		rdJ1Aut.setHorizontalAlignment(SwingConstants.LEFT);
		rdJ1Aut.setVerticalAlignment(SwingConstants.BOTTOM);
		buttonGroupJ1.add(rdJ1Aut);
		auto_1.add(rdJ1Aut);
		
		comboBoxDifficultéJ1 = new JComboBox();
		comboBoxDifficultéJ1.setModel(new DefaultComboBoxModel(new String[] {"1", "2", "3", "4", "5", "6", "7", "8", "9"}));
		comboBoxDifficultéJ1.setSelectedIndex(3);
		auto_1.add(comboBoxDifficultéJ1);
		
		JPanel joueur_2 = new JPanel();
		joueur_2.setBorder(new TitledBorder(null, "Joueur 2", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelCentre.add(joueur_2);
		joueur_2.setLayout(new BorderLayout(0, 0));
		
		JPanel nom = new JPanel();
		FlowLayout flowLayout_1 = (FlowLayout) nom.getLayout();
		flowLayout_1.setVgap(0);
		flowLayout_1.setAlignment(FlowLayout.LEFT);
		joueur_2.add(nom, BorderLayout.NORTH);
		
		JTextArea txtNomJ2 = new JTextArea();
		txtNomJ2.setBackground(new Color(255, 255, 255));
		txtNomJ2.setText("Nom:");
		nom.add(txtNomJ2);
		
		textFieldNomJ2 = new JTextField();
		textFieldNomJ2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		textFieldNomJ2.setText("Saisissez votre nom");
		nom.add(textFieldNomJ2);
		textFieldNomJ2.setColumns(10);
		
		JPanel type_joueur = new JPanel();
		joueur_2.add(type_joueur);
		type_joueur.setLayout(new GridLayout(3, 0, 0, 0));
		
		rdJ2Gra = new JRadioButton("Joueur Graphique");
		rdJ2Gra.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		buttonGroupJ2.add(rdJ2Gra);
		type_joueur.add(rdJ2Gra);
		
		rdJ2Txt = new JRadioButton("Joueur Texte");
		rdJ2Txt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		buttonGroupJ2.add(rdJ2Txt);
		type_joueur.add(rdJ2Txt);
		
		JPanel auto = new JPanel();
		FlowLayout flowLayout = (FlowLayout) auto.getLayout();
		flowLayout.setVgap(0);
		flowLayout.setHgap(0);
		flowLayout.setAlignment(FlowLayout.LEFT);
		type_joueur.add(auto);
		
		rdJ2Aut = new JRadioButton("Joueur Auto");
		rdJ2Aut.setSelected(true);
		buttonGroupJ2.add(rdJ2Aut);
		auto.add(rdJ2Aut);
		
		comboBoxDifficultéJ2 = new JComboBox();
		comboBoxDifficultéJ2.setModel(new DefaultComboBoxModel(new String[] {"1", "2", "3", "4", "5", "6", "7", "8", "9"}));
		comboBoxDifficultéJ2.setSelectedIndex(3);
		auto.add(comboBoxDifficultéJ2);
	}

}
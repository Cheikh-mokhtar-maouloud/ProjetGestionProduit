package com.dao;

public class Test {

	public static void main(String[] args) {
	
		GestionProduitImp g = new GestionProduitImp();
		System.out.println(g.getAllProduits());
		
		Produit p = new Produit(3, "Tablette HP", 1150, 2);
		/*Produit p=g.rechercheParId(2);
		p.setNom("Imprimante HP");
		p.setPrix(480);*/
		g.modifProduit(p);
		System.out.println(g.getAllProduits());

	}

}

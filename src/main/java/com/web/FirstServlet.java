package com.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.dao.GestionProduitImp;
import com.dao.IGestionProduit;
import com.dao.Produit;


@WebServlet(urlPatterns = {"/listeProduits", "/addProduit", "/suppProduit", "/modifProduit", "/findProduit", "/addPanier", "/affPanier" })

public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	public FirstServlet() {
        super();
    }
    IGestionProduit gestion;
    
    public void init() throws ServletException {
    	gestion = new GestionProduitImp();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		if(session==null)
			request.getRequestDispatcher("login.jsp").forward(request, response);
		else {
			String path = request.getServletPath();
			if(path.equals("/listeProduits")) {
				List<Produit> liste = gestion.getAllProduits();
				request.setAttribute("listeP", liste);
				request.getRequestDispatcher("affiche.jsp").forward(request, response);	
			} else if (path.equals("/addProduit")) {
				request.getRequestDispatcher("ajout.jsp").forward(request, response);
			}
			else if (path.equals("/suppProduit")) {
				int id = Integer.parseInt(request.getParameter("id"));
				gestion.supprimeProduit(id);
				response.sendRedirect(request.getContextPath()+"/listeProduits");
			}
			else if (path.equals("/modifProduit")) {
				int id = Integer.parseInt(request.getParameter("id"));
				request.setAttribute("produit", gestion.rechercheParId(id));
				request.getRequestDispatcher("modif.jsp").forward(request, response);	
			} 
		}
			
		}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String path = request.getServletPath();
		if(path.equals("/addProduit")) {
			String nom = request.getParameter("nom");
			double prix = Double.parseDouble(request.getParameter("prix"));
			int quantite = Integer.parseInt(request.getParameter("quantite"));
			gestion.ajoutProduit(new Produit(nom, prix, quantite));
			response.sendRedirect(request.getContextPath()+"/listeProduits");
		}
		else if (path.equals("/modifProduit")) {
			int id = Integer.parseInt(request.getParameter("id")); 
			String nom = request.getParameter("nom");
			double prix = Double.parseDouble(request.getParameter("prix"));
			int quantite = Integer.parseInt(request.getParameter("quantite"));
			gestion.modifProduit(new Produit(id,nom, prix, quantite));
			response.sendRedirect(request.getContextPath()+"/listeProduits");
		}
		else if (path.equals("/findProduit")) {
			String n = request.getParameter("motcle");
			request.setAttribute("listeP", gestion.getProduitParNom(n));
			request.getRequestDispatcher("affiche.jsp").forward(request, response);		
		} 
	}
}

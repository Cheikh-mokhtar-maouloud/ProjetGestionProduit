package com.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;

import com.dao.GestionUserImp;
import com.dao.IGestionUser;
import com.dao.User;

@WebServlet(urlPatterns = {"/login", "/logout"})
public class Authentication extends HttpServlet {
	private static final long serialVersionUID = 1L;     
   
    public Authentication() {
        super();
        // TODO Auto-generated constructor stub
    }
	
    IGestionUser igu;
	@Override
	public void init() throws ServletException {
		igu = new GestionUserImp();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		String path = request.getServletPath();
		if(path.equals("/login"))
		{
			request.getRequestDispatcher("login.jsp").forward(request, response);
		}
		else if(path.equals("/logout")) {
			HttpSession session = request.getSession(false);
			if(session!=null) {
				session.invalidate();
				response.sendRedirect(request.getContextPath()+"/");
			}
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String login = request.getParameter("login");
		String pwd = request.getParameter("pwd");
		String resultat = igu.verification(new User(login, pwd));
		if(resultat.length()!=0) {
			HttpSession session = request.getSession(true);
			session.setAttribute("username", resultat);
			response.sendRedirect(request.getContextPath()+"/listeProduits");
		}
		else {
			request.setAttribute("msg", "Login ou mot de passe incorrect");
			request.getRequestDispatcher("login.jsp").forward(request, response);
		}	
	}

}

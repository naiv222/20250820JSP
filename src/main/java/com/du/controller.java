package com.du;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.du.dao.EmpDao;

/**
 * Servlet implementation class controller
 */
@WebServlet("/")
public class controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public controller() {
    	
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String view = null;
		String uri = request.getRequestURI();
		String conPath = request.getContextPath();
		String com = uri.substring(conPath.length());
		
		HttpSession session = request.getSession();
		
		
		if (com.equals("/")) {
			String userId = null;

		    Cookie[] cookies = request.getCookies();           
		    if (cookies != null) {
		        for(Cookie cookie : cookies) {           
		            if (cookie.getName().equals("userId")) { // userId 쿠키의 값을
		                userId = cookie.getValue();          // 변수 userId에 넣음
		                break;
		            }
		        }
		    }
		    
		    if (userId != null) {
		    	view = "loginOk.jsp";
		    } else {
		    	view = "redirect:loginForm.jsp";
		    }
		} else if (com.equals("/login")) {
			String id = request.getParameter("id");
		    String pw = request.getParameter("pw");

		    if (id.equals("admin") && pw.equals("1234")) {
		        Cookie cookie = new Cookie("userId", id);
		        cookie.setMaxAge(-1);         // 웹 브라우저가 닫힐 때 쿠키 만료됨
		        response.addCookie(cookie);
		        view = "loginOk.jsp";
		    } else {
		    	view = "redirect:loginFail.jsp";
		    }
			
		} else if (com.equals("/logout")) {
			
		}
		
		if (view.startsWith("redirect:")) {
			response.sendRedirect(view.substring(9));
		} else {
			request.getRequestDispatcher(view).forward(request, response);
		} 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

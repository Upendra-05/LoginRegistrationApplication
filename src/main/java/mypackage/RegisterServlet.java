package mypackage;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException,IOException
	{
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		boolean status = UserDAO.registerUser(username, password);
		
		if(status)
		{
			res.sendRedirect("success.jsp");
		}
		else
		{
			res.sendRedirect("error.jsp");
		}
	}
}

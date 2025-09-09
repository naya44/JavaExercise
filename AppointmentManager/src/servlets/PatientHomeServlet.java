package servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import entities.Patient;

/**
 * Servlet implementation class PatientHomeServlet
 */
@WebServlet("/patientHomeServlet")
public class PatientHomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PatientHomeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		
		response.setContentType("text/html");
		
		String id = request.getParameter("id");
		String password	= request.getParameter("password");
		String confirm = request.getParameter("confirm");
		String name = request.getParameter("name");
		String surname = request.getParameter("surname");
		String tel = request.getParameter("telephone");
		
		Patient patient = new Patient("");
		patient.updatePersonalData(id, password, confirm, name, surname, tel);
		
		response.sendRedirect("./index.html");
	}

}

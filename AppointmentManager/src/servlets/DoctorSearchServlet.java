package servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import entities.Doctor;
import entities.Patient;

/**
 * Servlet implementation class DoctorSearchServlet
 */
@WebServlet("/doctorSearchServlet")
public class DoctorSearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DoctorSearchServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		
		response.setContentType("text/html");
		
		String name = request.getParameter("name");
		String surname = request.getParameter("surname");
		String specialty = request.getParameter("specialty");
		
		
		List <Doctor> doctorList = new ArrayList<Doctor>();
		Patient patient = new Patient("");
		
		doctorList = patient.randevuzPerDoctor(name, surname, specialty);
		session.setAttribute("doctorSearchList", doctorList);
		request.getRequestDispatcher("./patient.jsp").forward(request, response);

	}

}

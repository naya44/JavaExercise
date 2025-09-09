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

import entities.Admin;
import entities.Appointment;
import entities.Doctor;
import entities.Patient;
import entities.Users;

/**
 * Servlet implementation class PatientServlet
 */
@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		HttpSession session = request.getSession();
		
		response.setContentType("text/html");
		
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		Users users = new Users();
		Integer value = users.userLogin(username, password);
		if(value == 1){
			// patient found
			Patient patient = new Patient("");
			patient = patient.findByUsername(username);
			
			Doctor doctor = new Doctor("");
			
			//search for appointments history
			List <Appointment> appointmentList = patient.randevuzhistory(patient.getId());
			List <Doctor> doctorList = new ArrayList <Doctor> ();
			if(appointmentList!=null && appointmentList.size()>0){
				for(Appointment appointment : appointmentList){
					doctor = doctor.findByID(appointment.getDoctorsID());
					doctorList.add(doctor);
				}
			}
			session.setAttribute("appointmentList", appointmentList);
			session.setAttribute("doctorList", doctorList);
			session.setAttribute("patient", patient);
			response.sendRedirect("./patient.jsp");
		}
		else if(value == 2){
			Doctor doctor = new Doctor("");
			session.setAttribute("doctor", doctor.findByUsername(username));
			response.sendRedirect("./doctor.jsp");


		}
		else if(value ==3){
			Admin admin = new Admin();
			session.setAttribute("admin", admin.findByUsername(username));
			response.sendRedirect("./admin.jsp");

		}
		else{

			response.sendRedirect("./index.html");

		}
		
		
		
	}

}

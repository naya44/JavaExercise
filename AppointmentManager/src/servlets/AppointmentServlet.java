package servlets;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import entities.Appointment;
import entities.Doctor;
import entities.Patient;

/**
 * Servlet implementation class AppointmentServlet
 */
@WebServlet("/appointmentServlet")
public class AppointmentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public AppointmentServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();

		response.setContentType("text/html");

		String id = request.getParameter("doctid");
		String pid = request.getParameter("patientid");
		String date = request.getParameter("appDayTime");
		String username = request.getParameter("tmpUsername");
		
		SimpleDateFormat sdf  = new SimpleDateFormat("DD-MM-YYYY HH:mm:ss");
		Date dateTime=null;
		try {
			dateTime = sdf.parse(date);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		long timeInMillisSinceEpoch = dateTime.getTime(); 
		long timeInMinutesSinceEpoch = timeInMillisSinceEpoch / TimeUnit.MILLISECONDS.toMinutes(timeInMillisSinceEpoch);
		
		date = String.valueOf(timeInMinutesSinceEpoch);
		Appointment appointment1 = new Appointment();
		
		appointment1.insertAppointment(Integer.parseInt(id), Integer.parseInt(pid),date);
		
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
		request.getRequestDispatcher("./patient.jsp").forward(request, response);
		
	}

}

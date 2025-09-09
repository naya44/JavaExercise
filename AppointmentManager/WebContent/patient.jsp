<%@page import="servlets.DoctorSearchServlet"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="entities.Patient" %>
<%@page import="entities.Appointment" %>
<%@page import="entities.Doctor" %>
<%@page import= "java.util.ArrayList"%>
<%@page import= "java.util.List"%>

<%
if (session==null || session.isNew()==true){
    response.sendRedirect(response.encodeRedirectURL("./index.html"));
      return;
}

Patient patient = (Patient) session.getAttribute("patient");
List <Appointment> appointmentList = (ArrayList <Appointment>) session.getAttribute("appointmentList");
List <Doctor> doctorList = (ArrayList <Doctor>) session.getAttribute("doctorList");
List <Doctor> doctorSearchList = new ArrayList <Doctor> ();

if(session.getAttribute("doctorSearchList")!=null){
	doctorSearchList = (ArrayList <Doctor>) session.getAttribute("doctorSearchList");
}
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Patient Home</title>
<link rel="stylesheet" href="./css/style.css">
<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">

<script type="text/javascript"
	src="http://code.jquery.com/jquery-latest.min.js"></script>
<script type="text/javascript">
$(document).ready(function() {
$("#pd").hide();
  $("#updatePDButton").click(function() {
    $("#pdTable").hide();
    $("#search").hide();
    $("#pd").show();
  });

});
</script>

<script src="js/date.js" type="text/javascript"></script>




<link rel="stylesheet" type="text/css" media="screen" href="//maxcdn.bootstrapcdn.com/bootstrap/3.3.1/css/bootstrap.min.css" />
        <link rel="stylesheet" href="//maxcdn.bootstrapcdn.com/font-awesome/4.3.0/css/font-awesome.min.css">
        <link href="//cdn.rawgit.com/Eonasdan/bootstrap-datetimepicker/e8bddc60e73c1ec2475f827be36e1957af72e2ea/build/css/bootstrap-datetimepicker.css" rel="stylesheet">

		<script type="text/javascript" src="//code.jquery.com/jquery-2.1.1.min.js"></script>
		<script type="text/javascript" src="//maxcdn.bootstrapcdn.com/bootstrap/3.3.1/js/bootstrap.min.js"></script>
			<script src="//cdnjs.cloudflare.com/ajax/libs/moment.js/2.9.0/moment-with-locales.js"></script>
			<script src="//cdn.rawgit.com/Eonasdan/bootstrap-datetimepicker/e8bddc60e73c1ec2475f827be36e1957af72e2ea/src/js/bootstrap-datetimepicker.js"></script>
</head>

<script>
    $(document).ready(function () {
        $(".datepicker").datetimepicker( { format: 'DD-MM-YYYY HH:mm:ss'});
    });
</script>
<body>

	<h1>Patient's <%=patient.getName() %> HomePage</h1>
	<div class="personalData">
		<h3>Personal Data</h3>
		<i id="updatePDButton" class="glyphicon glyphicon-pencil"></i>
		<table id="pdTable" class="table">

			<tbody>
				<tr>
					<th>Username</th>
					<td name="tmpUsername"><%=patient.getUsername() %></td>
				</tr>
				<tr>
					<th>Name</th>
					<td><%=patient.getName() %></td>
				</tr>
				<tr>
					<th>Surname</th>
					<td><%=patient.getSurname() %></td>
				</tr>
				<tr>
					<th>Telephone</th>
					<td><%=patient.getTel() %></td>
				</tr>
				<tr>
					<th>AMKA</th>
					<td><%=patient.getAmka() %></td>
				</tr>
			</tbody>
		</table>

		<form id="pd" method="post" action="patientHomeServlet">
				<input type="hidden" name="id" value="<%= patient.getId()%>" required="required" />
 				<input type="password" name="password" placeholder="Password"  />
				<input type="password" name="confirm" placeholder="Confirm Password" />
				<input type="text" name="name" value="<%=patient.getName()%>" required="required" />
				<input type="text" name="surname" value="<%=patient.getSurname()%>" required="required"/>
				<input type="text" name="telephone" value="<%=patient.getTel()%>" required="required"/> 
			<button id="updateButton" type="submit"
				class="btn btn-primary btn-block btn-large">Update</button>
		</form>
	</div>

	<div class="appointments">
		<h3>Appointments</h3>
		<table class="table">
			<thead>
				<tr>
					<th>Date/Time</th>
					<th>Firstname</th>
					<th>Lastname</th>
					<th>Specialty</th>
					<th>Appointment Status</th>
				</tr>
			</thead>
			<tbody>
				<tr>
				<% int i = 0; 
				if(appointmentList!= null && appointmentList.size()>0){
				for(i=0; i< appointmentList.size(); i++){%>
					<td id="timestamp">
					<script>document.getElementById("timestamp").innerHTML = 
						parseDateObject(<%= appointmentList.get(i).getDate() %>);</script>
						</td>
					<td><%= doctorList.get(i).getName()%></td>
					<td><%= doctorList.get(i).getSurname()%></td>
					<td><%= doctorList.get(i).getSpecialty()%></td>
					
					<%
					long unixTime = System.currentTimeMillis() / 1000L;
					if(unixTime>Long.parseLong(appointmentList.get(i).getDate())){%>
						<td><i id = "ban" class="glyphicon glyphicon-ban-circle"></i></td>
					<% }
					else{
					%>
					<td><i id = "flash" class="glyphicon glyphicon-flash"></i></td>
					
					<%}
					}
				} else{%>
				<td>---</td>
				<td>---</td>
				<td>---</td>
				<td>---</td>
				<td>---</td>
				<%} %>
				</tr>
				
			</tbody>
		</table>
	</div>

	<div id = "search" class="doctorSearch">
		<form method="post" action="doctorSearchServlet">
			<input type="text" name="name" placeholder="Doctor's Name" /> 
			<input type="text" name="surname" placeholder="Doctor's Surname" /> 
			<select class="selectpicker" name="specialty">
				<option>Select specialty ..</option>
				<option value="Cardiologist">Cardiologist</option>
				<option value="General">General</option>
				<option value="Pediatrician">Pediatrician</option>
			   	<option value="Physician">Physician</option>	
			</select>
			<button type="submit" class="btn btn-primary btn-block btn-large">Search</button>
		</form>
	</div>
	
	<div class="searchResults">
		<h3>Available Doctors</h3>
		<table class="table">
			<thead>
				<tr>
				<th style="display:none">ID</th>
					<th>Firstname</th>
					<th>Lastname</th>
					<th>Specialty</th>
					<th>Date/Time</th>
				</tr>
			</thead>
			<tbody>
			
			<% if(doctorSearchList!=null && !doctorSearchList.isEmpty()){
			for(Doctor doctor : doctorSearchList){
			%>
				<tr>
				<td style="display:none;" class="docid"><%= doctor.getId() %></td>
					<td class="dName"><%= doctor.getName() %></td>
					<td class="dSurname"><%= doctor.getSurname() %></td>
					<td class="dSpecialty"><%= doctor.getSpecialty() %></td>
					<td><button id="myBtn">Select Date</button> </td>
				</tr>
				<% } 
			}%>
			</tbody>
		</table>
	</div>
	
	
	<!-- The Modal -->
<div id="myModal" class="modal">

  <!-- Modal content -->
  <div class="modal-content">
  <div class="modal-header">
      <span class="close">&times;</span>
      <h2> Create the appointment</h2>
    </div>
    <div class="modal-body">
    <form method="post" action="appointmentServlet">
    <input type="hidden" id="patientID" name="patientid" value="<%=patient.getId() %>" /> 
    <input type="hidden" id="doctorID" name="doctid"  /> 
			<input type="text" id="doctorName" name="name"  /> 
			<input type="text" id="doctorSurname" name="surname"  /> 
			<input type="text" id="doctorSpecialty" name="specialty"  /> 
			<div style="position:relative; orientation: auto">
					 <input type="text" name = "appDayTime" id="fromDate" class="datepicker" placeholder= "Click to select Date and Time"/>
					 </div> 
			<button id="createBtn" type="submit" class="btn btn-primary btn-block btn-large">Create Appointment</button>
		</form>
      
    </div>

  </div>

</div>
	
	<script>
	
// Get the modal
var modal = document.getElementById('myModal');

// Get the button that opens the modal
var btn = document.getElementById("myBtn");

// Get the <span> element that closes the modal
var span = document.getElementsByClassName("close")[0];

// When the user clicks the button, open the modal 
btn.onclick = function() {
    modal.style.display = "block";
    var $row = $(this).closest("tr");    // Find the row
    document.getElementById("doctorID").value = $row.find(".docid").text(); // Find the text
    document.getElementById("doctorName").value = $row.find(".dName").text(); // Find the text
    document.getElementById("doctorSurname").value = $row.find(".dSurname").text(); // Find the text
    document.getElementById("doctorSpecialty").value = $row.find(".dSpecialty").text(); // Find the text
}

// When the user clicks on <span> (x), close the modal
span.onclick = function() {
    modal.style.display = "none";
}

// When the user clicks anywhere outside of the modal, close it
window.onclick = function(event) {
    if (event.target == modal) {
        modal.style.display = "none";
    }
}
</script>
	

</body>
</html>
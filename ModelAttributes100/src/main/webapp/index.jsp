<h2>Train Ticket Booking</h2>

<form action="bookTicket" method="post">

	From: <input type="text" name="from"><br> <br> To: <input
		type="text" name="to"><br> <br> Passenger Name: <input
		type="text" name="paxName"><br> <br> Date of
	Booking: <input type="date" name="dob"><br> <br>
	Train Name: <input type="text" name="trainName"><br> <br>
	<input type="submit" value="Book Ticket">

</form>

<h2>Student Registration</h2>

<form action="registerStudent" method="post">

	Student ID : <input type="number" name="studentId"><br> <br>
	Student Name : <input type="text" name="studentName"><br>
	<br> Email : <input type="email" name="email"><br> <br>
	Course : <input type="text" name="course"><br> <br> <input
		type="submit" value="Register Student">
</form>

<h2>Employee Registration</h2>

<form action="registerEmployee" method="post"">

	Employee ID: <input type="number" name="employeeId"><br> <br>
	Employee Name: <input type="text" name="employeeName"><br>
	<br> Department: <input type="text" name="department"><br>
	<br> Salary: <input type="number" step="0.01" name="salary"><br>
	<br> <input type="submit" value="Register Employee">
</form>

<h2>Product Registration</h2>

<form action="registerProduct" method="post">
	Product ID: <input type="number" name="productId"><br> <br>
	Product Name: <input type="text" name="productName"><br> <br>
	Price: <input type="number" step="0.01" name="price"><br>
	<br> Quantity: <input type="number" name="quantity"><br>
	<br> <input type="submit" value="Register Product">
</form>

<h2>Customer Registration</h2>

<form action="registerCustomer" method="post">

	Customer ID : <input type="number" name="customerId"><br>
	<br> Customer Name : <input type="text" name="customerName"><br>
	<br> Email : <input type="email" name="email"><br> <br>
	Phone Number : <input type="text" name="phoneNumber"><br>
	<br> City : <input type="text" name="city"><br> <br>
	<input type="submit" value="Register Customer">
</form>


<h2>Hospital Appointment</h2>

<form action="bookAppointment" method="post">

	Patient ID : <input type="number" name="patientID"><br>
	<br> Patient Name : <input type="text" name="patientName"><br>
	<br> Age : <input type="number" name="age"><br>
	<br> Disease : <input type="text" name="disease"><br>
	<br> Doctor Name: <input type="text" name="doctorName"><br>
	<br><input type="submit" value="Book Appointment">
</form>
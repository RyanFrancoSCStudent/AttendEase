package ca.sheridancollege.francory.controllers;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ca.sheridancollege.francory.beans.StudentAttendance;
import ca.sheridancollege.francory.database.DatabaseAccess;

@Controller
public class AttendanceController {

	@Autowired
	private DatabaseAccess da;

//	get requests for pages. passes model
	@GetMapping("/")
	public String getHome(Model model) {
		return "home";

	}

	@GetMapping("/addAttendance")
	public String getAddAttendance(Model model, String studentName, String studentId, LocalDate date, String status,
			String remarks) {
		model.addAttribute("attendance", new StudentAttendance());
		da.insertAttendance(studentName, date, studentId, status, remarks);
		return "addAttendance";

	}

	//checks the realtime date with the data time format using java time localdate
	@GetMapping("/searchAttendance")
	public String searchAttendance(Model model,
			@RequestParam(required = false) @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate date) {
		if (date == null)
			return "searchAttendance";
		model.addAttribute("attendanceList", da.getAttendanceByDate(date));
		return "listAttendance";
	}

	@GetMapping("/listAttendance")
	public String getlistAttendance(Model model, String studentName, String studentId, LocalDate date, String status,
			String remarks) {
		model.addAttribute("attendance", new StudentAttendance());
		model.addAttribute("attendanceList", da.getAllAttandance());
		return "listAttendance";

	}

	@GetMapping("/deleteAttendance/{id}")
	public String deleteAttendance(@PathVariable Long id, Model model) {
		da.deleteAttendance(id);
		model.addAttribute("attendanceList", da.getAllAttandance());
		return "listAttendance";
	}

	// edits the attendance with path variable instead of request params
	@GetMapping("/editAttendance/{id}")
	public String editAttendance(Model model, @PathVariable Long id) {
		StudentAttendance attendance = da.getAttendanceById(id).get(0);
		model.addAttribute("attendance", attendance);
		model.addAttribute("attendanceList", attendance);
		return "addAttendance";
	}

//postmapping for insertattendance with request params for the data
	@PostMapping("/insertAttendance")
	public String insertAttendance(Model model, @RequestParam String studentName, @RequestParam LocalDate date,
			@RequestParam String studentId, @RequestParam String status, @RequestParam String remarks) {
//		uses the method insertattendance made in db access to insert values
		da.insertAttendance(studentName, date, studentId, status, remarks);
		model.addAttribute("attendance", new StudentAttendance());
		model.addAttribute("attendanceList", da.getAllAttandance());

		return "listAttendance";
	}

// for updating data into database
	@PostMapping("/updateAttendance")
	public String updateStudent(Model model, @ModelAttribute StudentAttendance a) {
		da.updateAttendanceById(a.getId(), a.getStudentName(), a.getStudentId(), a.getDate(), a.getStatus(),
				a.getRemarks());
		model.addAttribute("attendance", new StudentAttendance());
		model.addAttribute("attendanceList", da.getAllAttandance());
		return "listAttendance";

	}
}

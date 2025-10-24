package ca.sheridancollege.francory.database;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.francory.beans.StudentAttendance;

@Repository //initlizes the database
public class DatabaseAccess {

	@Autowired //sets var jdbc
	protected NamedParameterJdbcTemplate jdbc;

	public void insertAttendance(String studentName, LocalDate date, String studentId, String status, String remarks) {

//		sql statment to insert data
		String query = "INSERT INTO StudentAttendance (studentName, date, studentId,status, remarks) VALUES (:studentName, :date,:studentId, :status, :remarks)";

		MapSqlParameterSource params = new MapSqlParameterSource();
		// add param values under params instance
		params.addValue("studentName", studentName);
		params.addValue("date", date);
		params.addValue("studentId", studentId);
		params.addValue("status", status);
		params.addValue("remarks", remarks);

//		check
		int rowsAffected = jdbc.update(query, params);
		if (rowsAffected > 0)
			System.out.println("Attendance is inserted");
	}

//	list to gather all attendance from database using SELECT
	public List<StudentAttendance> getAllAttandance() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
//		Step 2 
		String query = "SELECT * FROM StudentAttendance";
//		step 3 
//		add params if needed 

//		 step 4 
		// returns studentattendance using beanproertyrow mapper this maps the results
		return jdbc.query(query, namedParameters,
				new BeanPropertyRowMapper<StudentAttendance>(StudentAttendance.class));

	}

//	get date by Localdate import
	public List<StudentAttendance> getAttendanceByDate(LocalDate date) {
		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("date", date);

		String query = "SELECT * FROM StudentAttendance WHERE date = :date";

		return jdbc.query(query, params, new BeanPropertyRowMapper<>(StudentAttendance.class));
	}

//	deletes the intrys in the database
	public void deleteAttendance(Long id) {
		String query = "DELETE FROM StudentAttendance WHERE id = :id";

		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("id", id);

		int rowsAffected = jdbc.update(query, params);
		if (rowsAffected > 0)
			System.out.println("Deleted attendance record with ID ");
	}

	// db update from the index of Id
	public void updateAttendanceById(Long id, String studentName, String studentId, LocalDate date, String status,
			String remarks) {

		String query = "UPDATE StudentAttendance SET studentName = :studentName, studentId = :studentId, date = :date, status = :status, remarks = :remarks WHERE id = :id";

		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("id", id);
		params.addValue("studentName", studentName);
		params.addValue("studentId", studentId);
		params.addValue("date", date);
		params.addValue("status", status);
		params.addValue("remarks", remarks);

		int rowsAffected = jdbc.update(query, params);
		if (rowsAffected > 0)
			System.out.println("Updated the attendance ");
	}

	// gets attendance from id passed Long Id

	public List<StudentAttendance> getAttendanceById(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
//		Step 2 
		String query = "SELECT * FROM StudentAttendance  WHERE id=:id";
//		step 3 
		namedParameters.addValue("id", id);
//		step 4 
		return jdbc.query(query, namedParameters,
				new BeanPropertyRowMapper<StudentAttendance>(StudentAttendance.class));
	}

}

package ca.sheridancollege.francory.beans;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//lombok 
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentAttendance {

	private Long id;
	private String studentName;
	private String studentId;
	private LocalDate date;
	private String status;
	private String remarks;

}

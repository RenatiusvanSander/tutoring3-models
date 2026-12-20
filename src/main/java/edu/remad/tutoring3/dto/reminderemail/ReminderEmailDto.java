package edu.remad.tutoring3.dto.reminderemail;

import java.time.format.DateTimeFormatter;

import edu.remad.tutoring3.dto.TutoringAppointmentDto;
import edu.remad.tutoring3.persistence.models.TutoringAppointmentEntity;

public class ReminderEmailDto {
	
	/**
	 * tutoring appointment number as primary key of a tutoring appointment
	 */
	private long tutoringAppointmentNo;

	/**
	 * tutoring appointment's customer number
	 */
	private ReminderEmailUserDto reminderEmailUser;

	/**
	 * date of tutoring appointment
	 */
	private String tutoringAppointmentDate;

	/**
	 * tutoring appointment's time as start date time
	 */
	private String tutoringAppointmentStartDateTime;

	/**
	 * tutoring appointment's time as end date time
	 */
	private String tutoringAppointmentEndDateTime;
	
	
	private ReminderEmailServiceContractDto ServiceContract;
	
	/**
	 * when done it is {@code true}
	 */
	private boolean accomplished;
	
	/**
	 * Constructor
	 * 
	 * @param tutoringAppointment {@link TutoringAppointmentEntity} used to convert to a {@link TutoringAppointmentDto}
	 */
	public ReminderEmailDto (TutoringAppointmentEntity tutoringAppointment) {
		setTutoringAppointmentNo(tutoringAppointment.getTutoringAppointmentNo());
		setReminderEmailUser(new ReminderEmailUserDto(tutoringAppointment.getTutoringAppointmentUser()));
		setTutoringAppointmentDate(tutoringAppointment.getTutoringAppointmentDate().format(DateTimeFormatter.ISO_DATE_TIME));
		setTutoringAppointmentStartDateTime(tutoringAppointment.getTutoringAppointmentStartDateTime().format(DateTimeFormatter.ISO_DATE_TIME));
		setTutoringAppointmentEndDateTime(tutoringAppointment.getTutoringAppointmentEndDateTime().format(DateTimeFormatter.ISO_DATE_TIME));
		setServiceContract(new ReminderEmailServiceContractDto(tutoringAppointment.getServiceContractId()));
		setAccomplished(tutoringAppointment.isAccomplished());
	}

	public long getTutoringAppointmentNo() {
		return tutoringAppointmentNo;
	}

	public void setTutoringAppointmentNo(long tutoringAppointmentNo) {
		this.tutoringAppointmentNo = tutoringAppointmentNo;
	}

	public ReminderEmailUserDto getReminderEmailUser() {
		return reminderEmailUser;
	}

	public void setReminderEmailUser(ReminderEmailUserDto reminderEmailUser) {
		this.reminderEmailUser = reminderEmailUser;
	}

	public String getTutoringAppointmentDate() {
		return tutoringAppointmentDate;
	}

	public void setTutoringAppointmentDate(String tutoringAppointmentDate) {
		this.tutoringAppointmentDate = tutoringAppointmentDate;
	}

	public String getTutoringAppointmentStartDateTime() {
		return tutoringAppointmentStartDateTime;
	}

	public void setTutoringAppointmentStartDateTime(String tutoringAppointmentStartDateTime) {
		this.tutoringAppointmentStartDateTime = tutoringAppointmentStartDateTime;
	}

	public String getTutoringAppointmentEndDateTime() {
		return tutoringAppointmentEndDateTime;
	}

	public void setTutoringAppointmentEndDateTime(String tutoringAppointmentEndDateTime) {
		this.tutoringAppointmentEndDateTime = tutoringAppointmentEndDateTime;
	}

	public boolean isAccomplished() {
		return accomplished;
	}

	public void setAccomplished(boolean accomplished) {
		this.accomplished = accomplished;
	}

	public ReminderEmailServiceContractDto getServiceContract() {
		return ServiceContract;
	}

	public void setServiceContract(ReminderEmailServiceContractDto serviceContract) {
		ServiceContract = serviceContract;
	}
}

package edu.remad.tutoring3.dto.reminderemail;

import java.time.LocalDateTime;
import java.util.Objects;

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
	private LocalDateTime tutoringAppointmentDate;

	/**
	 * tutoring appointment's time as start date time
	 */
	private LocalDateTime tutoringAppointmentStartDateTime;

	/**
	 * tutoring appointment's time as end date time
	 */
	private LocalDateTime tutoringAppointmentEndDateTime;
	
	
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
		setTutoringAppointmentDate(tutoringAppointment.getTutoringAppointmentDate());
		setTutoringAppointmentStartDateTime(tutoringAppointment.getTutoringAppointmentStartDateTime());
		setTutoringAppointmentEndDateTime(tutoringAppointment.getTutoringAppointmentEndDateTime());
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

	public LocalDateTime getTutoringAppointmentDate() {
		return tutoringAppointmentDate;
	}

	public void setTutoringAppointmentDate(LocalDateTime tutoringAppointmentDate) {
		this.tutoringAppointmentDate = tutoringAppointmentDate;
	}

	public LocalDateTime getTutoringAppointmentStartDateTime() {
		return tutoringAppointmentStartDateTime;
	}

	public void setTutoringAppointmentStartDateTime(LocalDateTime tutoringAppointmentStartDateTime) {
		this.tutoringAppointmentStartDateTime = tutoringAppointmentStartDateTime;
	}

	public LocalDateTime getTutoringAppointmentEndDateTime() {
		return tutoringAppointmentEndDateTime;
	}

	public void setTutoringAppointmentEndDateTime(LocalDateTime tutoringAppointmentEndDateTime) {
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

	@Override
	public int hashCode() {
		return Objects.hash(ServiceContract, accomplished, reminderEmailUser, tutoringAppointmentDate,
				tutoringAppointmentEndDateTime, tutoringAppointmentNo, tutoringAppointmentStartDateTime);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj instanceof ReminderEmailDto)
			return false;
		ReminderEmailDto other = (ReminderEmailDto) obj;
		
		return Objects.equals(ServiceContract, other.ServiceContract) && accomplished == other.accomplished
				&& Objects.equals(reminderEmailUser, other.reminderEmailUser)
				&& Objects.equals(tutoringAppointmentDate, other.tutoringAppointmentDate)
				&& Objects.equals(tutoringAppointmentEndDateTime, other.tutoringAppointmentEndDateTime)
				&& tutoringAppointmentNo == other.tutoringAppointmentNo
				&& Objects.equals(tutoringAppointmentStartDateTime, other.tutoringAppointmentStartDateTime);
	}
}

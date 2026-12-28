package edu.remad.tutoring3.dto;


import java.util.Objects;

import org.springframework.core.io.InputStreamSource;

import edu.remad.tutoring3.dto.reminderemail.ReminderEmailDto;

/**
 * Reminder data object 
 * 
 * @author edu.remad
 * @since 2026
 */
public class ReminderDto {

	private ReminderEmailDto reminderEmail;
	
	private String subject;
	
	private String html;
	
	private InputStreamSource attachment;

	public ReminderDto() {
		super();
	}

	public ReminderDto(ReminderEmailDto reminderEmail, String subject, String html, InputStreamSource attachment) {
		super();
		this.reminderEmail = reminderEmail;
		this.subject = subject;
		this.html = html;
		this.attachment = attachment;
	}

	public ReminderEmailDto getReminderEmail() {
		return reminderEmail;
	}

	public void setReminderEmail(ReminderEmailDto reminderEmail) {
		this.reminderEmail = reminderEmail;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getHtml() {
		return html;
	}

	public void setHtml(String html) {
		this.html = html;
	}

	public InputStreamSource getAttachment() {
		return attachment;
	}

	public void setAttachment(InputStreamSource attachment) {
		this.attachment = attachment;
	}

	@Override
	public int hashCode() {
		return Objects.hash(attachment, html, reminderEmail, subject);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ReminderDto other = (ReminderDto) obj;
		return Objects.equals(attachment, other.attachment) && Objects.equals(html, other.html)
				&& Objects.equals(reminderEmail, other.reminderEmail) && Objects.equals(subject, other.subject);
	}
}

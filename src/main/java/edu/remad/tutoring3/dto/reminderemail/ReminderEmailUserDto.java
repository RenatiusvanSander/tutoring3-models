package edu.remad.tutoring3.dto.reminderemail;

import java.util.Objects;

import edu.remad.tutoring3.dto.UserInfo;
import edu.remad.tutoring3.persistence.models.UserEntity;

public class ReminderEmailUserDto {

	private long userId;

	private String name;

	private String email;

	private Boolean emailVerified;

	private String givenName;

	private String familyName;

	private String preferredUsername;

	/**
	 * Copy-Constructor
	 * 
	 * @param user {@link UserInfo}
	 */
	public ReminderEmailUserDto(UserEntity user) {
		setUserId(user.getUserId());
		setName(user.getName());
		setEmail(user.getEmail());
		setEmailVerified(Boolean.valueOf(user.getEmailVerified()));
		setGivenName(user.getGivenName());
		setFamilyName(user.getFamilyName());
		setPreferredUsername(user.getPreferredUsername());
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Boolean getEmailVerified() {
		return emailVerified;
	}

	public void setEmailVerified(Boolean emailVerified) {
		this.emailVerified = emailVerified;
	}

	public String getGivenName() {
		return givenName;
	}

	public void setGivenName(String givenName) {
		this.givenName = givenName;
	}

	public String getFamilyName() {
		return familyName;
	}

	public void setFamilyName(String familyName) {
		this.familyName = familyName;
	}

	public String getPreferredUsername() {
		return preferredUsername;
	}

	public void setPreferredUsername(String preferredUsername) {
		this.preferredUsername = preferredUsername;
	}

	@Override
	public int hashCode() {
		return Objects.hash(email, emailVerified, familyName, givenName, name, preferredUsername, userId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ReminderEmailUserDto other = (ReminderEmailUserDto) obj;
		
		return Objects.equals(email, other.email) && Objects.equals(emailVerified, other.emailVerified)
				&& Objects.equals(familyName, other.familyName) && Objects.equals(givenName, other.givenName)
				&& Objects.equals(name, other.name) && Objects.equals(preferredUsername, other.preferredUsername)
				&& userId == other.userId;
	}
}

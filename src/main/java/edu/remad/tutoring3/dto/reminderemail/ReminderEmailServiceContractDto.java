package edu.remad.tutoring3.dto.reminderemail;

import java.util.Objects;

import edu.remad.tutoring3.persistence.models.ServiceContractEntity;

public class ReminderEmailServiceContractDto {

	/**
	 * service contract number as primary key
	 */
	private long serviceContractNo;

	/**
	 * name of service contract
	 */
	private String serviceContractName;

	/**
	 * description of service contract
	 */
	private String serviceContractDescription;
	
	/**
	 * Constructor
	 * 
	 * @param serviceContract {@link ServiceContractEntity}
	 */
	public ReminderEmailServiceContractDto(ServiceContractEntity serviceContract) {
		setServiceContractNo(serviceContract.getServiceContractNo());
		setServiceContractName(serviceContract.getServiceContractName());
		setServiceContractDescription(serviceContract.getServiceContractDescription());
	}

	public long getServiceContractNo() {
		return serviceContractNo;
	}

	public void setServiceContractNo(long serviceContractNo) {
		this.serviceContractNo = serviceContractNo;
	}

	public String getServiceContractName() {
		return serviceContractName;
	}

	public void setServiceContractName(String serviceContractName) {
		this.serviceContractName = serviceContractName;
	}

	public String getServiceContractDescription() {
		return serviceContractDescription;
	}

	public void setServiceContractDescription(String serviceContractDescription) {
		this.serviceContractDescription = serviceContractDescription;
	}

	@Override
	public int hashCode() {
		return Objects.hash(serviceContractDescription, serviceContractName, serviceContractNo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj instanceof ReminderEmailServiceContractDto)
			return false;
		ReminderEmailServiceContractDto other = (ReminderEmailServiceContractDto) obj;
		
		return Objects.equals(serviceContractDescription, other.serviceContractDescription)
				&& Objects.equals(serviceContractName, other.serviceContractName)
				&& serviceContractNo == other.serviceContractNo;
	}

}

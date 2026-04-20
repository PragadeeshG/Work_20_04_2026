package com.test1;

public class InlineEventLineageAuditTrail {
	private long auditId;
	private long eventLineageId;
	private String eventId;
	private String auditTimestamp;
	private String actionType;
	private String processingStage;
	private String serviceName;
	private String nodeIdentifier;
	private String validationStatus;
	private String errorCode;
	private String errorDescription;

	public InlineEventLineageAuditTrail() {

	}

	public InlineEventLineageAuditTrail(long auditId, long eventLineageId, String eventId, String auditTimestamp,
			String actionType, String processingStage, String serviceName, String nodeIdentifier,
			String validationStatus, String errorCode, String errorDescription) {
		super();
		this.auditId = auditId;
		this.eventLineageId = eventLineageId;
		this.eventId = eventId;
		this.auditTimestamp = auditTimestamp;
		this.actionType = actionType;
		this.processingStage = processingStage;
		this.serviceName = serviceName;
		this.nodeIdentifier = nodeIdentifier;
		this.validationStatus = validationStatus;
		this.errorCode = errorCode;
		this.errorDescription = errorDescription;
	}

	public long getAuditId() {
		return auditId;
	}

	public void setAuditId(long auditId) {
		this.auditId = auditId;
	}

	public long getEventLineageId() {
		return eventLineageId;
	}

	public void setEventLineageId(long eventLineageId) {
		this.eventLineageId = eventLineageId;
	}

	public String getEventId() {
		return eventId;
	}

	public void setEventId(String eventId) {
		this.eventId = eventId;
	}

	public String getAuditTimestamp() {
		return auditTimestamp;
	}

	public void setAuditTimestamp(String auditTimestamp) {
		this.auditTimestamp = auditTimestamp;
	}

	public String getActionType() {
		return actionType;
	}

	public void setActionType(String actionType) {
		this.actionType = actionType;
	}

	public String getProcessingStage() {
		return processingStage;
	}

	public void setProcessingStage(String processingStage) {
		this.processingStage = processingStage;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getNodeIdentifier() {
		return nodeIdentifier;
	}

	public void setNodeIdentifier(String nodeIdentifier) {
		this.nodeIdentifier = nodeIdentifier;
	}

	public String getValidationStatus() {
		return validationStatus;
	}

	public void setValidationStatus(String validationStatus) {
		this.validationStatus = validationStatus;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorDescription() {
		return errorDescription;
	}

	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}

}

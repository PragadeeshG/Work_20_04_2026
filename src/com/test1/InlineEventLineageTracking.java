package com.test1;

public class InlineEventLineageTracking {
	private long eventLineageId;
	private String eventId;
	private String eventType;
	private String eventTimestamp;
	private String sourceSystem;
	private String producerService;
	private String consumerService;
	private String eventTopic;
	private Integer partitionId;
	private long offsetValue;
	private String eventKey;
	private String correlationId;

	public InlineEventLineageTracking() {

	}

	public InlineEventLineageTracking(long eventLineageId, String eventId, String eventType, String eventTimestamp,
			String sourceSystem, String producerService, String consumerService, String eventTopic, Integer partitionId,
			long offsetValue, String eventKey, String correlationId) {
		super();
		this.eventLineageId = eventLineageId;
		this.eventId = eventId;
		this.eventType = eventType;
		this.eventTimestamp = eventTimestamp;
		this.sourceSystem = sourceSystem;
		this.producerService = producerService;
		this.consumerService = consumerService;
		this.eventTopic = eventTopic;
		this.partitionId = partitionId;
		this.offsetValue = offsetValue;
		this.eventKey = eventKey;
		this.correlationId = correlationId;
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

	public String getEventType() {
		return eventType;
	}

	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getEventTimestamp() {
		return eventTimestamp;
	}

	public void setEventTimestamp(String eventTimestamp) {
		this.eventTimestamp = eventTimestamp;
	}

	public String getSourceSystem() {
		return sourceSystem;
	}

	public void setSourceSystem(String sourceSystem) {
		this.sourceSystem = sourceSystem;
	}

	public String getProducerService() {
		return producerService;
	}

	public void setProducerService(String producerService) {
		this.producerService = producerService;
	}

	public String getConsumerService() {
		return consumerService;
	}

	public void setConsumerService(String consumerService) {
		this.consumerService = consumerService;
	}

	public String getEventTopic() {
		return eventTopic;
	}

	public void setEventTopic(String eventTopic) {
		this.eventTopic = eventTopic;
	}

	public Integer getPartitionId() {
		return partitionId;
	}

	public void setPartitionId(Integer partitionId) {
		this.partitionId = partitionId;
	}

	public long getOffsetValue() {
		return offsetValue;
	}

	public void setOffsetValue(long offsetValue) {
		this.offsetValue = offsetValue;
	}

	public String getEventKey() {
		return eventKey;
	}

	public void setEventKey(String eventKey) {
		this.eventKey = eventKey;
	}

	public String getCorrelationId() {
		return correlationId;
	}

	public void setCorrelationId(String correlationId) {
		this.correlationId = correlationId;
	}

}

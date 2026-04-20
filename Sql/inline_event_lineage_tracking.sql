create table if not exists inline_event_lineage_tracking(
event_lineage_id bigint not null,
event_id varchar(255) null,
event_type varchar(255) null,
event_timestamp varchar(255) null,
source_system varchar(255) null,
producer_service varchar(255) null,
consumer_service varchar(255) null,
event_topic varchar(255) null,
partition_id Integer null,
offset_value bigint null,
event_key varchar(255) null,
correlation_id varchar(255) null,
constraint inline_event_lineage_tracking_pk primary key(event_lineage_id));
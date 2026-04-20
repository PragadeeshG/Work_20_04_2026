create table if not exists inline_event_lineage_audit_trail(
audit_id bigint not null,
event_lineage_id bigint null,
event_id varchar(255) null,
audit_time_stamp varchar(255) null,
action_type varchar(255) null,
processing_stage varchar(255) null,
service_name varchar(255) null,
node_identifier varchar(255) null,
validation_status varchar(255) null,
error_code varchar(255) null,
error_description varchar(255) null,
constraint inline_event_lineage_audit_trail_pk primary key(audit_id));
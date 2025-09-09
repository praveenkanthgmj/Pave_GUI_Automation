CREATE TABLE sps_bts_raapcomreg_savesecondary_response_topic_source (
  KEY STRING,
  `VALUE` MAP<STRING, STRING>
) WITH (
  'connector' = 'kafka',
  'topic' = 'sps.bts.raapcomreg.savesecondary.response.topic',
  'properties.bootstrap.servers' = 'localhost:9092',
  'properties.group.id' = 'flink-consumer-group',
  'format' = 'json'
);

CREATE TABLE sps_bts_raapcomreg_savesecondary_response_queue_target (
  KEY STRING,
  `VALUE` MAP<STRING, STRING>
) WITH (
  'connector' = 'kafka',
  'topic' = 'sps.bts.raapcomreg.savesecondary.response.queue',
  'properties.bootstrap.servers' = 'localhost:9092',
  'properties.group.id' = 'flink-consumer-group',
  'format' = 'json'
);

INSERT INTO sps_bts_raapcomreg_savesecondary_response_queue_target
SELECT * FROM sps_bts_raapcomreg_savesecondary_response_topic_source;

------------------ End of Creating the flink sql for bridge : prj10373_pjanakiraman@psyncopate.com_PSY_Testing_Data_Prod.zip_bridge_1 ------------------
CREATE TABLE sps_bts_raap_directbusinesslink_response_topic_source (
  KEY STRING,
  `VALUE` MAP<STRING, STRING>
) WITH (
  'connector' = 'kafka',
  'topic' = 'sps.bts.raap.directbusinesslink.response.topic',
  'properties.bootstrap.servers' = 'localhost:9092',
  'properties.group.id' = 'flink-consumer-group',
  'format' = 'json'
);

CREATE TABLE sps_bts_raap_directbusinesslink_response_queue_target (
  KEY STRING,
  `VALUE` MAP<STRING, STRING>
) WITH (
  'connector' = 'kafka',
  'topic' = 'sps.bts.raap.directbusinesslink.response.queue',
  'properties.bootstrap.servers' = 'localhost:9092',
  'properties.group.id' = 'flink-consumer-group',
  'format' = 'json'
);

INSERT INTO sps_bts_raap_directbusinesslink_response_queue_target
SELECT * FROM sps_bts_raap_directbusinesslink_response_topic_source;

------------------ End of Creating the flink sql for bridge : prj10373_pjanakiraman@psyncopate.com_PSY_Testing_Data_Prod.zip_bridge_2 ------------------
CREATE TABLE sps_bts_raap_secondaryattributes_response_topic_source (
  KEY STRING,
  `VALUE` MAP<STRING, STRING>
) WITH (
  'connector' = 'kafka',
  'topic' = 'sps.bts.raap.secondaryattributes.response.topic',
  'properties.bootstrap.servers' = 'localhost:9092',
  'properties.group.id' = 'flink-consumer-group',
  'format' = 'json'
);

CREATE TABLE sps_bts_raap_secondaryattributes_response_queue_target (
  KEY STRING,
  `VALUE` MAP<STRING, STRING>
) WITH (
  'connector' = 'kafka',
  'topic' = 'sps.bts.raap.secondaryattributes.response.queue',
  'properties.bootstrap.servers' = 'localhost:9092',
  'properties.group.id' = 'flink-consumer-group',
  'format' = 'json'
);

INSERT INTO sps_bts_raap_secondaryattributes_response_queue_target
SELECT * FROM sps_bts_raap_secondaryattributes_response_topic_source;

------------------ End of Creating the flink sql for bridge : prj10373_pjanakiraman@psyncopate.com_PSY_Testing_Data_Prod.zip_bridge_3 ------------------
read -p "Enter no of partitions [3]: " partitions
partition_count=${partitions:-3}
confluent kafka topic create DEV_PROD --partitions $partition_count
confluent kafka topic create JMS Queue Receiver_Care_Queue --partitions $partition_count --config retention.ms=0
confluent kafka topic create JMS_Samson_NAP_DATASERVICE_QUEUE --partitions $partition_count
confluent kafka topic create MY.QUEUE --partitions $partition_count
confluent kafka topic create PSYTesting.ESB.Plan.BRIDGE.Plan.Status.ReceivePlanStatusChangePINDecode.V1_0 --partitions $partition_count --config retention.ms=0
confluent kafka topic create Sales.UnAudited.OTDB.Returns.COL.Queue --partitions $partition_count --config retention.ms=0
confluent kafka topic create activemq_producer --partitions $partition_count
confluent kafka topic create my-topic --partitions $partition_count
confluent kafka topic create sps.bts.notification.action.request.queue --partitions $partition_count
confluent kafka topic create sps.bts.notification.action.response.queue --partitions $partition_count
confluent kafka topic create sps.bts.notification.details.request.queue --partitions $partition_count
confluent kafka topic create sps.bts.onlinerequest.receive.topic --partitions $partition_count
confluent kafka topic create sps.bts.raap.directbusinesslink.response.topic --partitions $partition_count
confluent kafka topic create sps.bts.raap.secondaryattributes.response.topic --partitions $partition_count
confluent kafka topic create sps.bts.reqservice.receive.topic --partitions $partition_count
confluent kafka topic create sps.bts.search.request.receive.topic --partitions $partition_count
confluent kafka topic create sps.bts.session.validate.json.request.queue --partitions $partition_count --config retention.ms=60000
confluent kafka topic create sps.bts.session.validate.json.response.queue --partitions $partition_count --config retention.ms=60000

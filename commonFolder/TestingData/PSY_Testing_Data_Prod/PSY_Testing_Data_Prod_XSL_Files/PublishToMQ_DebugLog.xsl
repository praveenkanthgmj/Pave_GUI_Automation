<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx6="http://www.tibco.com/ns/no_namespace_schema_location/INT2001/Shared%20Resources/XML%20Schemas/2001_MIDBUpdate_ManageItems_1.0.xsd" xmlns:pfx7="http://www.tibco.com/ns/no_namespace_schema_location/INT2001/Shared%20Resources/XML%20Schemas/2001_MIDBDelete_ManageItems_1.0.xsd" xmlns:pfx8="http://www.tibco.com/schemas/Folder/INT2001.xsd" xmlns:pfx9="http://www.tibco.com/ns/no_namespace_schema_location/INT2001/Shared%20Resources/XML%20Schemas/2001_Sterling_ManageItems_1.0.xsd" xmlns:pfx="http://www.tibco.com/ns/no_namespace_schema_location/INT2001/Shared%20Resources/XML%20Schemas/2004_MIDB_ManageItems_1.0.xsd" xmlns:pfx2="http://www.tibco.com/ns/no_namespace_schema_location/INT2001/Shared%20Resources/XML%20Schemas/2001_MIDB_ManageItems_1.0.xsd" xmlns:ns="http://www.tibco.com/pe/CheckpointSchema" xmlns:pfx3="http://www.tibco.com/ns/no_namespace_schema_location/INT2001/Shared%20Resources/XML%20Schemas/2001_D_SterlingUpdate_XSD.xsd" xmlns:pfx4="http://www.tibco.com/ns/no_namespace_schema_location/INT2001/Shared%20Resources/XML%20Schemas/2001_D_SterlingDelete_XSD.xsd" xmlns:pfx5="http://www.tibco.com/ns/no_namespace_schema_location/INT2001/Shared%20Resources/XML%20Schemas/2001_MIDBCreate_ManageItems_1.0.xsd" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:ns0="www.tibco.com/plugin/Sleep" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns2="http://www.tibco.com/xmlns/ae2xsd/2002/05/ae/MQSeries" xmlns:ns1="http://www.tibco.com/pe/DeployedVarsType" xmlns:ns4="http://www.tibco.com/pe/LoanTypes" xmlns:ns3="http://www.tibco.com/xmlns/ae2xsd/2002/05/ae/INT2001" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns6="http://www.jcp.com/schemas/BWCLER/LogMessage" xmlns:ns5="http://www.tibco.com/namespaces/tnt/plugins/jms" xmlns:ns8="http://schema.jcpenney.com/Merchandising/ContractOrdering/POMPoPublish/CpybookJMSHeader/v1" xmlns:ns7="http://www.tibco.com/namespaces/tnt/plugins/file/v2" xmlns:BW="java://com.tibco.pe.core.JavaCustomXPATHFunctions" xmlns:ns9="http://schema.jcpenney.com/schemas/BWLER/LogMessage" xmlns:ns10="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:pfx11="http://schema.jcpenney.com/Merchandising/ContractOrdering/PurchaseOrderPublish/v1" xmlns:pfx12="http://schema.jcpenney.com/Technical/Email/SendEmail/v1" xmlns:pfx10="http://schema.jcpenney.com/Technical/Logging/Logger.xsd" xmlns:pfx13="http://schema.jcpenney.com/Marketing/Customer/TQUpdate/v1" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_processContext" select="/container/processContext"/>
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="JMS-Queue-Receiver" select="/container/JMS-Queue-Receiver"/>
		<ns9:LogMessage>
			<LogLevel>
				<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/BWLER/LogLevels/glbDEBUG"/>
			</LogLevel>
			<ProcessId>
				<xsl:value-of select="$_processContext/ns4:ProcessContext/ProcessId"/>
			</ProcessId>
			<ProjectName>
				<xsl:value-of select="$_processContext/ns4:ProcessContext/ProjectName"/>
			</ProjectName>
			<ProcessName>
				<xsl:value-of select="BW:getCurrentProcessName($_processContext/ns4:ProcessContext/ProcessId)"/>
			</ProcessName>
			<xsl:if test="$JMS-Queue-Receiver/ns5:ActivityOutput/JMSHeaders/ns5:JMSMessageID">
				<JMSMessageID>
					<xsl:value-of select="$JMS-Queue-Receiver/ns5:ActivityOutput/JMSHeaders/ns5:JMSMessageID"/>
				</JMSMessageID>
			</xsl:if>
			<MessageCode>
				<xsl:value-of select="&quot;Debug Log&quot;"/>
			</MessageCode>
			<Message>
				<xsl:value-of select="&quot;Received CPOS Adjustment Message&quot;"/>
			</Message>
			<Payload>
				<xsl:value-of select="tib:base64-to-string($JMS-Queue-Receiver/ns5:ActivityOutput/Body , &quot;Cp500&quot;)"/>
			</Payload>
		</ns9:LogMessage>
	</xsl:template>
</xsl:stylesheet>
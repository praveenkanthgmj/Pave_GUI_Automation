<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:ns1="http://psyncopate.io/pe/DeployedVarsType" xmlns:ns4="http://psyncopate.io/pe/LoanTypes" xmlns:ns5="http://psyncopate.io/namespaces/tnt/plugins/jms" xmlns:ns9="http://schema.jcpenney.com/schemas/BWLER/LogMessage" xmlns:pd="http://xmlns.psyncopate.io/bw/process/2003" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_processContext" select="/container/processContext"/>
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="JMS-Queue-Receiver" select="/container/JMS-Queue-Receiver"/>
		<ns9:LogMessage>
			<LogLevel>
				<!--External input reference is applicable -->
				<!--Global variable reference not found-->
				<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/BWLER/LogLevels/glbDEBUG"/>
			</LogLevel>
			<ProcessId>
				<!--External input reference is applicable -->
				<xsl:value-of select="$_processContext/ns4:ProcessContext/ProcessId"/>
			</ProcessId>
			<ProjectName>
				<!--External input reference is applicable -->
				<xsl:value-of select="$_processContext/ns4:ProcessContext/ProjectName"/>
			</ProjectName>
			<ProcessName>
				<xsl:value-of select="//pd:ProcessDefinition/pd:name/text()"/>
			</ProcessName>
			<!--External input reference is applicable -->
			<xsl:if test="$JMS-Queue-Receiver/ns5:ActivityOutput/JMSHeaders/ns5:JMSMessageID">
				<JMSMessageID>
					<!--External input reference is applicable -->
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
				<xsl:value-of select="saxon:base64Binary-to-string($JMS-Queue-Receiver/ns5:ActivityOutput/Body , &quot;Cp500&quot;,'UTF-8')"/>
			</Payload>
		</ns9:LogMessage>
	</xsl:template>
</xsl:stylesheet>
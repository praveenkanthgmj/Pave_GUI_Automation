<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:pfx="http://www.psyncopate.com/Applications/WSC/ApplicationServiceInterfaces/WSCCommon" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:ns="http://www.tibco.com/pe/EngineTypes" xmlns:ns2="http://xmlns.example.com/unique/default/namespace/1073503881527" xmlns:ns1="http://www.tibco.com/pe/DeployedVarsType" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_processContext" select="/container/processContext"/>
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="Start" select="/container/Start"/>
		<ns2:Log_Resync_Message>
			<ns2:key>
				<xsl:value-of select="$Start/root/key"/>
			</ns2:key>
			<ns2:type>
				<xsl:value-of select="$Start/root/MsgType"/>
			</ns2:type>
			<ns2:iap_name>
				<xsl:value-of select="&quot;WEBSELFCARE&quot;"/>
			</ns2:iap_name>
			<ns2:process_name>
				<xsl:value-of select="$Start/root/process_name"/>
			</ns2:process_name>
			<ns2:process_machine>
				<xsl:value-of select="$_processContext/ns:ProcessContext/EngineName"/>
			</ns2:process_machine>
			<xsl:if test="$Start/root/pfx:ErrorReport/pfx:MsgCode">
				<ns2:msg_code>
					<xsl:value-of select="$Start/root/pfx:ErrorReport/pfx:MsgCode"/>
				</ns2:msg_code>
			</xsl:if>
			<ns2:message>
				<xsl:value-of select="$Start/root/pfx:ErrorReport/pfx:Msg"/>
			</ns2:message>
			<xsl:if test="$Start/root/pfx:ErrorReport/pfx:StackTrace">
				<ns2:stack_trace>
					<xsl:value-of select="$Start/root/pfx:ErrorReport/pfx:StackTrace"/>
				</ns2:stack_trace>
			</xsl:if>
			<xsl:if test="$Start/root/pfx:ErrorReport/pfx:ProcessStack">
				<ns2:process_stack>
					<xsl:value-of select="$Start/root/pfx:ErrorReport/pfx:ProcessStack"/>
				</ns2:process_stack>
			</xsl:if>
			<xsl:if test="$Start/root/subject">
				<ns2:source_subject>
					<xsl:value-of select="$Start/root/subject"/>
				</ns2:source_subject>
			</xsl:if>
			<ns2:time_stamp>
				<xsl:value-of select="current-dateTime()"/>
			</ns2:time_stamp>
			<ns2:log_method>
				<xsl:value-of select="&quot;PUB&quot;"/>
			</ns2:log_method>
			<ns2:log_level>
				<xsl:value-of select="if (upper-case($Start/root/servicePartnerId)='MKB') then $_globalVariables/ns1:GlobalVariables/PHS/Logging/ServicePartner_Logging_Level  else  $_globalVariables/ns1:GlobalVariables/PHS/Env/Adapters/SOAP/WSC_LogLevel_SoapLayer"/>
			</ns2:log_level>
		</ns2:Log_Resync_Message>
	</xsl:template>
</xsl:stylesheet>
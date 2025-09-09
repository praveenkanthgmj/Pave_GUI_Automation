<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:ns="http://psyncopate.io/pe/EngineTypes" xmlns:ns1="http://psyncopate.io/pe/DeployedVarsType" xmlns:ns2="http://xmlns.example.com/unique/default/namespace/1073503881527" xmlns:pfx="http://www.psyncopate.com/Applications/WSC/ApplicationServiceInterfaces/WSCCommon" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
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
				<!--External input reference is applicable -->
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
				<!--Global variable reference not found-->
				<xsl:value-of select="if (upper-case($Start/root/servicePartnerId)='MKB') then $_globalVariables/ns1:GlobalVariables/PHS/Logging/ServicePartner_Logging_Level  else  1"/>
			</ns2:log_level>
		</ns2:Log_Resync_Message>
	</xsl:template>
</xsl:stylesheet>
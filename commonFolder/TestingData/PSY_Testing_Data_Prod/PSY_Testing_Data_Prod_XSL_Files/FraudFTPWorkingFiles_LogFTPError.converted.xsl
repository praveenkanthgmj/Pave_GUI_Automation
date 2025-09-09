<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:ns="http://psyncopate.io/pe/DeployedVarsType" xmlns:ns2="http://psyncopate.io/pe/LoanTypes" xmlns:pfx="http://xmlns.example.com/unique/default/namespace/1073503881527" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="currentFile" select="/container/currentFile"/>
		<xsl:variable name="_processContext" select="/container/processContext"/>
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="_error_Call-SFTPRename" select="/container/error_Call-SFTPRename"/>
		<xsl:variable name="_error_Call-SFTPPut" select="/container/error_Call-SFTPPut"/>
		<xsl:choose>
			<!--External input reference is applicable -->
			<xsl:when test="exists($_error_Call-SFTPPut/pfx:Error_Short_Message)">
				<pfx:Log_Resync_Message>
					<pfx:key>
						<xsl:value-of select="concat('FTPFilesToFraud_',current-dateTime())"/>
					</pfx:key>
					<pfx:type>
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/App/Global/ExceptionHandler/ExpHandler_Type_ERROR"/>
					</pfx:type>
					<pfx:iap_name>
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/App/Fraud/Fraud_IAPName"/>
					</pfx:iap_name>
					<pfx:process_name>
						<xsl:value-of select="&quot;FTPFilesToFraud&quot;"/>
					</pfx:process_name>
					<pfx:process_machine>
						<!--External input reference is applicable -->
						<!--External input reference is applicable -->
						<xsl:value-of select="$_processContext/ns2:ProcessContext/LoanName"/>
					</pfx:process_machine>
					<!--External input reference is applicable -->
					<xsl:if test="$_error_Call-SFTPPut/pfx:Error_Short_Message/pfx:msg_code">
						<pfx:msg_code>
							<!--External input reference is applicable -->
							<xsl:value-of select="$_error_Call-SFTPPut/pfx:Error_Short_Message/pfx:msg_code"/>
						</pfx:msg_code>
					</xsl:if>
					<pfx:message>
						<!--External input reference is applicable -->
						<xsl:value-of select="$_error_Call-SFTPPut/pfx:Error_Short_Message/pfx:message"/>
					</pfx:message>
					<pfx:stack_trace>
						<!--External input reference is applicable -->
						<xsl:value-of select="$_error_Call-SFTPPut/pfx:Error_Short_Message/pfx:stack_trace"/>
					</pfx:stack_trace>
					<pfx:process_stack>
						<!--External input reference is applicable -->
						<xsl:value-of select="$_error_Call-SFTPPut/pfx:Error_Short_Message/pfx:process_stack"/>
					</pfx:process_stack>
					<pfx:source_subject>
						<!--Global variable reference not found-->
						<!--Global variable reference not found-->
						<xsl:value-of select="concat(&quot;PHANDSET.&quot;,$_globalVariables/ns:GlobalVariables/PHS/Env/Env_Name,&quot;.FRAUD&quot;)"/>
					</pfx:source_subject>
					<pfx:debug_data>
						<xsl:value-of select="concat(&quot;File Name = &quot;, $currentFile/fileInfo/fullName)"/>
					</pfx:debug_data>
					<pfx:action>
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/App/Global/ExceptionHandler/ExpHandler_Action_Notify"/>
					</pfx:action>
					<pfx:time_stamp>
						<xsl:value-of select="current-dateTime()"/>
					</pfx:time_stamp>
					<pfx:log_method>
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/Logging/Fraud/Log_Method"/>
					</pfx:log_method>
					<pfx:log_level>
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/Logging/Fraud/LogLevel"/>
					</pfx:log_level>
				</pfx:Log_Resync_Message>
			</xsl:when>
			<xsl:otherwise>
				<pfx:Log_Resync_Message>
					<pfx:key>
						<xsl:value-of select="concat('FTPFilesToFraud_',current-dateTime())"/>
					</pfx:key>
					<pfx:type>
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/App/Global/ExceptionHandler/ExpHandler_Type_ERROR"/>
					</pfx:type>
					<pfx:iap_name>
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/App/Fraud/Fraud_IAPName"/>
					</pfx:iap_name>
					<pfx:process_name>
						<xsl:value-of select="&quot;FTPFilesToFraud&quot;"/>
					</pfx:process_name>
					<pfx:process_machine>
						<!--External input reference is applicable -->
						<!--External input reference is applicable -->
						<xsl:value-of select="$_processContext/ns2:ProcessContext/LoanName"/>
					</pfx:process_machine>
					<!--External input reference is applicable -->
					<xsl:if test="$_error_Call-SFTPRename/pfx:Error_Short_Message/pfx:msg_code">
						<pfx:msg_code>
							<!--External input reference is applicable -->
							<xsl:value-of select="$_error_Call-SFTPRename/pfx:Error_Short_Message/pfx:msg_code"/>
						</pfx:msg_code>
					</xsl:if>
					<pfx:message>
						<!--External input reference is applicable -->
						<xsl:value-of select="$_error_Call-SFTPRename/pfx:Error_Short_Message/pfx:message"/>
					</pfx:message>
					<pfx:stack_trace>
						<!--External input reference is applicable -->
						<xsl:value-of select="$_error_Call-SFTPRename/pfx:Error_Short_Message/pfx:stack_trace"/>
					</pfx:stack_trace>
					<pfx:process_stack>
						<!--External input reference is applicable -->
						<xsl:value-of select="$_error_Call-SFTPRename/pfx:Error_Short_Message/pfx:process_stack"/>
					</pfx:process_stack>
					<pfx:source_subject>
						<!--Global variable reference not found-->
						<!--Global variable reference not found-->
						<xsl:value-of select="concat(&quot;PHANDSET.&quot;,$_globalVariables/ns:GlobalVariables/PHS/Env/Env_Name,&quot;.FRAUD&quot;)"/>
					</pfx:source_subject>
					<pfx:debug_data>
						<xsl:value-of select="concat(&quot;File Name = &quot;, $currentFile/fileInfo/fullName)"/>
					</pfx:debug_data>
					<pfx:action>
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/App/Global/ExceptionHandler/ExpHandler_Action_Notify"/>
					</pfx:action>
					<pfx:time_stamp>
						<xsl:value-of select="current-dateTime()"/>
					</pfx:time_stamp>
					<pfx:log_method>
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/Logging/Fraud/Log_Method"/>
					</pfx:log_method>
					<pfx:log_level>
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<!--External input reference is applicable -->
						<!--Global variable reference not found-->
						<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/Logging/Fraud/LogLevel"/>
					</pfx:log_level>
				</pfx:Log_Resync_Message>
			</xsl:otherwise>
		</xsl:choose>
	</xsl:template>
</xsl:stylesheet>
<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:ns4="http://psyncopate.io/pe/DeployedVarsType" xmlns:ns6="http://psyncopate.io/pe/LoanTypes" xmlns:pfx="http://xmlns.example.com/unique/default/namespace/1073503881527" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="currentFile" select="/container/currentFile"/>
		<xsl:variable name="_processContext" select="/container/processContext"/>
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="_error" select="/container/error"/>
		<pfx:Log_Resync_Message>
			<pfx:key>
				<!--External input reference is applicable -->
				<xsl:value-of select="$currentFile/fileName"/>
			</pfx:key>
			<pfx:type>
				<!--External input reference is applicable -->
				<!--Global variable reference not found-->
				<xsl:value-of select="$_globalVariables/ns4:GlobalVariables/PHS/App/Global/ExceptionHandler/ExpHandler_Type_ERROR"/>
			</pfx:type>
			<pfx:iap_name>
				<!--External input reference is applicable -->
				<!--Global variable reference not found-->
				<xsl:value-of select="$_globalVariables/ns4:GlobalVariables/PHS/App/PaymentTech/CreditCard_IAP_Name"/>
			</pfx:iap_name>
			<pfx:process_name>
				<xsl:value-of select="&quot;PaymentTechReplaceCreditCardSrcASF&quot;"/>
			</pfx:process_name>
			<pfx:process_machine>
				<!--External input reference is applicable -->
				<xsl:value-of select="$_processContext/ns6:ProcessContext/LoanName"/>
			</pfx:process_machine>
			<!--External input reference is applicable -->
			<xsl:if test="$_error/ns6:ErrorReport/MsgCode">
				<pfx:msg_code>
					<!--External input reference is applicable -->
					<xsl:value-of select="$_error/ns6:ErrorReport/MsgCode"/>
				</pfx:msg_code>
			</xsl:if>
			<pfx:message>
				<!--External input reference is applicable -->
				<xsl:value-of select="$_error/ns6:ErrorReport/Msg"/>
			</pfx:message>
			<pfx:stack_trace>
				<!--External input reference is applicable -->
				<xsl:value-of select="$_error/ns6:ErrorReport/StackTrace"/>
			</pfx:stack_trace>
			<pfx:process_stack>
				<!--External input reference is applicable -->
				<xsl:value-of select="$_error/ns6:ErrorReport/ProcessStack"/>
			</pfx:process_stack>
			<pfx:action>
				<!--External input reference is applicable -->
				<!--Global variable reference not found-->
				<xsl:value-of select="$_globalVariables/ns4:GlobalVariables/PHS/App/Global/ExceptionHandler/ExpHandler_Action_Notify"/>
			</pfx:action>
			<pfx:log_method>
				<!--External input reference is applicable -->
				<!--Global variable reference not found-->
				<xsl:value-of select="$_globalVariables/ns4:GlobalVariables/PHS/Logging/PaymentTech/PaymentTech_Log_Method"/>
			</pfx:log_method>
			<pfx:log_level>
				<!--External input reference is applicable -->
				<!--Global variable reference not found-->
				<xsl:value-of select="$_globalVariables/ns4:GlobalVariables/PHS/Logging/PaymentTech/PaymentTech_Log_Level"/>
			</pfx:log_level>
		</pfx:Log_Resync_Message>
	</xsl:template>
</xsl:stylesheet>
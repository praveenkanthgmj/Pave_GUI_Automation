<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx="http://xmlns.example.com/unique/default/namespace/1073503881527" xmlns:pfx2="http://tibco.psyncopate.com/shared%20resources/timer" xmlns:pfx3="http://www.phandset.com/uan/ApplicationInterfaces/Samson/ASI/CollectionPaymentSchema" xmlns:ns="http://www.psyncopate.com/Shared%20Resources/Schemas/psyncopateBaseSchema" xmlns:pfx4="http://www.phandset.com/uan/ApplicationInterfaces/Samson/ASI/ASICollectionPaymentSchema" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:ns0="http://www.psyncopate.com/PaymentTech" xmlns:ns2="http://www.phandset.com/uan/ApplicationInterfaces/ShareResources/AccessSQLSchema" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns1="http://www.phandset.com/Shared%20Resources/Schemas/Jobimages" xmlns:ns4="http://www.tibco.com/pe/DeployedVarsType" xmlns:ns3="http://www.phandset.com/Applications/Samson/ApplicationShared%20Resources/Schema/Collection/SamsonQueryCollectionPaymentMaxEntSeqNum" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns6="http://www.tibco.com/pe/LoanTypes" xmlns:ns5="http://www.tibco.com/namespaces/tnt/plugins/file" xmlns:ns7="http://www.tibco.com/namespaces/tnt/plugins/jms" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="currentFile" select="/container/currentFile"/>
		<xsl:variable name="_processContext" select="/container/processContext"/>
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="_error" select="/container/error"/>
		<pfx:Log_Resync_Message>
			<pfx:key>
				<xsl:value-of select="$currentFile/fileName"/>
			</pfx:key>
			<pfx:type>
				<xsl:value-of select="$_globalVariables/ns4:GlobalVariables/PHS/App/Global/ExceptionHandler/ExpHandler_Type_ERROR"/>
			</pfx:type>
			<pfx:iap_name>
				<xsl:value-of select="$_globalVariables/ns4:GlobalVariables/PHS/App/PaymentTech/CreditCard_IAP_Name"/>
			</pfx:iap_name>
			<pfx:process_name>
				<xsl:value-of select="&quot;PaymentTechReplaceCreditCardSrcASF&quot;"/>
			</pfx:process_name>
			<pfx:process_machine>
				<xsl:value-of select="$_processContext/ns6:ProcessContext/LoanName"/>
			</pfx:process_machine>
			<xsl:if test="$_error/ns6:ErrorReport/MsgCode">
				<pfx:msg_code>
					<xsl:value-of select="$_error/ns6:ErrorReport/MsgCode"/>
				</pfx:msg_code>
			</xsl:if>
			<pfx:message>
				<xsl:value-of select="$_error/ns6:ErrorReport/Msg"/>
			</pfx:message>
			<pfx:stack_trace>
				<xsl:value-of select="$_error/ns6:ErrorReport/StackTrace"/>
			</pfx:stack_trace>
			<pfx:process_stack>
				<xsl:value-of select="$_error/ns6:ErrorReport/ProcessStack"/>
			</pfx:process_stack>
			<pfx:action>
				<xsl:value-of select="$_globalVariables/ns4:GlobalVariables/PHS/App/Global/ExceptionHandler/ExpHandler_Action_Notify"/>
			</pfx:action>
			<pfx:log_method>
				<xsl:value-of select="$_globalVariables/ns4:GlobalVariables/PHS/Logging/PaymentTech/PaymentTech_Log_Method"/>
			</pfx:log_method>
			<pfx:log_level>
				<xsl:value-of select="$_globalVariables/ns4:GlobalVariables/PHS/Logging/PaymentTech/PaymentTech_Log_Level"/>
			</pfx:log_level>
		</pfx:Log_Resync_Message>
	</xsl:template>
</xsl:stylesheet>
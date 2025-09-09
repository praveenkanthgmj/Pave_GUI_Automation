<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:GUIDUtilities="java://psyncopate.io.psg.bwutils.BwGUID" xmlns:ns="http://psyncopate.io/namespaces/tnt/plugins/jms" xmlns:ns1="http://psyncopate.io/pe/DeployedVarsType" xmlns:ns2="http://psyncopate.io/pe/LoanTypes" xmlns:ns6="http://psyncopate.io/PSYtesting/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:ns8="http://psyncopate.io/PSYtesting/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="_error_ParsePlanStatusChangeEventDataXML" select="/container/error_ParsePlanStatusChangeEventDataXML"/>
		<xsl:variable name="_error_ParsePSYTestingEventXML" select="/container/error_ParsePSYTestingEventXML"/>
		<xsl:variable name="_error" select="/container/error"/>
		<xsl:variable name="ReceivePlanStatusChangeEventPINDecode" select="/container/ReceivePlanStatusChangeEventPINDecode"/>
		<root>
			<xsl:choose xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
				<!--External input reference is applicable -->
				<xsl:when test="exists($_error_ParsePSYTestingEventXML/ActivityErrors)">
					<ns8:ExceptionRequest>
						<ns6:Header>
							<ns6:ApplicationID>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjCLEHeader/ApplicationID"/>
							</ns6:ApplicationID>
							<ns6:ComponentName>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/BranchesPlanService/PinDecoder/PinDecoderComponentName"/>
							</ns6:ComponentName>
							<ns6:Hostname>
								<xsl:value-of select="custom:getHostName()"/>
							</ns6:Hostname>
							<ns6:Timestamp>
								<xsl:value-of select="current-dateTime()"/>
							</ns6:Timestamp>
							<ns6:Message>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjErrorMessages/GenericException"/>
							</ns6:Message>
							<ns6:Transaction>
								<xsl:copy-of select="($ReceivePlanStatusChangeEventPINDecode/ns:ActivityOutput)"/>
							</ns6:Transaction>
						</ns6:Header>
						<ExceptionCode>
							<!--External input reference is applicable -->
							<!--Global variable reference not found-->
							<!--External input reference is applicable -->
							<!--Global variable reference not found-->
							<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ExceCLE/ParseException"/>
						</ExceptionCode>
						<StackTrace>
							<!--External input reference is applicable -->
							<xsl:copy-of select="($_error/ns2:ErrorReport)"/>
						</StackTrace>
					</ns8:ExceptionRequest>
				</xsl:when>
				<!--External input reference is applicable -->
				<xsl:when test="exists($_error_ParsePlanStatusChangeEventDataXML/ActivityErrors)">
					<ns8:ExceptionRequest>
						<ns6:Header>
							<ns6:ApplicationID>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjCLEHeader/ApplicationID"/>
							</ns6:ApplicationID>
							<ns6:ComponentName>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/BranchesPlanService/PinDecoder/PinDecoderComponentName"/>
							</ns6:ComponentName>
							<ns6:Hostname>
								<xsl:value-of select="custom:getHostName()"/>
							</ns6:Hostname>
							<ns6:Timestamp>
								<xsl:value-of select="current-dateTime()"/>
							</ns6:Timestamp>
							<ns6:Message>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjErrorMessages/GenericException"/>
							</ns6:Message>
							<ns6:Transaction>
								<xsl:copy-of select="($ReceivePlanStatusChangeEventPINDecode/ns:ActivityOutput)"/>
							</ns6:Transaction>
						</ns6:Header>
						<ExceptionCode>
							<!--External input reference is applicable -->
							<!--Global variable reference not found-->
							<!--External input reference is applicable -->
							<!--Global variable reference not found-->
							<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ExceCLE/ParseException"/>
						</ExceptionCode>
						<StackTrace>
							<!--External input reference is applicable -->
							<xsl:copy-of select="($_error/ns2:ErrorReport)"/>
						</StackTrace>
					</ns8:ExceptionRequest>
				</xsl:when>
				<xsl:otherwise>
					<ns8:ExceptionRequest>
						<ns6:Header>
							<ns6:ApplicationID>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjCLEHeader/ApplicationID"/>
							</ns6:ApplicationID>
							<ns6:ComponentName>
								<!--Global variable reference not found-->
								<xsl:value-of select="concat($_globalVariables/ns1:GlobalVariables/BranchesPlanService/ComponentName_PlanStatusChangeInbd,$_globalVariables/ns1:GlobalVariables/Branches/ID)"/>
							</ns6:ComponentName>
							<ns6:Hostname>
								<xsl:value-of select="custom:getHostName()"/>
							</ns6:Hostname>
							<ns6:Timestamp>
								<xsl:value-of select="current-dateTime()"/>
							</ns6:Timestamp>
							<ns6:TransactionDomain>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjCLEHeader/TransactionDomain"/>
							</ns6:TransactionDomain>
							<ns6:TransactionType>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjCLEHeader/TransactionType"/>
							</ns6:TransactionType>
							<ns6:TransactionID>
								<xsl:value-of select="if (normalize-space($ReceivePlanStatusChangeEventPINDecode/ns:ActivityOutput/OtherProperties/EventTransactionID)!=&quot;&quot;) then $ReceivePlanStatusChangeEventPINDecode/ns:ActivityOutput/OtherProperties/EventTransactionID else GUIDUtilities:newGUID()"/>
							</ns6:TransactionID>
							<ns6:Message>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjErrorMessages/GenericException"/>
							</ns6:Message>
							<ns6:Transaction>
								<xsl:copy-of select="($ReceivePlanStatusChangeEventPINDecode/ns:ActivityOutput)"/>
							</ns6:Transaction>
						</ns6:Header>
						<ExceptionCode>
							<!--External input reference is applicable -->
							<!--Global variable reference not found-->
							<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ExceCLE/GenericException"/>
						</ExceptionCode>
						<StackTrace>
							<!--External input reference is applicable -->
							<xsl:copy-of select="($_error/ns2:ErrorReport)"/>
						</StackTrace>
						<NotificationChannel>
							<!--External input reference is applicable -->
							<!--Global variable reference not found-->
							<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/DestQueuesCLE/NotificationQueue"/>
						</NotificationChannel>
					</ns8:ExceptionRequest>
				</xsl:otherwise>
			</xsl:choose>
		</root>
	</xsl:template>
	<xsl:function name="custom:getHostName">
		<xsl:value-of select="'localhost'"/>
	</xsl:function>
</xsl:stylesheet>
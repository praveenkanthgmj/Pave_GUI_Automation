<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx="http://www.psytesting.com/PSYTesting/Common/CustomerUpdate/V1_0" xmlns:pfx2="http://psytesting.com/PSYTesting/ESB/Internal/Standard/common/V1_0" xmlns:pfx3="http://www.psytesting.com/PSYTesting/ERO/Recon/Plan/PlanETA/V1_0" xmlns:ns="http://www.tibco.com/namespaces/tnt/plugins/jms" xmlns:GUIDUtilities="java://com.tibco.psg.bwutils.BwGUID" xmlns:pfx4="http://www.psytesting.com/PSYTesting/Plan/Recon/ReconNotification/ReconEvent/V1_0" xmlns:pfx5="http://www.psytesting.com/PSYTesting/Plan/PlanStatusChange/V1_0" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns2="http://www.tibco.com/pe/LoanTypes" xmlns:ns1="http://www.tibco.com/pe/DeployedVarsType" xmlns:ns4="http://www.tibco.com/Customer/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:ns3="http://www.tibco.com/Customer/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:ns6="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns5="http://psytesting.com/PSYTesting/ESB/Internal/Standard/KMXESBJmsProperties/V1_0" xmlns:ns8="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:ns7="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:ns13="http://www.tibco.com/Customer/CommonLE/namespace/Public/Logging/CustomerLogRequest.xsd" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:ns12="http://www.tibco.com/Customer/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:BW="java://com.tibco.pe.core.JavaCustomXPATHFunctions" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="_error_ParsePlanStatusChangeEventDataXML" select="/container/error_ParsePlanStatusChangeEventDataXML"/>
		<xsl:variable name="_error_ParsePSYTestingEventXML" select="/container/error_ParsePSYTestingEventXML"/>
		<xsl:variable name="_error" select="/container/error"/>
		<xsl:variable name="ReceivePlanStatusChangeEventPINDecode" select="/container/ReceivePlanStatusChangeEventPINDecode"/>
		<root>
			<xsl:choose xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
				<xsl:when test="exists($_error_ParsePSYTestingEventXML/ActivityErrors)">
					<ns8:ExceptionRequest>
						<ns6:Header>
							<ns6:ApplicationID>
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjCLEHeader/ApplicationID"/>
							</ns6:ApplicationID>
							<ns6:ComponentName>
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/BranchesPlanService/PinDecoder/PinDecoderComponentName"/>
							</ns6:ComponentName>
							<ns6:Hostname>
								<xsl:value-of select="BW:getHostName()"/>
							</ns6:Hostname>
							<ns6:Timestamp>
								<xsl:value-of select="current-dateTime()"/>
							</ns6:Timestamp>
							<ns6:Message>
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjErrorMessages/GenericException"/>
							</ns6:Message>
							<ns6:Transaction>
								<xsl:value-of select="tib:render-xml($ReceivePlanStatusChangeEventPINDecode/ns:ActivityOutput)"/>
							</ns6:Transaction>
						</ns6:Header>
						<ExceptionCode>
							<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ExceCLE/ParseException"/>
						</ExceptionCode>
						<StackTrace>
							<xsl:value-of select="tib:render-xml($_error/ns2:ErrorReport)"/>
						</StackTrace>
					</ns8:ExceptionRequest>
				</xsl:when>
				<xsl:when test="exists($_error_ParsePlanStatusChangeEventDataXML/ActivityErrors)">
					<ns8:ExceptionRequest>
						<ns6:Header>
							<ns6:ApplicationID>
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjCLEHeader/ApplicationID"/>
							</ns6:ApplicationID>
							<ns6:ComponentName>
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/BranchesPlanService/PinDecoder/PinDecoderComponentName"/>
							</ns6:ComponentName>
							<ns6:Hostname>
								<xsl:value-of select="BW:getHostName()"/>
							</ns6:Hostname>
							<ns6:Timestamp>
								<xsl:value-of select="current-dateTime()"/>
							</ns6:Timestamp>
							<ns6:Message>
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjErrorMessages/GenericException"/>
							</ns6:Message>
							<ns6:Transaction>
								<xsl:value-of select="tib:render-xml($ReceivePlanStatusChangeEventPINDecode/ns:ActivityOutput)"/>
							</ns6:Transaction>
						</ns6:Header>
						<ExceptionCode>
							<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ExceCLE/ParseException"/>
						</ExceptionCode>
						<StackTrace>
							<xsl:value-of select="tib:render-xml($_error/ns2:ErrorReport)"/>
						</StackTrace>
					</ns8:ExceptionRequest>
				</xsl:when>
				<xsl:otherwise>
					<ns8:ExceptionRequest>
						<ns6:Header>
							<ns6:ApplicationID>
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjCLEHeader/ApplicationID"/>
							</ns6:ApplicationID>
							<ns6:ComponentName>
								<xsl:value-of select="concat($_globalVariables/ns1:GlobalVariables/BranchesPlanService/ComponentName_PlanStatusChangeInbd,$_globalVariables/ns1:GlobalVariables/Branches/ID)"/>
							</ns6:ComponentName>
							<ns6:Hostname>
								<xsl:value-of select="BW:getHostName()"/>
							</ns6:Hostname>
							<ns6:Timestamp>
								<xsl:value-of select="current-dateTime()"/>
							</ns6:Timestamp>
							<ns6:TransactionDomain>
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjCLEHeader/TransactionDomain"/>
							</ns6:TransactionDomain>
							<ns6:TransactionType>
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjCLEHeader/TransactionType"/>
							</ns6:TransactionType>
							<ns6:TransactionID>
								<xsl:value-of select="if (tib:trim($ReceivePlanStatusChangeEventPINDecode/ns:ActivityOutput/OtherProperties/EventTransactionID)!=&quot;&quot;) then $ReceivePlanStatusChangeEventPINDecode/ns:ActivityOutput/OtherProperties/EventTransactionID else GUIDUtilities:newGUID()"/>
							</ns6:TransactionID>
							<ns6:Message>
								<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ProjErrorMessages/GenericException"/>
							</ns6:Message>
							<ns6:Transaction>
								<xsl:value-of select="tib:render-xml($ReceivePlanStatusChangeEventPINDecode/ns:ActivityOutput)"/>
							</ns6:Transaction>
						</ns6:Header>
						<ExceptionCode>
							<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/ExceCLE/GenericException"/>
						</ExceptionCode>
						<StackTrace>
							<xsl:value-of select="tib:render-xml($_error/ns2:ErrorReport)"/>
						</StackTrace>
						<NotificationChannel>
							<xsl:value-of select="$_globalVariables/ns1:GlobalVariables/DestQueuesCLE/NotificationQueue"/>
						</NotificationChannel>
					</ns8:ExceptionRequest>
				</xsl:otherwise>
			</xsl:choose>
		</root>
	</xsl:template>
</xsl:stylesheet>
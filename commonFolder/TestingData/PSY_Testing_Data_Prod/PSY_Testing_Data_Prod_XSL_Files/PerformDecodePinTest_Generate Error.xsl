<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx="http://www.psytesting.com/PSYTesting/Plan/PlanStatusChange/V1_0" xmlns:pfx2="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:ns="http://www.tibco.com/pe/DeployedVarsType" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns2="http://www.tibco.com/Customer/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:ns1="http://www.tibco.com/pe/LoanTypes" xmlns:ns4="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:ns3="http://www.tibco.com/Customer/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns13="www.tibco.com/plugin/Sleep" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:ns12="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:BW="java://com.tibco.pe.core.JavaCustomXPATHFunctions" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="_error_CheckReconLogged" select="/container/error_CheckReconLogged"/>
		<xsl:variable name="_error" select="/container/error"/>
		<ns12:ActivityInput>
			<data>
				<xsl:choose>
					<xsl:when test="exists($_error_CheckReconLogged/ActivityErrors)">
						<pfx2:ExceptionRequest>
							<ns4:Header>
								<ns4:ApplicationID>
									<xsl:value-of select="$_globalVariables/ns:GlobalVariables/ProjCLEHeader/ApplicationID"/>
								</ns4:ApplicationID>
								<ns4:Hostname>
									<xsl:value-of select="BW:getHostName()"/>
								</ns4:Hostname>
								<ns4:Timestamp>
									<xsl:value-of select="current-dateTime()"/>
								</ns4:Timestamp>
								<ns4:Message>
									<xsl:value-of select="$_globalVariables/ns:GlobalVariables/ProjErrorMessages/JDBCQueryException"/>
								</ns4:Message>
							</ns4:Header>
							<ExceptionCode>
								<xsl:value-of select="$_globalVariables/ns:GlobalVariables/ExceCLE/JDBCException"/>
							</ExceptionCode>
							<StackTrace>
								<xsl:value-of select="tib:render-xml($_error/ns1:ErrorReport)"/>
							</StackTrace>
						</pfx2:ExceptionRequest>
					</xsl:when>
					<xsl:otherwise>
						<pfx2:ExceptionRequest>
							<ns4:Header>
								<ns4:ApplicationID>
									<xsl:value-of select="$_globalVariables/ns:GlobalVariables/ProjCLEHeader/ApplicationID"/>
								</ns4:ApplicationID>
								<ns4:Hostname>
									<xsl:value-of select="BW:getHostName()"/>
								</ns4:Hostname>
								<ns4:Timestamp>
									<xsl:value-of select="current-dateTime()"/>
								</ns4:Timestamp>
								<ns4:Message>
									<xsl:value-of select="$_globalVariables/ns:GlobalVariables/ProjErrorMessages/GenericException"/>
								</ns4:Message>
							</ns4:Header>
							<ExceptionCode>
								<xsl:value-of select="$_globalVariables/ns:GlobalVariables/ExceCLE/GenericException"/>
							</ExceptionCode>
							<xsl:if test="exists($_error/ns1:ErrorReport)">
								<StackTrace>
									<xsl:value-of select="tib:render-xml($_error/ns1:ErrorReport)"/>
								</StackTrace>
							</xsl:if>
						</pfx2:ExceptionRequest>
					</xsl:otherwise>
				</xsl:choose>
			</data>
		</ns12:ActivityInput>
	</xsl:template>
</xsl:stylesheet>
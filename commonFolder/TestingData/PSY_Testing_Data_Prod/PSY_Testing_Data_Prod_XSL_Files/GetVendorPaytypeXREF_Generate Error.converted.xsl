<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:ns="http://psyncopate.io/pe/LoanTypes" xmlns:ns1="http://psyncopate.io/pe/GenerateErrorActivity/InputSchema" xmlns:ns4="http://psyncopate.io/PSYtesting/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:pfx="http://psyncopate.io/pe/DeployedVarsType" xmlns:pfx12="http://psyncopate.io/PSYtesting/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="_error_GetVendorPaytypeXREF" select="/container/error_GetVendorPaytypeXREF"/>
		<xsl:variable name="_error" select="/container/error"/>
		<ns1:ActivityInput>
			<data>
				<xsl:choose xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
					<!--External input reference is applicable -->
					<xsl:when test="exists($_error_GetVendorPaytypeXREF/ActivityErrors)">
						<pfx12:ExceptionRequest>
							<ns4:Header>
								<ns4:ApplicationID>
									<!--External input reference is applicable -->
									<!--Global variable reference not found-->
									<!--External input reference is applicable -->
									<!--Global variable reference not found-->
									<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ProjCLEHeader/ApplicationID"/>
								</ns4:ApplicationID>
								<ns4:Hostname>
									<xsl:value-of select="custom:getHostName()"/>
								</ns4:Hostname>
								<ns4:Timestamp>
									<xsl:value-of select="current-dateTime()"/>
								</ns4:Timestamp>
							</ns4:Header>
							<ExceptionCode>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ExceCLE/JDBCException"/>
							</ExceptionCode>
							<StackTrace>
								<!--External input reference is applicable -->
								<xsl:copy-of select="($_error/ns:ErrorReport)"/>
							</StackTrace>
						</pfx12:ExceptionRequest>
					</xsl:when>
					<xsl:otherwise>
						<pfx12:ExceptionRequest>
							<ns4:Header>
								<ns4:ApplicationID>
									<!--External input reference is applicable -->
									<!--Global variable reference not found-->
									<!--External input reference is applicable -->
									<!--Global variable reference not found-->
									<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ProjCLEHeader/ApplicationID"/>
								</ns4:ApplicationID>
								<ns4:Timestamp>
									<xsl:value-of select="current-dateTime()"/>
								</ns4:Timestamp>
								<ns4:Message>
									<!--External input reference is applicable -->
									<!--Global variable reference not found-->
									<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ProjErrorMessages/GenericException"/>
								</ns4:Message>
							</ns4:Header>
							<ExceptionCode>
								<!--External input reference is applicable -->
								<!--Global variable reference not found-->
								<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ExceCLE/GenericException"/>
							</ExceptionCode>
							<StackTrace>
								<!--External input reference is applicable -->
								<xsl:copy-of select="($_error/ns:ErrorReport)"/>
							</StackTrace>
						</pfx12:ExceptionRequest>
					</xsl:otherwise>
				</xsl:choose>
			</data>
		</ns1:ActivityInput>
	</xsl:template>
	<xsl:function name="custom:getHostName">
		<xsl:value-of select="'localhost'"/>
	</xsl:function>
</xsl:stylesheet>
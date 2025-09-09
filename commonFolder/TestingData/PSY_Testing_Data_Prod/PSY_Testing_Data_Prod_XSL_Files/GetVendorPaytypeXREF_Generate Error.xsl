<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx6="http://www.psytesting.com/PSYTesting/Common/Product/Class/V1_0" xmlns:pfx7="http://www.psytesting.com/PSYTesting/Common/Product/CICSize/V1_0" xmlns:pfx8="http://www.psytesting.com/PSYTesting/Common/Product/Group/V1_0" xmlns:pfx="http://www.tibco.com/pe/DeployedVarsType" xmlns:pfx9="http://www.psytesting.com/PSYTesting/Common/Product/LikeGroup/V1_0" xmlns:pfx2="http://www.psytesting.com/PSYTesting/OutletSales/SalesEvent/V1_0" xmlns:ns="http://www.tibco.com/pe/LoanTypes" xmlns:pfx3="http://www.tibco.com/Customer/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:pfx4="http://www.psytesting.com/PSYTesting/Common/Product/MakeVariant/V1_0" xmlns:pfx5="http://www.psytesting.com/PSYTesting/Common/Product/Variant/V1_0" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:ns0="www.tibco.com/plugin/Sleep" xmlns:ns2="http://www.psytesting.com/PSYTesting/Common/Product/Make/V1_0" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns1="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:ns4="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:ns3="http://www.tibco.com/Customer/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns13="http://www.tibco.com/Customer/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:ns12="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:BW="java://com.tibco.pe.core.JavaCustomXPATHFunctions" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:pfx11="http://www.psytesting.com/PSYTesting/Corp/Product/Attribute/V1_0" xmlns:pfx12="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:pfx10="http://www.psytesting.com/PSYTesting/Common/Product/ProdLine/V1_0" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="_error_GetVendorPaytypeXREF" select="/container/error_GetVendorPaytypeXREF"/>
		<xsl:variable name="_error" select="/container/error"/>
		<ns1:ActivityInput>
			<data>
				<xsl:choose xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
					<xsl:when test="exists($_error_GetVendorPaytypeXREF/ActivityErrors)">
						<pfx12:ExceptionRequest>
							<ns4:Header>
								<ns4:ApplicationID>
									<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ProjCLEHeader/ApplicationID"/>
								</ns4:ApplicationID>
								<ns4:Hostname>
									<xsl:value-of select="BW:getHostName()"/>
								</ns4:Hostname>
								<ns4:Timestamp>
									<xsl:value-of select="current-dateTime()"/>
								</ns4:Timestamp>
							</ns4:Header>
							<ExceptionCode>
								<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ExceCLE/JDBCException"/>
							</ExceptionCode>
							<StackTrace>
								<xsl:value-of select="tib:render-xml($_error/ns:ErrorReport)"/>
							</StackTrace>
						</pfx12:ExceptionRequest>
					</xsl:when>
					<xsl:otherwise>
						<pfx12:ExceptionRequest>
							<ns4:Header>
								<ns4:ApplicationID>
									<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ProjCLEHeader/ApplicationID"/>
								</ns4:ApplicationID>
								<ns4:Timestamp>
									<xsl:value-of select="current-dateTime()"/>
								</ns4:Timestamp>
								<ns4:Message>
									<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ProjErrorMessages/GenericException"/>
								</ns4:Message>
							</ns4:Header>
							<ExceptionCode>
								<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ExceCLE/GenericException"/>
							</ExceptionCode>
							<StackTrace>
								<xsl:value-of select="tib:render-xml($_error/ns:ErrorReport)"/>
							</StackTrace>
						</pfx12:ExceptionRequest>
					</xsl:otherwise>
				</xsl:choose>
			</data>
		</ns1:ActivityInput>
	</xsl:template>
</xsl:stylesheet>
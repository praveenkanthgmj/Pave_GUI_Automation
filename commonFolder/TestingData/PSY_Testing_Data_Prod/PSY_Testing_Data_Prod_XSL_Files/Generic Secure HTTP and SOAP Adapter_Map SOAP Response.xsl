<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:pfx="http://www.psyncopate.com/SharedAdapterServices/SOAP/WSDLs/AbstractWSDL" xmlns:pfx2="http://www.psyncopate.com/SharedAdapterServices/SOAP/WSDLs/AbstractWSDL/updateAccountEmailImpl" xmlns:wsdl="http://schemas.xmlsoap.org/wsdl/" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:pfx3="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ns="http://www.tibco.com/pe/DeployedVarsType" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns1="http://xmlns.example.com/unique/default/namespace/1112706742053" xmlns:pfx4="http://xmlns.example.com/unique/default/namespace/1112715273851" xmlns:pfx5="http://xmlns.example.com/unique/default/namespace/1074203027584" xmlns:ns2="http://www.tibco.com/pe/LoanTypes" xmlns:ns3="http://www.tibco.com/pe/WriteToLogActivitySchema" xmlns:pfx6="http://www.psyncopate.com/HTTPInfoSchema" xmlns:ns4="http://xmlns.tibco.com/bw/plugin-api/messages/context" xmlns:pfx7="http://tibco.psyncopate.com/adapter/http/request-response-schema" xmlns:pfx8="http://www.psyncopate.com/Schemas/AnotherServiceSchema" xmlns:pfx9="http://www.psyncopate.com/Shared%20Resources/Schemas/HTTPInfoSchema" xmlns:pfx10="http://www.psyncopate.com/Shared%20Resources/Schemas/psyncopateBaseSchema" xmlns:pfx91="http://www.psyncopate.com/Schemas/psyncopateBaseSchema" xmlns:ns5="http://schemas.tibco.com/bw/plugins/http/5.0/httpExceptions" xmlns:ns6="http://xmlns.example.com/unique/default/namespace/1073503881527" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="Send-SOAP-Rendezvous-Request" select="/container/Send-SOAP-Rendezvous-Request"/>
		<xsl:variable name="Render-SOAP-Response" select="/container/Render-SOAP-Response"/>
		<xsl:variable name="Render-SOAP-Fault-Response" select="/container/Render-SOAP-Fault-Response"/>
		<xsl:variable name="Render-SOAP-Error" select="/container/Render-SOAP-Error"/>
		<root>
			<xsl:choose>
				<xsl:when test="exists($Render-SOAP-Error/xmlString)">
					<xmlString>
						<xsl:value-of select="$Render-SOAP-Error/xmlString"/>
					</xmlString>
				</xsl:when>
				<xsl:when test="exists($Render-SOAP-Fault-Response/xmlString)">
					<xmlString>
						<xsl:value-of select="$Render-SOAP-Fault-Response/xmlString"/>
					</xmlString>
				</xsl:when>
				<xsl:otherwise>
					<xmlString>
						<xsl:value-of select="$Render-SOAP-Response/xmlString"/>
					</xmlString>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:if test="exists($Render-SOAP-Error/xmlString) or exists($Render-SOAP-Fault-Response/xmlString)">
				<statusCode>
					<xsl:value-of select="'500'"/>
				</statusCode>
			</xsl:if>
			<xsl:if test="exists($Render-SOAP-Error/xmlString) or exists($Render-SOAP-Fault-Response/xmlString)">
				<statusMessage>
					<xsl:value-of select="'Internal Server Error'"/>
				</statusMessage>
			</xsl:if>
			<pfx9:httpResponse>
				<pfx9:headers>
					<xsl:for-each select="$Send-SOAP-Rendezvous-Request/ActivityOutput/body/*[local-name(.)='httpResponse']/*[local-name(.)='headers']/*[local-name(.)='nvp']">
						<pfx9:nvp>
							<pfx9:name>
								<xsl:value-of select="./*[local-name(.)='name']"/>
							</pfx9:name>
							<pfx9:value>
								<xsl:value-of select="./*[local-name(.)='value']"/>
							</pfx9:value>
						</pfx9:nvp>
					</xsl:for-each>
				</pfx9:headers>
			</pfx9:httpResponse>
		</root>
	</xsl:template>
</xsl:stylesheet>
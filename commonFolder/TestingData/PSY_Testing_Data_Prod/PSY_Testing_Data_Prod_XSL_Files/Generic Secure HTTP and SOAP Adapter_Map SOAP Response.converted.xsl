<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx9="http://www.psyncopate.com/Shared%20Resources/Schemas/HTTPInfoSchema" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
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
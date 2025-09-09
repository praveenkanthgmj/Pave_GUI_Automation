<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx="http://www.apertio.com/webservice/PHSUsNapSoap/v1" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="SOAPEventSource" select="/container/SOAPEventSource"/>
		<outputMessage>
			<pfx:StandardResult>
				<resultCode>
					<xsl:value-of select="0"/>
				</resultCode>
				<xsl:copy-of select="$SOAPEventSource/inputMessage/pfx:AddMultipleSOCtoCustomerReq/transRef"/>
			</pfx:StandardResult>
		</outputMessage>
	</xsl:template>
</xsl:stylesheet>
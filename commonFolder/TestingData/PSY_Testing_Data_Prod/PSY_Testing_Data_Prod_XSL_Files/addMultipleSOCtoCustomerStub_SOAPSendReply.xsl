<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:pfx="http://www.apertio.com/webservice/PHSUsNapSoap/v1" xmlns:wsdl="http://schemas.xmlsoap.org/wsdl/" xmlns:ns="http://xmlns.tibco.com/encodings/mime" xmlns:ns1="http://xmlns.tibco.com/soap/context" version="2.0">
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
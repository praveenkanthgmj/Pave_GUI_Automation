<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:ns0="http://www.tibco.com/namespaces/tnt/plugins/json" xmlns:pfx="http://www.tibco.com/schemas/REST-Web-Service/Shared%20Resources/Schemas/Schema.xsd" xmlns:ns="http://www.tibco.com/namespaces/tnt/plugins/json" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="HTTP-Receiver" select="/container/HTTP-Receiver"/>
		<ns0:ActivityInputClass xmlns:ns0="http://www.tibco.com/namespaces/tnt/plugins/json">
			<tmp>
				<xsl:value-of select="$HTTP-Receiver/ProcessStarterOutput/Method"/>
			</tmp>
		</ns0:ActivityInputClass>
	</xsl:template>
</xsl:stylesheet>
<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns0="http://psyncopate.io/namespaces/tnt/plugins/json" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="HTTP-Receiver" select="/container/HTTP-Receiver"/>
		<ns0:ActivityInputClass xmlns:ns0="http://www.tibco.com/namespaces/tnt/plugins/json">
			<tmp>
				<xsl:value-of select="$HTTP-Receiver/ProcessStarterOutput/Method"/>
			</tmp>
		</ns0:ActivityInputClass>
	</xsl:template>
</xsl:stylesheet>
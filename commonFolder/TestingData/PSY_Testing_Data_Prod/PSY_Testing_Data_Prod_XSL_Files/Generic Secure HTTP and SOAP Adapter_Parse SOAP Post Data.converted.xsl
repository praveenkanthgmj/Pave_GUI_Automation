<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="HTTP-Receiver" select="/container/HTTP-Receiver"/>
		<xmlString>
			<xsl:value-of select="$HTTP-Receiver/ProcessStarterOutput/PostData"/>
		</xmlString>
	</xsl:template>
</xsl:stylesheet>
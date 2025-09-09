<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx="http://www.psyncopate.com/csi/interaction/creatememo" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="Map-To-CSI" select="/container/Map-To-CSI"/>
		<root>
			<xsl:copy-of select="$Map-To-CSI/root/pfx:csiCreateMemoRequest"/>
		</root>
	</xsl:template>
</xsl:stylesheet>
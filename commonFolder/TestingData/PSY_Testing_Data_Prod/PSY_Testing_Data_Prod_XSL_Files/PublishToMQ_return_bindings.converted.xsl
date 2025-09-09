<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:ns2="http://psyncopate.io/xmlns/ae2xsd/2002/05/ae/MQSeries" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="Sub_PurchaseOrder_Msg" select="/container/Sub_PurchaseOrder_Msg"/>
		<root>
			<param>
				<xsl:value-of select="saxon:base64Binary-to-string($Sub_PurchaseOrder_Msg/ProcessStarterOutput/body/ns2:example__class/___data__ ,'UTF-8')"/>
			</param>
		</root>
	</xsl:template>
</xsl:stylesheet>
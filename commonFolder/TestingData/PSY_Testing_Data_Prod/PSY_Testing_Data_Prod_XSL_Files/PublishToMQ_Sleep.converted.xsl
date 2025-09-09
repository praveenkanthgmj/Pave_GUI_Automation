<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:ns0="psyncopate.io/plugin/Sleep" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<ns0:SleepInputSchema>
			<IntervalInMillisec>
				<!--External input reference is applicable -->
				<xsl:value-of select="30000"/>
			</IntervalInMillisec>
		</ns0:SleepInputSchema>
	</xsl:template>
</xsl:stylesheet>
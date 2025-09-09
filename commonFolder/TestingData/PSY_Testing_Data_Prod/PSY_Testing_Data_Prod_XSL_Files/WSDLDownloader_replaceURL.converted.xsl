<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:ns="http://psyncopate.io/pe/DeployedVarsType" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="RetrieveWSDL" select="/container/RetrieveWSDL"/>
		<javaCodeActivityInput>
			<wsdl>
				<!--External input reference is applicable -->
				<xsl:value-of select="$RetrieveWSDL/outputClass/resourceData"/>
			</wsdl>
			<replaceIP>
				<!--External input reference is applicable -->
				<!--Global variable reference not found-->
				<xsl:value-of select="$_globalVariables/ns:GlobalVariables/WebServices/WS_SOAP_HOST"/>
			</replaceIP>
			<replacePort>
				<!--External input reference is applicable -->
				<xsl:value-of select="8105"/>
			</replacePort>
		</javaCodeActivityInput>
	</xsl:template>
</xsl:stylesheet>
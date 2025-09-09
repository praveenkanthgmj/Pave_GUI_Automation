<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns="http://www.tibco.com/pe/DeployedVarsType" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="RetrieveWSDL" select="/container/RetrieveWSDL"/>
		<javaCodeActivityInput>
			<wsdl>
				<xsl:value-of select="$RetrieveWSDL/outputClass/resourceData"/>
			</wsdl>
			<replaceIP>
				<xsl:value-of select="$_globalVariables/ns:GlobalVariables/WebServices/WS_SOAP_HOST"/>
			</replaceIP>
			<replacePort>
				<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/Env/Adapters/SOAP/SOAPAdapter_HTTP_Port"/>
			</replacePort>
		</javaCodeActivityInput>
	</xsl:template>
</xsl:stylesheet>
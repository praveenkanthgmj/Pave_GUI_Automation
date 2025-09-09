<?xml version="1.0" ?>
<xsl:stylesheet xmlns:ns4="http://www.psyncopate.com/csi/base" xmlns:ns7="http://www.psyncopate.com/co/interaction/memo" xmlns:pfx3="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:pfx="http://www.psyncopate.com/csi/interaction/creatememo" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:pfx4="http://xmlns.example.com/unique/default/namespace/1073503881527" xmlns:ns5="http://www.psyncopate.com/esi/base" xmlns:ns6="http://www.psyncopate.com/SharedResources/Schemas/Memos" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:ns1="http://www.psyncopate.com/csi/phsbasereqres" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:pfx6="http://www.tibco.com/ns/no_namespace_schema_location/Applications/NAP/Resources/Schemas/CustomerTransactionNAP.xsd" xmlns:ns="http://www.psyncopate.com/enterprise/shared/phsbasereqres" xmlns:ns3="http://www.tibco.com/pe/EngineTypes" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns2="http://www.tibco.com/pe/DeployedVarsType" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="Map-To-CSI" select="/container/Map-To-CSI"/>
		<root>
			<xsl:copy-of select="$Map-To-CSI/root/pfx:csiCreateMemoRequest"/>
		</root>
	</xsl:template>
</xsl:stylesheet>
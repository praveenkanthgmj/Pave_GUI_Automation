<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:pfx="http://xmlns.example.com/unique/default/namespace/1073503881527" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:pfx2="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:ns="www.tibco.com/plugin/java/JavaMethodActivityInput" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:ns2="www.tibco.com/plugin/java/JavaMethodActivityException" xmlns:ns1="http://www.tibco.com/pe/LoanTypes" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="Start" select="/container/Start"/>
		<ns:JavaMethodActivityInput>
			<MethodParameters>
				<Parameter1>
					<xsl:value-of select="$Start/root/localFilename"/>
				</Parameter1>
				<Parameter2>
					<xsl:value-of select="$Start/root/remoteFilename"/>
				</Parameter2>
				<Parameter3>
					<xsl:value-of select="$Start/root/userID"/>
				</Parameter3>
				<Parameter4>
					<xsl:value-of select="$Start/root/password"/>
				</Parameter4>
				<Parameter5>
					<xsl:value-of select="$Start/root/host"/>
				</Parameter5>
				<Parameter6>
					<xsl:value-of select="$Start/root/port"/>
				</Parameter6>
			</MethodParameters>
		</ns:JavaMethodActivityInput>
	</xsl:template>
</xsl:stylesheet>
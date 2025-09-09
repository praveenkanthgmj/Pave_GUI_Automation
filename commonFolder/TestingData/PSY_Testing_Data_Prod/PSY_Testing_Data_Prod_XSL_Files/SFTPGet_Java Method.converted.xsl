<?xml version="1.0" ?>
<xsl:stylesheet xmlns:ns="psyncopate.io/plugin/java/JavaMethodActivityInput" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="Start" select="/container/Start"/>
		<ns:JavaMethodActivityInput>
			<MethodParameters>
				<Parameter1>
					<xsl:value-of select="$Start/root/localFileName"/>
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
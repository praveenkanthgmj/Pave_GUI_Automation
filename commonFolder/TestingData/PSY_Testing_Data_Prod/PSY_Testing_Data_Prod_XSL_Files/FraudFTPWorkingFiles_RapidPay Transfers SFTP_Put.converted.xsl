<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:ns="http://psyncopate.io/pe/DeployedVarsType" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="currentFile" select="/container/currentFile"/>
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<root>
			<localFilename>
				<!--Global variable reference not found-->
				<xsl:value-of select="concat($_globalVariables/ns:GlobalVariables/PHS/Env/Fraud/FTP/Fraud_Working_Local,  $currentFile/fileInfo/fileName  )"/>
			</localFilename>
			<remoteFilename>
				<!--Global variable reference not found-->
				<xsl:value-of select="concat($_globalVariables/ns:GlobalVariables/PHS/Env/Fraud/FTP/Fraud_Working_Directory,  $currentFile/fileInfo/fileName  )"/>
			</remoteFilename>
			<userID>
				<!--External input reference is applicable -->
				<xsl:value-of select="'4014e742375644eb8f9bd70f2904c209'"/>
			</userID>
			<password>
				<!--External input reference is applicable -->
				<xsl:value-of select="'av3LDDp0ghsF6TiVg8LPzpcsI0nzK4GG'"/>
			</password>
			<host>
				<!--External input reference is applicable -->
				<xsl:value-of select="'eu\-central\-1\.sftpcloud\.io'"/>
			</host>
			<port>
				<!--External input reference is applicable -->
				<xsl:value-of select="22"/>
			</port>
		</root>
	</xsl:template>
</xsl:stylesheet>
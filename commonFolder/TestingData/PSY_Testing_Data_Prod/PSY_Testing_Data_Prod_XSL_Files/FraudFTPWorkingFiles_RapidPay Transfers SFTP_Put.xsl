<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:pfx="http://xmlns.example.com/unique/default/namespace/1073503881527" xmlns:ns="http://www.tibco.com/pe/DeployedVarsType" xmlns:ns1="http://www.tibco.com/namespaces/tnt/plugins/file" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:ns0="http://www.tibco.com/namespaces/tnt/plugins/file/v2" xmlns:ns2="http://www.tibco.com/pe/LoanTypes" xmlns:ns12="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:StringUtil="java://com.phandset.tibco.uan.endpoint.util.StringUtil" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="currentFile" select="/container/currentFile"/>
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<root>
			<localFilename>
				<xsl:value-of select="concat($_globalVariables/ns:GlobalVariables/PHS/Env/Fraud/FTP/Fraud_Working_Local,  $currentFile/fileInfo/fileName  )"/>
			</localFilename>
			<remoteFilename>
				<xsl:value-of select="concat($_globalVariables/ns:GlobalVariables/PHS/Env/Fraud/FTP/Fraud_Working_Directory,  $currentFile/fileInfo/fileName  )"/>
			</remoteFilename>
			<userID>
				<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/Env/Fraud/FTP/Fraud_Username"/>
			</userID>
			<password>
				<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/Env/Fraud/FTP/Fraud_Password"/>
			</password>
			<host>
				<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/Env/Fraud/FTP/Fraud_Hostname"/>
			</host>
			<port>
				<xsl:value-of select="$_globalVariables/ns:GlobalVariables/PHS/Env/Fraud/FTP/Fraud_Port"/>
			</port>
		</root>
	</xsl:template>
</xsl:stylesheet>
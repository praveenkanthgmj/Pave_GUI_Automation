<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:pfx="http://www.tibco.com/ns/no_namespace_schema_location/Common/Interfaces/Provision/DSPA/ProvisioningRequest.xsd" xmlns:ns="http://www.psyncopate.com/co/product/serviceproduct" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:pfx2="http://www.psyncopate.com/ent/base" xmlns:pfx3="http://www.psyncopate.com/ent/subscriber/updatedpfinfo" xmlns:pfx4="http://www.psyncopate.com/co/usage/datausage" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns1="http://www.phandset.com/uan/ApplicationInterfaces/ShareResources/AccessSQLSchema" xmlns:PHS="java://GUID" xmlns:ns12="http://www.tibco.com/namespaces/tnt/plugins/jms" xmlns:ns13="http://www.apertio.com/webservice/PHSUsNapSoap/v1" xmlns:ns2="http://www.tibco.com/pe/DeployedVarsType" xmlns:ns3="http://www.tibco.com/pe/EngineTypes" xmlns:ns14="http://xmlns.example.com/unique/default/namespace/1073503881527" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="Start" select="/container/Start"/>
		<root>
			<MEIEDN>
				<xsl:value-of select="$Start/root/MEIEDN"/>
			</MEIEDN>
			<NAPCustomerId>
				<xsl:value-of select="$Start/root/NAPCustomerId"/>
			</NAPCustomerId>
			<passId>
				<xsl:value-of select="$Start/root/passId"/>
			</passId>
			<passDescription>
				<xsl:value-of select="$Start/root/passDescription"/>
			</passDescription>
			<passStatus>
				<xsl:value-of select="'E'"/>
			</passStatus>
			<currentPassStatus>
				<xsl:value-of select="$Start/root/currentPassStatus"/>
			</currentPassStatus>
			<passType>
				<xsl:value-of select="$Start/root/passType"/>
			</passType>
			<passCounterId>
				<xsl:value-of select="$Start/root/passCounterId"/>
			</passCounterId>
			<duration>
				<xsl:value-of select="$Start/root/duration"/>
			</duration>
			<durationUnit>
				<xsl:value-of select="$Start/root/durationUnit"/>
			</durationUnit>
			<dataLimit>
				<xsl:value-of select="$Start/root/dataLimit"/>
			</dataLimit>
			<dataUnit>
				<xsl:value-of select="$Start/root/dataUnit"/>
			</dataUnit>
			<chargeType>
				<xsl:value-of select="$Start/root/chargeType"/>
			</chargeType>
			<costInCents>
				<xsl:value-of select="$Start/root/costInCents"/>
			</costInCents>
			<periodStartDateTime>
				<xsl:value-of select="$Start/root/periodStartDateTime"/>
			</periodStartDateTime>
			<periodEndDateTime>
				<xsl:value-of select="$Start/root/periodEndDateTime"/>
			</periodEndDateTime>
			<autorenew>
				<xsl:value-of select="$Start/root/autorenew"/>
			</autorenew>
			<retainsEndDateTime>
				<xsl:value-of select="$Start/root/retainsEndDateTime"/>
			</retainsEndDateTime>
			<adjustedDataLimit>
				<xsl:value-of select="$Start/root/adjustedDataLimit"/>
			</adjustedDataLimit>
			<adjustedDataUnit>
				<xsl:value-of select="$Start/root/adjustedDataUnit"/>
			</adjustedDataUnit>
			<adjustedPeriodStartDateTime>
				<xsl:value-of select="$Start/root/adjustedPeriodStartDateTime"/>
			</adjustedPeriodStartDateTime>
			<adjustedPeriodEndDateTime>
				<xsl:value-of select="$Start/root/adjustedPeriodEndDateTime"/>
			</adjustedPeriodEndDateTime>
		</root>
	</xsl:template>
</xsl:stylesheet>
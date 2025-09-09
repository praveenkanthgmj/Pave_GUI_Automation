<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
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
<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="GetVendorPaytypeXREF" select="/container/GetVendorPaytypeXREF"/>
		<Output>
			<xsl:for-each select="$GetVendorPaytypeXREF/resultSet/Record[1]">
				<VendorPaytype>
					<ID>
						<xsl:value-of select="vendor_paytype_xref_id"/>
					</ID>
					<VendorID>
						<xsl:value-of select="vendor_id"/>
					</VendorID>
					<LocationID>
						<xsl:value-of select="loc_num"/>
					</LocationID>
					<PaytypeFlag>
						<xsl:value-of select="paytype_flag"/>
					</PaytypeFlag>
					<StartDateTS>
						<xsl:value-of select="start_datetime"/>
					</StartDateTS>
					<EndDateTS>
						<xsl:value-of select="end_datetime"/>
					</EndDateTS>
				</VendorPaytype>
			</xsl:for-each>
		</Output>
	</xsl:template>
</xsl:stylesheet>
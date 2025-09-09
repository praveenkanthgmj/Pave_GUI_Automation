<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="CheckProductInventory" select="/container/CheckProductInventory"/>
		<Output>
			<xsl:for-each select="$CheckProductInventory/resultSet/Record[1]">
				<Product>
					<LocationID>
						<xsl:value-of select="loc_num"/>
					</LocationID>
					<StockNumber>
						<xsl:value-of select="stock_num"/>
					</StockNumber>
					<PIN>
						<xsl:value-of select="pin"/>
					</PIN>
					<ProdStatus>
						<xsl:value-of select="prod_status"/>
					</ProdStatus>
					<ProdStatusDesc>
						<xsl:value-of select="descrip"/>
					</ProdStatusDesc>
				</Product>
			</xsl:for-each>
		</Output>
	</xsl:template>
</xsl:stylesheet>
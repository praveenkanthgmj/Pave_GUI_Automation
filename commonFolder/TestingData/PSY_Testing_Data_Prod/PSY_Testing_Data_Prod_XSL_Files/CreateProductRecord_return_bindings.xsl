<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx6="http://www.psytesting.com/PSYTesting/Common/Product/Class/V1_0" xmlns:pfx7="http://www.psytesting.com/PSYTesting/Common/Product/CICSize/V1_0" xmlns:pfx8="http://www.psytesting.com/PSYTesting/Common/Product/Group/V1_0" xmlns:pfx="http://www.tibco.com/pe/DeployedVarsType" xmlns:pfx9="http://www.psytesting.com/PSYTesting/Common/Product/LikeGroup/V1_0" xmlns:pfx2="http://www.psytesting.com/PSYTesting/OutletSales/SalesEvent/V1_0" xmlns:ns="http://www.tibco.com/pe/LoanTypes" xmlns:pfx3="http://www.tibco.com/Customer/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:pfx4="http://www.psytesting.com/PSYTesting/Common/Product/MakeVariant/V1_0" xmlns:pfx5="http://www.psytesting.com/PSYTesting/Common/Product/Variant/V1_0" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:ns0="www.tibco.com/plugin/Sleep" xmlns:ns2="http://www.psytesting.com/PSYTesting/Common/Product/Make/V1_0" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns1="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:ns4="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:ns3="http://www.tibco.com/Customer/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns5="http://www.tibco.com/CommonLE2/namespace/Public/Common/RequestHeader.xsd" xmlns:ns13="http://www.tibco.com/Customer/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:ns12="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:BW="java://com.tibco.pe.core.JavaCustomXPATHFunctions" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:pfx11="http://www.psytesting.com/PSYTesting/Corp/Product/Attribute/V1_0" xmlns:pfx12="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:pfx10="http://www.psytesting.com/PSYTesting/Common/Product/ProdLine/V1_0" xmlns:pfx13="http://www.tibco.com/CommonLE2/namespace/Public/Exception/ExceptionRequest.xsd" version="2.0">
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
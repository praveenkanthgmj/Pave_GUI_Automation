<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx6="http://www.psytesting.com/PSYTesting/Common/Product/Class/V1_0" xmlns:pfx7="http://www.psytesting.com/PSYTesting/Common/Product/CICSize/V1_0" xmlns:pfx8="http://www.psytesting.com/PSYTesting/Common/Product/Group/V1_0" xmlns:pfx="http://www.tibco.com/pe/DeployedVarsType" xmlns:pfx9="http://www.psytesting.com/PSYTesting/Common/Product/LikeGroup/V1_0" xmlns:pfx2="http://www.psytesting.com/PSYTesting/OutletSales/SalesEvent/V1_0" xmlns:ns="http://www.tibco.com/pe/LoanTypes" xmlns:pfx3="http://www.tibco.com/Customer/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:pfx4="http://www.psytesting.com/PSYTesting/Common/Product/MakeVariant/V1_0" xmlns:pfx5="http://www.psytesting.com/PSYTesting/Common/Product/Variant/V1_0" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:ns0="www.tibco.com/plugin/Sleep" xmlns:ns2="http://www.psytesting.com/PSYTesting/Common/Product/Make/V1_0" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns1="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:ns4="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:ns3="http://www.tibco.com/Customer/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns13="http://www.tibco.com/Customer/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:ns12="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:BW="java://com.tibco.pe.core.JavaCustomXPATHFunctions" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:pfx11="http://www.psytesting.com/PSYTesting/Corp/Product/Attribute/V1_0" xmlns:pfx12="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:pfx10="http://www.psytesting.com/PSYTesting/Common/Product/ProdLine/V1_0" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="Start" select="/container/Start"/>
		<jdbcUpdateActivityInput>
			<loc_num>
				<xsl:value-of select="$Start/input/loc_num"/>
			</loc_num>
			<stock_num>
				<xsl:value-of select="$Start/input/stock_num"/>
			</stock_num>
			<cust_id>
				<xsl:value-of select="$Start/input/cust_id"/>
			</cust_id>
			<xsl:choose>
				<xsl:when test="exists($Start/input/purch_date)">
					<purch_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/purch_date)">
								<xsl:value-of select="$Start/input/purch_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</purch_date>
				</xsl:when>
				<xsl:otherwise>
					<purch_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<emp_id>
				<xsl:value-of select="$Start/input/emp_id"/>
			</emp_id>
			<lein_hld>
				<xsl:value-of select="$Start/input/lein_hld"/>
			</lein_hld>
			<payoff_amt>
				<xsl:value-of select="$Start/input/payoff_amt"/>
			</payoff_amt>
			<seller_id>
				<xsl:value-of select="$Start/input/seller_id"/>
			</seller_id>
			<factory_days>
				<xsl:value-of select="$Start/input/factory_days"/>
			</factory_days>
			<xsl:choose>
				<xsl:when test="exists($Start/input/appr_prd_num)">
					<appr_prd_num>
						<xsl:choose>
							<xsl:when test="exists($Start/input/appr_prd_num)">
								<xsl:value-of select="$Start/input/appr_prd_num"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</appr_prd_num>
				</xsl:when>
				<xsl:otherwise>
					<appr_prd_num xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<bill_lading>
				<xsl:value-of select="$Start/input/bill_lading"/>
			</bill_lading>
			<xsl:choose>
				<xsl:when test="exists($Start/input/carrier)">
					<carrier>
						<xsl:choose>
							<xsl:when test="exists($Start/input/carrier)">
								<xsl:value-of select="$Start/input/carrier"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</carrier>
				</xsl:when>
				<xsl:otherwise>
					<carrier xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<expected_arrival>
				<xsl:value-of select="$Start/input/expected_arrival"/>
			</expected_arrival>
			<xsl:choose>
				<xsl:when test="exists($Start/input/misc_seller)">
					<misc_seller>
						<xsl:choose>
							<xsl:when test="exists($Start/input/misc_seller)">
								<xsl:value-of select="$Start/input/misc_seller"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</misc_seller>
				</xsl:when>
				<xsl:otherwise>
					<misc_seller xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/buyers_price)">
					<buyers_price>
						<xsl:choose>
							<xsl:when test="exists($Start/input/buyers_price)">
								<xsl:value-of select="$Start/input/buyers_price"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</buyers_price>
				</xsl:when>
				<xsl:otherwise>
					<buyers_price xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/product_grade)">
					<product_grade>
						<xsl:choose>
							<xsl:when test="exists($Start/input/product_grade)">
								<xsl:value-of select="$Start/input/product_grade"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</product_grade>
				</xsl:when>
				<xsl:otherwise>
					<product_grade xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/appr_prd_loc_num)">
					<appr_prd_loc_num>
						<xsl:choose>
							<xsl:when test="exists($Start/input/appr_prd_loc_num)">
								<xsl:value-of select="$Start/input/appr_prd_loc_num"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</appr_prd_loc_num>
				</xsl:when>
				<xsl:otherwise>
					<appr_prd_loc_num xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<purchase_status>
				<xsl:value-of select="$Start/input/purchase_status"/>
			</purchase_status>
			<xsl:choose>
				<xsl:when test="exists($Start/input/bos_date)">
					<bos_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/bos_date)">
								<xsl:value-of select="$Start/input/bos_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</bos_date>
				</xsl:when>
				<xsl:otherwise>
					<bos_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/purchase_fee)">
					<purchase_fee>
						<xsl:choose>
							<xsl:when test="exists($Start/input/purchase_fee)">
								<xsl:value-of select="$Start/input/purchase_fee"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</purchase_fee>
				</xsl:when>
				<xsl:otherwise>
					<purchase_fee xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/purchase_fee_override)">
					<purchase_fee_override>
						<xsl:choose>
							<xsl:when test="exists($Start/input/purchase_fee_override)">
								<xsl:value-of select="$Start/input/purchase_fee_override"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</purchase_fee_override>
				</xsl:when>
				<xsl:otherwise>
					<purchase_fee_override xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<lien_type>
				<xsl:value-of select="$Start/input/lien_type"/>
			</lien_type>
			<xsl:choose>
				<xsl:when test="exists($Start/input/lien_attention_of)">
					<lien_attention_of>
						<xsl:choose>
							<xsl:when test="exists($Start/input/lien_attention_of)">
								<xsl:value-of select="$Start/input/lien_attention_of"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</lien_attention_of>
				</xsl:when>
				<xsl:otherwise>
					<lien_attention_of xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/lien_holder_address)">
					<lien_holder_address>
						<xsl:choose>
							<xsl:when test="exists($Start/input/lien_holder_address)">
								<xsl:value-of select="$Start/input/lien_holder_address"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</lien_holder_address>
				</xsl:when>
				<xsl:otherwise>
					<lien_holder_address xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/lien_holder_city)">
					<lien_holder_city>
						<xsl:choose>
							<xsl:when test="exists($Start/input/lien_holder_city)">
								<xsl:value-of select="$Start/input/lien_holder_city"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</lien_holder_city>
				</xsl:when>
				<xsl:otherwise>
					<lien_holder_city xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/lien_holder_state)">
					<lien_holder_state>
						<xsl:choose>
							<xsl:when test="exists($Start/input/lien_holder_state)">
								<xsl:value-of select="$Start/input/lien_holder_state"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</lien_holder_state>
				</xsl:when>
				<xsl:otherwise>
					<lien_holder_state xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/lien_holder_zip)">
					<lien_holder_zip>
						<xsl:choose>
							<xsl:when test="exists($Start/input/lien_holder_zip)">
								<xsl:value-of select="$Start/input/lien_holder_zip"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</lien_holder_zip>
				</xsl:when>
				<xsl:otherwise>
					<lien_holder_zip xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/lien_holder_zip_extension)">
					<lien_holder_zip_extension>
						<xsl:choose>
							<xsl:when test="exists($Start/input/lien_holder_zip_extension)">
								<xsl:value-of select="$Start/input/lien_holder_zip_extension"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</lien_holder_zip_extension>
				</xsl:when>
				<xsl:otherwise>
					<lien_holder_zip_extension xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/lien_product_number)">
					<lien_product_number>
						<xsl:choose>
							<xsl:when test="exists($Start/input/lien_product_number)">
								<xsl:value-of select="$Start/input/lien_product_number"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</lien_product_number>
				</xsl:when>
				<xsl:otherwise>
					<lien_product_number xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/payoff_good_until)">
					<payoff_good_until>
						<xsl:choose>
							<xsl:when test="exists($Start/input/payoff_good_until)">
								<xsl:value-of select="$Start/input/payoff_good_until"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</payoff_good_until>
				</xsl:when>
				<xsl:otherwise>
					<payoff_good_until xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/fs_estimated_payoff)">
					<fs_estimated_payoff>
						<xsl:choose>
							<xsl:when test="exists($Start/input/fs_estimated_payoff)">
								<xsl:value-of select="$Start/input/fs_estimated_payoff"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</fs_estimated_payoff>
				</xsl:when>
				<xsl:otherwise>
					<fs_estimated_payoff xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<lien_holder_has_title>
				<xsl:value-of select="$Start/input/lien_holder_has_title"/>
			</lien_holder_has_title>
			<xsl:choose>
				<xsl:when test="exists($Start/input/payoff_quoted_by)">
					<payoff_quoted_by>
						<xsl:choose>
							<xsl:when test="exists($Start/input/payoff_quoted_by)">
								<xsl:value-of select="$Start/input/payoff_quoted_by"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</payoff_quoted_by>
				</xsl:when>
				<xsl:otherwise>
					<payoff_quoted_by xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/payoff_quoted_date)">
					<payoff_quoted_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/payoff_quoted_date)">
								<xsl:value-of select="$Start/input/payoff_quoted_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</payoff_quoted_date>
				</xsl:when>
				<xsl:otherwise>
					<payoff_quoted_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/lien_holder_phone)">
					<lien_holder_phone>
						<xsl:choose>
							<xsl:when test="exists($Start/input/lien_holder_phone)">
								<xsl:value-of select="$Start/input/lien_holder_phone"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</lien_holder_phone>
				</xsl:when>
				<xsl:otherwise>
					<lien_holder_phone xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/payoff_emp_id)">
					<payoff_emp_id>
						<xsl:choose>
							<xsl:when test="exists($Start/input/payoff_emp_id)">
								<xsl:value-of select="$Start/input/payoff_emp_id"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</payoff_emp_id>
				</xsl:when>
				<xsl:otherwise>
					<payoff_emp_id xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/title_state)">
					<title_state>
						<xsl:choose>
							<xsl:when test="exists($Start/input/title_state)">
								<xsl:value-of select="$Start/input/title_state"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</title_state>
				</xsl:when>
				<xsl:otherwise>
					<title_state xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/sc_estimated_payoff)">
					<sc_estimated_payoff>
						<xsl:choose>
							<xsl:when test="exists($Start/input/sc_estimated_payoff)">
								<xsl:value-of select="$Start/input/sc_estimated_payoff"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</sc_estimated_payoff>
				</xsl:when>
				<xsl:otherwise>
					<sc_estimated_payoff xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<fs_payoff_request>
				<xsl:value-of select="$Start/input/fs_payoff_request"/>
			</fs_payoff_request>
			<second_lien>
				<xsl:value-of select="$Start/input/second_lien"/>
			</second_lien>
			<xsl:choose>
				<xsl:when test="exists($Start/input/lien_per_diem)">
					<lien_per_diem>
						<xsl:choose>
							<xsl:when test="exists($Start/input/lien_per_diem)">
								<xsl:value-of select="$Start/input/lien_per_diem"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</lien_per_diem>
				</xsl:when>
				<xsl:otherwise>
					<lien_per_diem xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/payoff_status)">
					<payoff_status>
						<xsl:choose>
							<xsl:when test="exists($Start/input/payoff_status)">
								<xsl:value-of select="$Start/input/payoff_status"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</payoff_status>
				</xsl:when>
				<xsl:otherwise>
					<payoff_status xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/orig_purch_date)">
					<orig_purch_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/orig_purch_date)">
								<xsl:value-of select="$Start/input/orig_purch_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</orig_purch_date>
				</xsl:when>
				<xsl:otherwise>
					<orig_purch_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/orig_emp_loc_num)">
					<orig_emp_loc_num>
						<xsl:choose>
							<xsl:when test="exists($Start/input/orig_emp_loc_num)">
								<xsl:value-of select="$Start/input/orig_emp_loc_num"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</orig_emp_loc_num>
				</xsl:when>
				<xsl:otherwise>
					<orig_emp_loc_num xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/orig_emp_id)">
					<orig_emp_id>
						<xsl:choose>
							<xsl:when test="exists($Start/input/orig_emp_id)">
								<xsl:value-of select="$Start/input/orig_emp_id"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</orig_emp_id>
				</xsl:when>
				<xsl:otherwise>
					<orig_emp_id xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/orig_emp_name)">
					<orig_emp_name>
						<xsl:choose>
							<xsl:when test="exists($Start/input/orig_emp_name)">
								<xsl:value-of select="$Start/input/orig_emp_name"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</orig_emp_name>
				</xsl:when>
				<xsl:otherwise>
					<orig_emp_name xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/orig_product_line)">
					<orig_product_line>
						<xsl:choose>
							<xsl:when test="exists($Start/input/orig_product_line)">
								<xsl:value-of select="$Start/input/orig_product_line"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</orig_product_line>
				</xsl:when>
				<xsl:otherwise>
					<orig_product_line xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/consumerism_buyback)">
					<consumerism_buyback>
						<xsl:choose>
							<xsl:when test="exists($Start/input/consumerism_buyback)">
								<xsl:value-of select="$Start/input/consumerism_buyback"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</consumerism_buyback>
				</xsl:when>
				<xsl:otherwise>
					<consumerism_buyback xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/appr_entry_date)">
					<appr_entry_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/appr_entry_date)">
								<xsl:value-of select="$Start/input/appr_entry_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</appr_entry_date>
				</xsl:when>
				<xsl:otherwise>
					<appr_entry_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/post_sale_inspection)">
					<post_sale_inspection>
						<xsl:choose>
							<xsl:when test="exists($Start/input/post_sale_inspection)">
								<xsl:value-of select="$Start/input/post_sale_inspection"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</post_sale_inspection>
				</xsl:when>
				<xsl:otherwise>
					<post_sale_inspection xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/intel_product_num)">
					<intel_product_num>
						<xsl:choose>
							<xsl:when test="exists($Start/input/intel_product_num)">
								<xsl:value-of select="$Start/input/intel_product_num"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</intel_product_num>
				</xsl:when>
				<xsl:otherwise>
					<intel_product_num xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/autocheck_flag)">
					<autocheck_flag>
						<xsl:choose>
							<xsl:when test="exists($Start/input/autocheck_flag)">
								<xsl:value-of select="$Start/input/autocheck_flag"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</autocheck_flag>
				</xsl:when>
				<xsl:otherwise>
					<autocheck_flag xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/orig_cust_name)">
					<orig_cust_name>
						<xsl:choose>
							<xsl:when test="exists($Start/input/orig_cust_name)">
								<xsl:value-of select="$Start/input/orig_cust_name"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</orig_cust_name>
				</xsl:when>
				<xsl:otherwise>
					<orig_cust_name xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/orig_purch_price)">
					<orig_purch_price>
						<xsl:choose>
							<xsl:when test="exists($Start/input/orig_purch_price)">
								<xsl:value-of select="$Start/input/orig_purch_price"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</orig_purch_price>
				</xsl:when>
				<xsl:otherwise>
					<orig_purch_price xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/orig_purch_owner)">
					<orig_purch_owner>
						<xsl:choose>
							<xsl:when test="exists($Start/input/orig_purch_owner)">
								<xsl:value-of select="$Start/input/orig_purch_owner"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</orig_purch_owner>
				</xsl:when>
				<xsl:otherwise>
					<orig_purch_owner xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/orig_purch_owner_addr)">
					<orig_purch_owner_addr>
						<xsl:choose>
							<xsl:when test="exists($Start/input/orig_purch_owner_addr)">
								<xsl:value-of select="$Start/input/orig_purch_owner_addr"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</orig_purch_owner_addr>
				</xsl:when>
				<xsl:otherwise>
					<orig_purch_owner_addr xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/ic_detail_number)">
					<ic_detail_number>
						<xsl:choose>
							<xsl:when test="exists($Start/input/ic_detail_number)">
								<xsl:value-of select="$Start/input/ic_detail_number"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</ic_detail_number>
				</xsl:when>
				<xsl:otherwise>
					<ic_detail_number xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<ServerTimeZone>
				<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ConnDB.Sybase.cmxdb/MIG_Timezone"/>
			</ServerTimeZone>
			<timeout>
				<xsl:value-of select="$_globalVariables/pfx:GlobalVariables/ConnDB.Sybase.cmxdb/MIG_Timeout"/>
			</timeout>
		</jdbcUpdateActivityInput>
	</xsl:template>
</xsl:stylesheet>
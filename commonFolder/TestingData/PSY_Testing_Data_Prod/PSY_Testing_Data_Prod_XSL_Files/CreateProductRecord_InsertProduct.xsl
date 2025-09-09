<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx6="http://www.psytesting.com/PSYTesting/Common/Product/Class/V1_0" xmlns:pfx7="http://www.psytesting.com/PSYTesting/Common/Product/CICSize/V1_0" xmlns:pfx8="http://www.psytesting.com/PSYTesting/Common/Product/Group/V1_0" xmlns:pfx="http://www.tibco.com/pe/DeployedVarsType" xmlns:pfx9="http://www.psytesting.com/PSYTesting/Common/Product/LikeGroup/V1_0" xmlns:pfx2="http://www.psytesting.com/PSYTesting/OutletSales/SalesEvent/V1_0" xmlns:ns="http://www.tibco.com/pe/LoanTypes" xmlns:pfx3="http://www.tibco.com/Customer/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:pfx4="http://www.psytesting.com/PSYTesting/Common/Product/MakeVariant/V1_0" xmlns:pfx5="http://www.psytesting.com/PSYTesting/Common/Product/Variant/V1_0" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:ns0="www.tibco.com/plugin/Sleep" xmlns:ns2="http://www.psytesting.com/PSYTesting/Common/Product/Make/V1_0" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:ns1="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:ns4="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:ns3="http://www.tibco.com/Customer/CommonLE/namespace/Public/Common/CustomerRequestHeader.xsd" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns5="http://www.tibco.com/CommonLE2/namespace/Public/Common/RequestHeader.xsd" xmlns:ns13="http://www.tibco.com/Customer/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:ns12="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:BW="java://com.tibco.pe.core.JavaCustomXPATHFunctions" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:pfx11="http://www.psytesting.com/PSYTesting/Corp/Product/Attribute/V1_0" xmlns:pfx12="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:pfx10="http://www.psytesting.com/PSYTesting/Common/Product/ProdLine/V1_0" xmlns:pfx13="http://www.tibco.com/CommonLE2/namespace/Public/Exception/ExceptionRequest.xsd" version="2.0">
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
			<year_code>
				<xsl:value-of select="$Start/input/year_code"/>
			</year_code>
			<make_code>
				<xsl:value-of select="$Start/input/make_code"/>
			</make_code>
			<variant_code>
				<xsl:value-of select="$Start/input/variant_code"/>
			</variant_code>
			<trim_code>
				<xsl:value-of select="$Start/input/trim_code"/>
			</trim_code>
			<body_code>
				<xsl:value-of select="$Start/input/body_code"/>
			</body_code>
			<class_code>
				<xsl:value-of select="$Start/input/class_code"/>
			</class_code>
			<restraint_code>
				<xsl:value-of select="$Start/input/restraint_code"/>
			</restraint_code>
			<pin>
				<xsl:value-of select="$Start/input/pin"/>
			</pin>
			<core_code>
				<xsl:value-of select="$Start/input/core_code"/>
			</core_code>
			<cylinder>
				<xsl:value-of select="$Start/input/cylinder"/>
			</cylinder>
			<trans_code>
				<xsl:value-of select="$Start/input/trans_code"/>
			</trans_code>
			<prod_status>
				<xsl:value-of select="$Start/input/prod_status"/>
			</prod_status>
			<color>
				<xsl:value-of select="$Start/input/color"/>
			</color>
			<collaterals>
				<xsl:value-of select="$Start/input/collaterals"/>
			</collaterals>
			<last_lot_assign>
				<xsl:value-of select="$Start/input/last_lot_assign"/>
			</last_lot_assign>
			<xsl:choose>
				<xsl:when test="exists($Start/input/last_lot_date)">
					<last_lot_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/last_lot_date)">
								<xsl:value-of select="$Start/input/last_lot_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</last_lot_date>
				</xsl:when>
				<xsl:otherwise>
					<last_lot_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<cust_id>
				<xsl:value-of select="$Start/input/cust_id"/>
			</cust_id>
			<license_plate>
				<xsl:value-of select="$Start/input/license_plate"/>
			</license_plate>
			<state>
				<xsl:value-of select="$Start/input/state"/>
			</state>
			<wheel_diameter>
				<xsl:value-of select="$Start/input/wheel_diameter"/>
			</wheel_diameter>
			<entry_date>
				<xsl:value-of select="$Start/input/entry_date"/>
			</entry_date>
			<epa_city>
				<xsl:value-of select="$Start/input/epa_city"/>
			</epa_city>
			<epa_high>
				<xsl:value-of select="$Start/input/epa_high"/>
			</epa_high>
			<esp_class>
				<xsl:value-of select="$Start/input/esp_class"/>
			</esp_class>
			<esp_code>
				<xsl:value-of select="$Start/input/esp_code"/>
			</esp_code>
			<xsl:choose>
				<xsl:when test="exists($Start/input/in_service_date)">
					<in_service_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/in_service_date)">
								<xsl:value-of select="$Start/input/in_service_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</in_service_date>
				</xsl:when>
				<xsl:otherwise>
					<in_service_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/production_date)">
					<production_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/production_date)">
								<xsl:value-of select="$Start/input/production_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</production_date>
				</xsl:when>
				<xsl:otherwise>
					<production_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/nada_avg)">
					<nada_avg>
						<xsl:choose>
							<xsl:when test="exists($Start/input/nada_avg)">
								<xsl:value-of select="$Start/input/nada_avg"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</nada_avg>
				</xsl:when>
				<xsl:otherwise>
					<nada_avg xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/nada_high)">
					<nada_high>
						<xsl:choose>
							<xsl:when test="exists($Start/input/nada_high)">
								<xsl:value-of select="$Start/input/nada_high"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</nada_high>
				</xsl:when>
				<xsl:otherwise>
					<nada_high xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/book_date)">
					<book_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/book_date)">
								<xsl:value-of select="$Start/input/book_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</book_date>
				</xsl:when>
				<xsl:otherwise>
					<book_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/prod_status_date)">
					<prod_status_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/prod_status_date)">
								<xsl:value-of select="$Start/input/prod_status_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</prod_status_date>
				</xsl:when>
				<xsl:otherwise>
					<prod_status_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/prev_prod_status)">
					<prev_prod_status>
						<xsl:choose>
							<xsl:when test="exists($Start/input/prev_prod_status)">
								<xsl:value-of select="$Start/input/prev_prod_status"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</prev_prod_status>
				</xsl:when>
				<xsl:otherwise>
					<prev_prod_status xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/program_flag)">
					<program_flag>
						<xsl:choose>
							<xsl:when test="exists($Start/input/program_flag)">
								<xsl:value-of select="$Start/input/program_flag"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</program_flag>
				</xsl:when>
				<xsl:otherwise>
					<program_flag xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/key_code)">
					<key_code>
						<xsl:choose>
							<xsl:when test="exists($Start/input/key_code)">
								<xsl:value-of select="$Start/input/key_code"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</key_code>
				</xsl:when>
				<xsl:otherwise>
					<key_code xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/int_color)">
					<int_color>
						<xsl:choose>
							<xsl:when test="exists($Start/input/int_color)">
								<xsl:value-of select="$Start/input/int_color"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</int_color>
				</xsl:when>
				<xsl:otherwise>
					<int_color xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/int_descrip)">
					<int_descrip>
						<xsl:choose>
							<xsl:when test="exists($Start/input/int_descrip)">
								<xsl:value-of select="$Start/input/int_descrip"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</int_descrip>
				</xsl:when>
				<xsl:otherwise>
					<int_descrip xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/top_color)">
					<top_color>
						<xsl:choose>
							<xsl:when test="exists($Start/input/top_color)">
								<xsl:value-of select="$Start/input/top_color"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</top_color>
				</xsl:when>
				<xsl:otherwise>
					<top_color xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/warranty_months)">
					<warranty_months>
						<xsl:choose>
							<xsl:when test="exists($Start/input/warranty_months)">
								<xsl:value-of select="$Start/input/warranty_months"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</warranty_months>
				</xsl:when>
				<xsl:otherwise>
					<warranty_months xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/warranty_miles)">
					<warranty_miles>
						<xsl:choose>
							<xsl:when test="exists($Start/input/warranty_miles)">
								<xsl:value-of select="$Start/input/warranty_miles"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</warranty_miles>
				</xsl:when>
				<xsl:otherwise>
					<warranty_miles xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/msrp)">
					<msrp>
						<xsl:choose>
							<xsl:when test="exists($Start/input/msrp)">
								<xsl:value-of select="$Start/input/msrp"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</msrp>
				</xsl:when>
				<xsl:otherwise>
					<msrp xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/weight)">
					<weight>
						<xsl:choose>
							<xsl:when test="exists($Start/input/weight)">
								<xsl:value-of select="$Start/input/weight"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</weight>
				</xsl:when>
				<xsl:otherwise>
					<weight xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/odometer_digits)">
					<odometer_digits>
						<xsl:choose>
							<xsl:when test="exists($Start/input/odometer_digits)">
								<xsl:value-of select="$Start/input/odometer_digits"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</odometer_digits>
				</xsl:when>
				<xsl:otherwise>
					<odometer_digits xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/registration_date)">
					<registration_date>
						<xsl:choose>
							<xsl:when test="exists($Start/input/registration_date)">
								<xsl:value-of select="$Start/input/registration_date"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</registration_date>
				</xsl:when>
				<xsl:otherwise>
					<registration_date xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/tonnage)">
					<tonnage>
						<xsl:choose>
							<xsl:when test="exists($Start/input/tonnage)">
								<xsl:value-of select="$Start/input/tonnage"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</tonnage>
				</xsl:when>
				<xsl:otherwise>
					<tonnage xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/body_variant)">
					<body_variant>
						<xsl:choose>
							<xsl:when test="exists($Start/input/body_variant)">
								<xsl:value-of select="$Start/input/body_variant"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</body_variant>
				</xsl:when>
				<xsl:otherwise>
					<body_variant xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/package)">
					<package>
						<xsl:choose>
							<xsl:when test="exists($Start/input/package)">
								<xsl:value-of select="$Start/input/package"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</package>
				</xsl:when>
				<xsl:otherwise>
					<package xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/discounts)">
					<discounts>
						<xsl:choose>
							<xsl:when test="exists($Start/input/discounts)">
								<xsl:value-of select="$Start/input/discounts"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</discounts>
				</xsl:when>
				<xsl:otherwise>
					<discounts xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/state_class_code)">
					<state_class_code>
						<xsl:choose>
							<xsl:when test="exists($Start/input/state_class_code)">
								<xsl:value-of select="$Start/input/state_class_code"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</state_class_code>
				</xsl:when>
				<xsl:otherwise>
					<state_class_code xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/booked_flag)">
					<booked_flag>
						<xsl:choose>
							<xsl:when test="exists($Start/input/booked_flag)">
								<xsl:value-of select="$Start/input/booked_flag"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</booked_flag>
				</xsl:when>
				<xsl:otherwise>
					<booked_flag xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/xfer_ship_flag)">
					<xfer_ship_flag>
						<xsl:choose>
							<xsl:when test="exists($Start/input/xfer_ship_flag)">
								<xsl:value-of select="$Start/input/xfer_ship_flag"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</xfer_ship_flag>
				</xsl:when>
				<xsl:otherwise>
					<xfer_ship_flag xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/cqi_flag)">
					<cqi_flag>
						<xsl:choose>
							<xsl:when test="exists($Start/input/cqi_flag)">
								<xsl:value-of select="$Start/input/cqi_flag"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</cqi_flag>
				</xsl:when>
				<xsl:otherwise>
					<cqi_flag xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/prod_line)">
					<prod_line>
						<xsl:choose>
							<xsl:when test="exists($Start/input/prod_line)">
								<xsl:value-of select="$Start/input/prod_line"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</prod_line>
				</xsl:when>
				<xsl:otherwise>
					<prod_line xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/fuel_type)">
					<fuel_type>
						<xsl:choose>
							<xsl:when test="exists($Start/input/fuel_type)">
								<xsl:value-of select="$Start/input/fuel_type"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</fuel_type>
				</xsl:when>
				<xsl:otherwise>
					<fuel_type>
						<xsl:choose>
							<xsl:when test="exists($Start/input/fuel_type)">
								<xsl:value-of select="$Start/input/fuel_type"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</fuel_type>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/eligible_code)">
					<eligible_code>
						<xsl:choose>
							<xsl:when test="exists($Start/input/eligible_code)">
								<xsl:value-of select="$Start/input/eligible_code"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</eligible_code>
				</xsl:when>
				<xsl:otherwise>
					<eligible_code xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/pin_last_6)">
					<pin_last_6>
						<xsl:choose>
							<xsl:when test="exists($Start/input/pin_last_6)">
								<xsl:value-of select="$Start/input/pin_last_6"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</pin_last_6>
				</xsl:when>
				<xsl:otherwise>
					<pin_last_6 xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/booked_loc_num)">
					<booked_loc_num>
						<xsl:choose>
							<xsl:when test="exists($Start/input/booked_loc_num)">
								<xsl:value-of select="$Start/input/booked_loc_num"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</booked_loc_num>
				</xsl:when>
				<xsl:otherwise>
					<booked_loc_num xsi:nil="true"/>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:choose>
				<xsl:when test="exists($Start/input/physical_loc_num)">
					<physical_loc_num>
						<xsl:choose>
							<xsl:when test="exists($Start/input/physical_loc_num)">
								<xsl:value-of select="$Start/input/physical_loc_num"/>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="xsi:nil">true</xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
					</physical_loc_num>
				</xsl:when>
				<xsl:otherwise>
					<physical_loc_num xsi:nil="true"/>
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
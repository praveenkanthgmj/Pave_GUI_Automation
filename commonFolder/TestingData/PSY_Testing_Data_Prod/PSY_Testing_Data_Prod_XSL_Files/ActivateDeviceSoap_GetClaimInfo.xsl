<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pfx12="http://esp.psyncopate.com/mo" xmlns:ns4="http://www.tibco.com/pe/DeployedVarsType" xmlns:pfx="http://www.psyncopate.com/csi/claim/createclaim" xmlns:pfx7="http://www.psyncopate.com/csi/base" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:pfx4="http://www.psyncopate.com/csi/claim/getclaiminfo" xmlns:ns5="http://tibco.com/namespaces/tnt/plugins/soap" xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:ns1="http://schemas.tibco.com/bw/plugins/http/5.0/httpExceptions" xmlns:ns="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns2="http://schemas.tibco.com/bw/pe/plugin/5.0/exceptions" xmlns:pfx2="http://xmlns.example.com/unique/default/namespace/1073503881527" xmlns:ns7="http://schemas.datacontract.org/2004/07/AssetRecovery_Service.Entities" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:pfx3="http://tempuri.org/" xmlns:ns6="http://xmlns.tibco.com/encodings/mime" xmlns:pfx14="http://esp.psyncopate.com/service" xmlns:pfx16="http://esp.psyncopate.com/service" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:pfx5="http://www.apertio.com/webservice/PHSUsNapSoap/v1" xmlns:pfx6="http://www.tibco.com/ns/no_namespace_schema_location/Common/Interfaces/Provision/DSPA/ProvisioningRequest.xsd" xmlns:ns3="http://www.tibco.com/pe/EngineTypes" xmlns:wsdl="http://schemas.xmlsoap.org/wsdl/" xmlns:ns8="http://www.psyncopate.com/co/claim" xmlns:pfx8="http://www.psyncopate.com/od/orderdownload" xmlns:pfx9="http://www.psyncopate.com/wms/orderdownload" xmlns:pfx15="http://www.psyncopate.com/customerorder/ordersubmit" xmlns:util="java://Util" xmlns:pfx21="http://www.psyncopate.com/co/DetailType" xmlns:pfx13="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:pfx17="http://www.tibco.com/CommonLE2/namespace/Public/Exception/ExceptionRequest.xsd" xmlns:ns0="http://www.tibco.com/xmlns/aemeta/services/2002" xmlns:ns13="http://www.tibco.com/Customer/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:ns9="http://www.psytesting.com/PSYTesting//Product/AuctionPurchase/V1_0" xmlns:ns12="http://www.tibco.com/PSYtesting/CommonLE/namespace/Public/Logging/PSYTestingLogRequest.xsd" xmlns:BW="java://com.tibco.pe.core.JavaCustomXPATHFunctions" xmlns:ns11="http://www.psytesting.com/PSYTesting/Common/Product/PriorUseDefinition/V1_0" xmlns:ns10="http://www.tibco.com/CommonLE2/namespace/Public/Common/RequestHeader.xsd" xmlns:ns15="http://www.psytesting.com/PSYTesting/Common/Product/PriorUse/V1_0" xmlns:ns14="http://www.psytesting.com/PSYTesting/Common/Product/PriorUseItem/V1_0" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="some-node" select="/container/some-node"/>
		<xsl:variable name="_processContext" select="/container/processContext"/>
		<xsl:variable name="_globalVariables" select="/container/globalVariables"/>
		<xsl:variable name="_error_SoapReqResp_QueryEftBankAccounts" select="/container/error_SoapReqResp_QueryEftBankAccounts"/>
		<xsl:variable name="_error_JMS-Topic-Publisher" select="/container/error_JMS-Topic-Publisher"/>
		<xsl:variable name="_error_Check-Product-Inventory" select="/container/error_Check-Product-Inventory"/>
		<xsl:variable name="_error" select="/container/error"/>
		<xsl:variable name="Start" select="/container/Start"/>
		<xsl:variable name="Sequence_DB_Sub" select="/container/Sequence_DB_Sub"/>
		<xsl:variable name="LocalVariables" select="/container/LocalVariables"/>
		<xsl:variable name="GetCLEHeader" select="/container/GetCLEHeader"/>
		<order>
			<pfx9:OrderDownloadInsert>
				<xsl:if test="tib:trim($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ToAddress/@AddressType)=&quot;COLLECTION_POINT&quot;">
					<pfx9:I3INPT00>
						<xsl:variable name="PickUpSecurityCode" select="if(tib:trim($Start/pfx8:OrderDownload/pfx8:PublishFields/pfx8:field26)!='') then tib:trim($Start/pfx8:OrderDownload/pfx8:PublishFields/pfx8:field26) else '0000'"/>
						<pfx9:PIINBR>
							<xsl:value-of select="7"/>
						</pfx9:PIINBR>
						<pfx9:PIITYP>
							<xsl:value-of select="'RC'"/>
						</pfx9:PIITYP>
						<pfx9:PIIDES>
							<xsl:value-of select="tib:pad($PickUpSecurityCode,6,' ')"/>
						</pfx9:PIIDES>
						<xsl:if test="$Start/pfx8:OrderDownload/pfx8:Shipment/@ShipmentNo">
							<pfx9:PIPCTL>
								<xsl:value-of select="$Start/pfx8:OrderDownload/pfx8:Shipment/@ShipmentNo"/>
							</pfx9:PIPCTL>
						</xsl:if>
						<pfx9:PIBCTN>
							<xsl:value-of select="$Sequence_DB_Sub/root/sequence_next_value"/>
						</pfx9:PIBCTN>
						<pfx9:PIICOD>
							<xsl:value-of select="'RC'"/>
						</pfx9:PIICOD>
						<process_machine>
							<xsl:value-of select="$_processContext/ns:ProcessContext/EngineName"/>
						</process_machine>
						<ns1:ActivityInput>
							<message>
								<xsl:value-of select="concat( &quot;Error trying to send LogRequest to CLE JMS Queue:    &quot; ,    tib:render-xml($_error_JMS-Topic-Publisher/ActivityErrors, false() , true()) )"/>
							</message>
							<messageCode>
								<xsl:value-of select="&quot;CLE-LOG-QSEND-ERROR&quot;"/>
							</messageCode>
						</ns1:ActivityInput>
						<input>
							<xsl:if test="$GetCLEHeader/ns4:Header/ns4:Message">
								<source>
									<xsl:value-of select="$GetCLEHeader/ns4:Header/ns4:Message"/>
								</source>
							</xsl:if>
						</input>
						<log_level>
							<xsl:value-of select="if (upper-case($Start/root/servicePartnerId)='MKB') then $_globalVariables/ns1:GlobalVariables/PHS/Logging/ServicePartner_Logging_Level  else  $_globalVariables/ns1:GlobalVariables/PHS/Env/Adapters/SOAP/WSC_LogLevel_SoapLayer"/>
						</log_level>
						<data>
							<xsl:if test="exists($_error_Check-Product-Inventory/pfx12:ExceptionRequest)">
								<pfx17:ExceptionRequest>
									<ns10:Header>
										<ns10:ApplicationID>
											<xsl:value-of select="'KMXESB'"/>
										</ns10:ApplicationID>
										<ns10:Hostname>
											<xsl:value-of select="BW:getHostName()"/>
										</ns10:Hostname>
										<ns10:Timestamp>
											<xsl:value-of select="current-dateTime()"/>
										</ns10:Timestamp>
										<ns10:Message>
											<xsl:value-of select="concat('Error while performing an product inventory check for auction purchase PIN = ',$Start/pfx16:ProductPurchase/pfx16:Detail/pfx16:PurchaseType/ns9:Product/ns9:PIN, ', LocationID = ',$Start/pfx16:ProductPurchase/pfx16:Header/pfx16:BookedLocation)"/>
										</ns10:Message>
									</ns10:Header>
									<ExceptionCode>
										<xsl:value-of select="'2006'"/>
									</ExceptionCode>
									<StackTrace>
										<xsl:value-of select="tib:render-xml($_error/ns:ErrorReport)"/>
									</StackTrace>
								</pfx17:ExceptionRequest>
							</xsl:if>
						</data>
						<pfx9:compareDateTime>
							<xsl:if test="tib:trim($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ToAddress/@AddressType)=&quot;COLLECTION_POINT&quot;">
								<pfx9:compareDate>
									<xsl:variable name="dateFormat" select="&quot;yyyy-MM-dd-HH.mm.ss&quot;"/>
									<xsl:variable name="timestamp" select="tib:substring-before-last($Start/root/pfx13:transaction/timestamp, '.')"/>
									<xsl:value-of select="tib:compare-dateTime($dateFormat, current-dateTime())"/>
								</pfx9:compareDate>
							</xsl:if>
						</pfx9:compareDateTime>
						<pfx9:formatDateTime>
							<xsl:if test="tib:trim($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ToAddress/@AddressType)=&quot;COLLECTION_POINT&quot;">
								<pfx9:compareDate>
									<xsl:variable name="dateFormat" select="&quot;yyyy-MM-dd-HH.mm.ss&quot;"/>
									<xsl:variable name="timestamp" select="tib:substring-before-last($Start/root/pfx13:transaction/timestamp, '.')"/>
									<xsl:value-of select="tib:format-dateTime($dateFormat,$Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@OrderDate)"/>
								</pfx9:compareDate>
							</xsl:if>
						</pfx9:formatDateTime>
						<pfx9:PHORDT>
							<xsl:value-of select="if(tib:compare-dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@OrderDate, current-dateTime())=&quot;1&quot;) then tib:format-date(&quot;yyMMdd&quot;, current-date()) else tib:format-dateTime(&quot;yyMMdd&quot;,$Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@OrderDate)"/>
						</pfx9:PHORDT>
						<pfx9:PHPDCR>
							<xsl:value-of select="if(tib:validate-dateTime('yyyy-MM-dd', $Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts)) then number(concat(tib:right(tib:get-year-from-dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts),2) ,tib:get-month-from-dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts), tib:get-day-from-dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts))) else 0"/>
						</pfx9:PHPDCR>
						<pfx9:PHPDCR>
							<xsl:value-of select="if(tib:validate-dateTime('yyyy-MM-dd', $Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts)) then number(concat(tib:right(tib:get-year-from-dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts),2) ,tib:get-month-from-dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts), tib:get-day-from-dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts))) else 0"/>
						</pfx9:PHPDCR>
						<pfx9:message>
							<xsl:value-of select="if (tib:index-of($_error_SoapReqResp_QueryEftBankAccounts/ActivityErrors/defaultFaultElement/faultstring,&quot;:&quot;) &gt; 0) then   substring-after($_error_SoapReqResp_QueryEftBankAccounts/ActivityErrors/defaultFaultElement/faultstring,&quot;:&quot;) else   $_error_SoapReqResp_QueryEftBankAccounts/ActivityErrors/defaultFaultElement/faultstring"/>
						</pfx9:message>
						<pfx9:messageSet>
							<xsl:value-of select="if (tib:index-of($Start/root/pfx5:PBRegisterRequest/pfx5:Email, &quot;@&quot;) = tib:last-index-of($Start/root/pfx5:PBRegisterRequest/pfx5:Email, &quot;.&quot;)) then (tib:index-of($Start/root/pfx5:PBRegisterRequest/pfx5:Email, &quot;@&quot;) &gt; tib:last-index-of($Start/root/pfx5:PBRegisterRequest/pfx5:Email, &quot;.&quot;)) else 0"/>
						</pfx9:messageSet>
						<pfx9:message_timestamp>
							<xsl:value-of select="concat(&quot;This is a test Report in EDW . Total response time:&quot;,tib:timestamp() - $LocalVariables/root/Timestamp,&quot; milliseconds.&quot;)"/>
						</pfx9:message_timestamp>
						<Expires>
							<xsl:value-of select="tib:format-dateTime(&quot;EEE, dd MMM yyyy HH:mm:ss zzz&quot;, tib:current-dateTime-timezone(0, 0))"/>
						</Expires>
						<pfx9:message_last_index_of>
							<xsl:value-of select="tib:last-index-of($Start/root/pfx5:PBRegisterRequest/pfx5:Email, &quot;.&quot;)"/>
						</pfx9:message_last_index_of>
						<pfx9:DatabaseEvent>
							<xsl:variable name="dateFormat" select="yyyy-MM-dd-HH.mm.ss"/>
							<xsl:variable name="timestamp" select="tib:substring-before-last($Start/root/pfx13:transaction/timestamp, '.')"/>
							<pfx9:databaseName>
								<xsl:value-of select="$Start/root/pfx13:transaction/source_database_name"/>
							</pfx9:databaseName>
							<xsl:choose>
								<xsl:when test="tib:validate-dateTime($dateFormat,$timestamp)">
									<pfx9:commitDate>
										<xsl:value-of select="tib:parse-dateTime($dateFormat,$timestamp)"/>
									</pfx9:commitDate>
								</xsl:when>
								<xsl:otherwise>
									<pfx9:commitDate>
										<xsl:value-of select="current-dateTime()"/>
									</pfx9:commitDate>
								</xsl:otherwise>
							</xsl:choose>
						</pfx9:DatabaseEvent>
					</pfx9:I3INPT00>
				</xsl:if>
			</pfx9:OrderDownloadInsert>
			<xsl:variable name="some-node">
				<book>
					<title>XML Basics</title>
				</book>
			</xsl:variable>
			<Transaction>
				<xsl:value-of select="tib:render-xml($some-node)"/>
			</Transaction>
			<expirationMonth>
				<xsl:value-of select="tib:pad-front(tib:get-month-from-date(tib:parse-date('MM/yyyy',current()/@EntityExpDate)), 2, 0)"/>
			</expirationMonth>
		</order>
	</xsl:template>
</xsl:stylesheet>
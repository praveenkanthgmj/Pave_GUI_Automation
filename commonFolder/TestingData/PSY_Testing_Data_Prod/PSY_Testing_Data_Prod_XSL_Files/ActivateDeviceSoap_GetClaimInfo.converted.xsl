<?xml version="1.0" ?>
<xsl:stylesheet xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:custom="http://psyncopate.io/custom" xmlns:fn="http://www.w3.org/2005/xpath-functions" xmlns:saxon="http://saxon.sf.net/" xmlns:ns="http://psyncopate.io/pe/GenerateErrorActivity/InputSchema" xmlns:ns1="http://schemas.psyncopate.io/bw/plugins/http/5.0/httpExceptions" xmlns:ns10="http://psyncopate.io/CommonLE2/namespace/Public/Common/RequestHeader.xsd" xmlns:ns4="http://psyncopate.io/pe/DeployedVarsType" xmlns:ns9="http://www.psytesting.com/PSYTesting//Product/AuctionPurchase/V1_0" xmlns:pfx12="http://esp.psyncopate.com/mo" xmlns:pfx13="http://psyncopate.io/PSYtesting/CommonLE/namespace/Public/Exception/CustomerExceptionRequest.xsd" xmlns:pfx16="http://esp.psyncopate.com/service" xmlns:pfx17="http://psyncopate.io/CommonLE2/namespace/Public/Exception/ExceptionRequest.xsd" xmlns:pfx5="http://www.apertio.com/webservice/PHSUsNapSoap/v1" xmlns:pfx8="http://www.psyncopate.com/od/orderdownload" xmlns:pfx9="http://www.psyncopate.com/wms/orderdownload" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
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
				<xsl:if test="normalize-space($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ToAddress/@AddressType)=&quot;COLLECTION_POINT&quot;">
					<pfx9:I3INPT00>
						<xsl:variable name="PickUpSecurityCode" select="if(normalize-space($Start/pfx8:OrderDownload/pfx8:PublishFields/pfx8:field26)!='') then normalize-space($Start/pfx8:OrderDownload/pfx8:PublishFields/pfx8:field26) else '0000'"/>
						<pfx9:PIINBR>
							<xsl:value-of select="7"/>
						</pfx9:PIINBR>
						<pfx9:PIITYP>
							<xsl:value-of select="'RC'"/>
						</pfx9:PIITYP>
						<pfx9:PIIDES>
							<xsl:value-of select="custom:pad($PickUpSecurityCode,6,' ')"/>
						</pfx9:PIIDES>
						<xsl:if test="$Start/pfx8:OrderDownload/pfx8:Shipment/@ShipmentNo">
							<pfx9:PIPCTL>
								<xsl:value-of select="$Start/pfx8:OrderDownload/pfx8:Shipment/@ShipmentNo"/>
							</pfx9:PIPCTL>
						</xsl:if>
						<pfx9:PIBCTN>
							<!--External input reference is applicable -->
							<xsl:value-of select="$Sequence_DB_Sub/root/sequence_next_value"/>
						</pfx9:PIBCTN>
						<pfx9:PIICOD>
							<xsl:value-of select="'RC'"/>
						</pfx9:PIICOD>
						<process_machine>
							<!--External input reference is applicable -->
							<xsl:value-of select="$_processContext/ns:ProcessContext/EngineName"/>
						</process_machine>
						<ns1:ActivityInput>
							<message>
								<!--External input reference is applicable -->
								<xsl:value-of select="concat( &quot;Error trying to send LogRequest to CLE JMS Queue:    &quot; ,    xs:string($_error_JMS-Topic-Publisher/ActivityErrors) )"/>
							</message>
							<messageCode>
								<xsl:value-of select="&quot;CLE-LOG-QSEND-ERROR&quot;"/>
							</messageCode>
						</ns1:ActivityInput>
						<input>
							<!--External input reference is applicable -->
							<xsl:if test="$GetCLEHeader/ns4:Header/ns4:Message">
								<source>
									<!--External input reference is applicable -->
									<xsl:value-of select="$GetCLEHeader/ns4:Header/ns4:Message"/>
								</source>
							</xsl:if>
						</input>
						<log_level>
							<!--Global variable reference not found-->
							<xsl:value-of select="if (upper-case($Start/root/servicePartnerId)='MKB') then $_globalVariables/ns1:GlobalVariables/PHS/Logging/ServicePartner_Logging_Level  else  1"/>
						</log_level>
						<data>
							<!--External input reference is applicable -->
							<xsl:if test="exists($_error_Check-Product-Inventory/pfx12:ExceptionRequest)">
								<pfx17:ExceptionRequest>
									<ns10:Header>
										<ns10:ApplicationID>
											<xsl:value-of select="'KMXESB'"/>
										</ns10:ApplicationID>
										<ns10:Hostname>
											<xsl:value-of select="custom:getHostName()"/>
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
										<!--External input reference is applicable -->
										<xsl:copy-of select="($_error/ns:ErrorReport)"/>
									</StackTrace>
								</pfx17:ExceptionRequest>
							</xsl:if>
						</data>
						<pfx9:compareDateTime>
							<xsl:if test="normalize-space($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ToAddress/@AddressType)=&quot;COLLECTION_POINT&quot;">
								<pfx9:compareDate>
									<xsl:variable name="dateFormat" select="&quot;yyyy-MM-dd-HH.mm.ss&quot;"/>
									<xsl:variable name="timestamp" select="custom:substring-before-last($Start/root/pfx13:transaction/timestamp,'.')"/>
									<xsl:value-of select="custom:compare-dateTime($dateFormat, current-dateTime())"/>
								</pfx9:compareDate>
							</xsl:if>
						</pfx9:compareDateTime>
						<pfx9:formatDateTime>
							<xsl:if test="normalize-space($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ToAddress/@AddressType)=&quot;COLLECTION_POINT&quot;">
								<pfx9:compareDate>
									<xsl:variable name="dateFormat" select="&quot;yyyy-MM-dd-HH.mm.ss&quot;"/>
									<xsl:variable name="timestamp" select="custom:substring-before-last($Start/root/pfx13:transaction/timestamp,'.')"/>
									<xsl:value-of select="format-dateTime(xs:dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@OrderDate),$dateFormat)"/>
								</pfx9:compareDate>
							</xsl:if>
						</pfx9:formatDateTime>
						<pfx9:PHORDT>
							<xsl:value-of select="if(custom:compare-dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@OrderDate, current-dateTime())=&quot;1&quot;) then format-date(xs:date(current-date()),&quot;[Y02][M02][D02]&quot;) else format-dateTime(xs:dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@OrderDate),&quot;[Y02][M02][D02]&quot;)"/>
						</pfx9:PHORDT>
						<pfx9:PHPDCR>
							<xsl:value-of select="if(matches($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts,&quot;\d{4}-\d{2}-\d{2}&quot;)) then number(concat(custom:right(year-from-dateTime(xs:dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts)),2) ,month-from-dateTime(xs:dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts)), day-from-dateTime(xs:dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts)))) else 0"/>
						</pfx9:PHPDCR>
						<pfx9:PHPDCR>
							<xsl:value-of select="if(matches($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts,&quot;\d{4}-\d{2}-\d{2}&quot;)) then number(concat(custom:right(year-from-dateTime(xs:dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts)),2) ,month-from-dateTime(xs:dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts)), day-from-dateTime(xs:dateTime($Start/pfx8:OrderDownload/pfx8:Shipment/pfx8:ShipmentLines/pfx8:ShipmentLine[1]/pfx8:Order/@Createts)))) else 0"/>
						</pfx9:PHPDCR>
						<pfx9:message>
							<!--External input reference is applicable -->
							<xsl:value-of select="if (index-of($_error_SoapReqResp_QueryEftBankAccounts/ActivityErrors/defaultFaultElement/faultstring,&quot;:&quot;) &gt; 0) then   substring-after($_error_SoapReqResp_QueryEftBankAccounts/ActivityErrors/defaultFaultElement/faultstring,&quot;:&quot;) else   $_error_SoapReqResp_QueryEftBankAccounts/ActivityErrors/defaultFaultElement/faultstring"/>
						</pfx9:message>
						<pfx9:messageSet>
							<xsl:value-of select="if (index-of($Start/root/pfx5:PBRegisterRequest/pfx5:Email, &quot;@&quot;) = count($Start/root/pfx5:PBRegisterRequest/pfx5:Email) - number(index-of(reverse($Start/root/pfx5:PBRegisterRequest/pfx5:Email),&quot;.&quot;)) + 1) then (index-of($Start/root/pfx5:PBRegisterRequest/pfx5:Email, &quot;@&quot;) &gt; count($Start/root/pfx5:PBRegisterRequest/pfx5:Email) - number(index-of(reverse($Start/root/pfx5:PBRegisterRequest/pfx5:Email),&quot;.&quot;)) + 1) else 0"/>
						</pfx9:messageSet>
						<pfx9:message_timestamp>
							<xsl:value-of select="concat(&quot;This is a test Report in EDW . Total response time:&quot;,current-dateTime() - xs:dateTime($LocalVariables/root/Timestamp),&quot; milliseconds.&quot;)"/>
						</pfx9:message_timestamp>
						<Expires>
							<xsl:value-of select="format-dateTime(xs:dateTime(current-dateTime()),' [FNn],dd MMM yyyy HH:mm:ss zzz')"/>
						</Expires>
						<pfx9:message_last_index_of>
							<xsl:value-of select="count($Start/root/pfx5:PBRegisterRequest/pfx5:Email) - number(index-of(reverse($Start/root/pfx5:PBRegisterRequest/pfx5:Email),&quot;.&quot;)) + 1"/>
						</pfx9:message_last_index_of>
						<pfx9:DatabaseEvent>
							<xsl:variable name="dateFormat" select="yyyy-MM-dd-HH.mm.ss"/>
							<xsl:variable name="timestamp" select="custom:substring-before-last($Start/root/pfx13:transaction/timestamp,'.')"/>
							<pfx9:databaseName>
								<xsl:value-of select="$Start/root/pfx13:transaction/source_database_name"/>
							</pfx9:databaseName>
							<xsl:choose>
								<xsl:when test="matches($timestamp,&quot;$\d{1}ateFor\d{1}at&quot;)">
									<pfx9:commitDate>
										<xsl:value-of select="format-dateTime(xs:dateTime($timestamp),$dateFormat)"/>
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
				<xsl:copy-of select="($some-node)"/>
			</Transaction>
			<expirationMonth>
				<xsl:value-of select="custom:pad-front(month-from-date(xs:date(format-date(xs:date(current()/@EntityExpDate),'[M02]/[Y]'))),2,'0')"/>
			</expirationMonth>
		</order>
	</xsl:template>
	<xsl:function name="custom:pad">
		<xsl:param name="field"/>
		<xsl:param name="count" as="xs:integer"/>
		<xsl:param name="character"/>
		<xsl:value-of select="custom:padding($field,$count,$character,true())"/>
	</xsl:function>
	<xsl:function name="custom:padding" as="xs:string">
		<xsl:param name="field"/>
		<xsl:param name="count" as="xs:integer"/>
		<xsl:param name="character" as="xs:string?"/>
		<xsl:param name="isLeft" as="xs:boolean"/>
		<xsl:choose>
			<xsl:when test="$isLeft">
				<xsl:value-of select="concat($field, substring(string-join(for $i in 1 to $count - string-length($field) return $character, ''), 1, $count - string-length($field)))"/>
			</xsl:when>
			<xsl:otherwise>
				<xsl:value-of select="concat(substring(string-join(for $i in 1 to $count - string-length($field) return $character, ''), 1, $count - string-length($field)), $field)"/>
			</xsl:otherwise>
		</xsl:choose>
	</xsl:function>
	<xsl:function name="custom:getHostName">
		<xsl:value-of select="'localhost'"/>
	</xsl:function>
	<xsl:function name="custom:substring-before-last">
		<xsl:param name="field"/>
		<xsl:param name="character"/>
		<xsl:variable name="tokens" select="tokenize($field, $character)"/>
		<xsl:value-of select="substring($field, 1, string-length($field) - string-length($tokens[last()]) - 1)"/>
	</xsl:function>
	<xsl:function name="custom:compare-dateTime">
		<xsl:param name="dateTime1"/>
		<xsl:param name="dateTime2"/>
		<xsl:choose>
			<xsl:when test="xs:dateTime($dateTime1) &lt; xs:dateTime($dateTime2)">
				<xsl:value-of select="'-1'"/>
			</xsl:when>
			<xsl:when test="xs:dateTime($dateTime1) &gt; xs:dateTime($dateTime2)">
				<xsl:value-of select="'1'"/>
			</xsl:when>
			<xsl:otherwise>
				<xsl:value-of select="'0'"/>
			</xsl:otherwise>
		</xsl:choose>
	</xsl:function>
	<xsl:function name="custom:right">
		<xsl:param name="inputString"/>
		<xsl:param name="count" as="xs:integer"/>
		<xsl:choose>
			<!-- If count is 0 or less, return an empty string -->
			<xsl:when test="$count &lt;= 0">
				<xsl:value-of select="''"/>
			</xsl:when>
			<!-- If count is greater than or equal to the length of the string, return the whole string -->
			<xsl:when test="$count &gt;= string-length($inputString)">
				<xsl:value-of select="$inputString"/>
			</xsl:when>
			<!-- Otherwise, return the substring from the rightmost side -->
			<xsl:otherwise>
				<xsl:value-of select="substring($inputString, string-length($inputString) - $count + 1)"/>
			</xsl:otherwise>
		</xsl:choose>
	</xsl:function>
	<xsl:function name="custom:pad-front">
		<xsl:param name="field"/>
		<xsl:param name="count" as="xs:integer"/>
		<xsl:value-of select="custom:padding($field,$count,' ',false())"/>
	</xsl:function>
	<!-- Pad-front with character -->
	<xsl:function name="custom:pad-front">
		<xsl:param name="field"/>
		<xsl:param name="count" as="xs:integer"/>
		<xsl:param name="character" as="xs:string"/>
		<xsl:value-of select="custom:padding($field,$count,$character,false())"/>
	</xsl:function>
</xsl:stylesheet>
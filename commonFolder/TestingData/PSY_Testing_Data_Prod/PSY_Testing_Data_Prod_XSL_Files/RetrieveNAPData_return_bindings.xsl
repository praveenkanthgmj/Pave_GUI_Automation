<?xml version="1.0" ?>
<xsl:stylesheet xmlns:pd="http://xmlns.tibco.com/bw/process/2003" xmlns:ns2="http://www.tibco.com/pe/EngineTypes" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:ns1="http://schemas.tibco.com/bw/plugins/xml/5.0/xmlExceptions" xmlns:ns="http://www.tibco.com/pe/GenerateErrorActivity/InputSchema" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:tib="http://www.tibco.com/bw/xslt/custom-functions" xmlns:pfx3="http://www.tibco.com/ns/no_namespace_schema_location/Applications/NAP/Resources/Schemas/CustomerTransaction-v15.xsd" xmlns:pfx2="http://xmlns.example.com/unique/default/namespace/1073503881527" xmlns:pfx="http://www.tibco.com/ns/no_namespace_schema_location/Applications/DUS/Resources/Schemas/CustomerTransactionDUS.xsd" xmlns:pfx4="http://www.tibco.com/ns/no_namespace_schema_location/Applications/NAP/Resources/Schemas/CustomerTransactionNAP.xsd" version="2.0">
	<xsl:template match="/">
		<xsl:variable name="parseData" select="/container/parseData"/>
		<xsl:variable name="Render-XML" select="/container/Render-XML"/>
		<root>
			<xsl:for-each select="$parseData/CustomerTransactions">
				<CustomerTransactions>
					<xsl:for-each select="CustomerTransaction">
						<CustomerTransaction>
							<xsl:for-each select="TransactionInfo">
								<TransactionInfo>
									<RequestedAction>
										<xsl:value-of select="RequestedAction"/>
									</RequestedAction>
									<xsl:if test="FieldsModified">
										<FieldsModified>
											<xsl:value-of select="FieldsModified"/>
										</FieldsModified>
									</xsl:if>
									<xsl:if test="CustomerID">
										<CustomerID>
											<xsl:value-of select="CustomerID"/>
										</CustomerID>
									</xsl:if>
									<xsl:if test="meiedn">
										<meiedn>
											<xsl:value-of select="meiedn"/>
										</meiedn>
									</xsl:if>
									<xsl:if test="pin">
										<pin>
											<xsl:value-of select="pin"/>
										</pin>
									</xsl:if>
									<xsl:if test="ieei">
										<ieei>
											<xsl:value-of select="ieei"/>
										</ieei>
									</xsl:if>
									<xsl:if test="iesi">
										<iesi>
											<xsl:value-of select="iesi"/>
										</iesi>
									</xsl:if>
									<xsl:if test="Version">
										<Version>
											<xsl:value-of select="Version"/>
										</Version>
									</xsl:if>
									<xsl:if test="TransactionID">
										<TransactionID>
											<xsl:value-of select="TransactionID"/>
										</TransactionID>
									</xsl:if>
									<VendorID>
										<xsl:value-of select="VendorID"/>
									</VendorID>
								</TransactionInfo>
							</xsl:for-each>
							<xsl:for-each select="PersonalInfo">
								<PersonalInfo>
									<xsl:if test="FirstName">
										<FirstName>
											<xsl:value-of select="FirstName"/>
										</FirstName>
									</xsl:if>
									<xsl:if test="LastName">
										<LastName>
											<xsl:value-of select="LastName"/>
										</LastName>
									</xsl:if>
									<xsl:if test="StreetAddress">
										<StreetAddress>
											<xsl:value-of select="StreetAddress"/>
										</StreetAddress>
									</xsl:if>
									<xsl:if test="City">
										<City>
											<xsl:value-of select="City"/>
										</City>
									</xsl:if>
									<xsl:if test="State">
										<State>
											<xsl:value-of select="State"/>
										</State>
									</xsl:if>
									<xsl:if test="ZipCode">
										<ZipCode>
											<xsl:value-of select="ZipCode"/>
										</ZipCode>
									</xsl:if>
									<xsl:if test="EmailAddress">
										<EmailAddress>
											<xsl:value-of select="EmailAddress"/>
										</EmailAddress>
									</xsl:if>
									<xsl:if test="Birthday">
										<Birthday>
											<xsl:value-of select="Birthday"/>
										</Birthday>
									</xsl:if>
									<xsl:if test="Username">
										<Username>
											<xsl:value-of select="Username"/>
										</Username>
									</xsl:if>
									<xsl:if test="Password">
										<Password>
											<xsl:value-of select="Password"/>
										</Password>
									</xsl:if>
									<xsl:if test="SecurityQuestion">
										<SecurityQuestion>
											<xsl:value-of select="SecurityQuestion"/>
										</SecurityQuestion>
									</xsl:if>
									<xsl:if test="SecurityAnswer">
										<SecurityAnswer>
											<xsl:value-of select="SecurityAnswer"/>
										</SecurityAnswer>
									</xsl:if>
								</PersonalInfo>
							</xsl:for-each>
							<xsl:for-each select="AccountInfo">
								<AccountInfo>
									<xsl:if test="AccountStatus">
										<AccountStatus>
											<xsl:value-of select="AccountStatus"/>
										</AccountStatus>
									</xsl:if>
									<xsl:if test="IsRegistered">
										<IsRegistered>
											<xsl:value-of select="IsRegistered"/>
										</IsRegistered>
									</xsl:if>
									<xsl:if test="IsPartiallyRegistered">
										<IsPartiallyRegistered>
											<xsl:value-of select="IsPartiallyRegistered"/>
										</IsPartiallyRegistered>
									</xsl:if>
									<xsl:if test="IsMaster">
										<IsMaster>
											<xsl:value-of select="IsMaster"/>
										</IsMaster>
									</xsl:if>
									<xsl:if test="IsPrepaid">
										<IsPrepaid>
											<xsl:value-of select="IsPrepaid"/>
										</IsPrepaid>
									</xsl:if>
									<xsl:if test="IsTakeControl">
										<IsTakeControl>
											<xsl:value-of select="IsTakeControl"/>
										</IsTakeControl>
									</xsl:if>
									<xsl:if test="MustChangePassword">
										<MustChangePassword>
											<xsl:value-of select="MustChangePassword"/>
										</MustChangePassword>
									</xsl:if>
									<xsl:if test="CustomerID">
										<CustomerID>
											<xsl:value-of select="CustomerID"/>
										</CustomerID>
									</xsl:if>
									<xsl:if test="meiedn">
										<meiedn>
											<xsl:value-of select="meiedn"/>
										</meiedn>
									</xsl:if>
									<xsl:if test="oldmeiedn">
										<oldmeiedn>
											<xsl:value-of select="oldmeiedn"/>
										</oldmeiedn>
									</xsl:if>
									<xsl:if test="iesi">
										<iesi>
											<xsl:value-of select="iesi"/>
										</iesi>
									</xsl:if>
									<xsl:if test="oldiesi">
										<oldiesi>
											<xsl:value-of select="oldiesi"/>
										</oldiesi>
									</xsl:if>
									<xsl:if test="mac-address">
										<mac-address>
											<xsl:value-of select="mac-address"/>
										</mac-address>
									</xsl:if>
									<xsl:if test="OperatorProfile">
										<OperatorProfile>
											<xsl:value-of select="OperatorProfile"/>
										</OperatorProfile>
									</xsl:if>
									<xsl:if test="pin">
										<pin>
											<xsl:value-of select="pin"/>
										</pin>
									</xsl:if>
									<xsl:if test="ieei">
										<ieei>
											<xsl:value-of select="ieei"/>
										</ieei>
									</xsl:if>
									<xsl:if test="oldBan">
										<oldBan>
											<xsl:value-of select="oldBan"/>
										</oldBan>
									</xsl:if>
									<xsl:if test="ban">
										<ban>
											<xsl:value-of select="ban"/>
										</ban>
									</xsl:if>
									<xsl:if test="oldAccountType">
										<oldAccountType>
											<xsl:value-of select="oldAccountType"/>
										</oldAccountType>
									</xsl:if>
									<xsl:if test="accountType">
										<accountType>
											<xsl:value-of select="accountType"/>
										</accountType>
									</xsl:if>
									<xsl:if test="oldAccountSubType">
										<oldAccountSubType>
											<xsl:value-of select="oldAccountSubType"/>
										</oldAccountSubType>
									</xsl:if>
									<xsl:if test="accountSubType">
										<accountSubType>
											<xsl:value-of select="accountSubType"/>
										</accountSubType>
									</xsl:if>
									<xsl:if test="IsMultiline">
										<IsMultiline>
											<xsl:value-of select="IsMultiline"/>
										</IsMultiline>
									</xsl:if>
									<xsl:if test="billPaymentStatus">
										<billPaymentStatus>
											<xsl:value-of select="billPaymentStatus"/>
										</billPaymentStatus>
									</xsl:if>
									<xsl:if test="serviceStartDate">
										<serviceStartDate>
											<xsl:value-of select="serviceStartDate"/>
										</serviceStartDate>
									</xsl:if>
									<xsl:if test="contractEndDate">
										<contractEndDate>
											<xsl:value-of select="contractEndDate"/>
										</contractEndDate>
									</xsl:if>
									<xsl:if test="multiLineIndicator">
										<multiLineIndicator>
											<xsl:value-of select="multiLineIndicator"/>
										</multiLineIndicator>
									</xsl:if>
									<xsl:if test="billCyclePeriod">
										<billCyclePeriod>
											<xsl:value-of select="billCyclePeriod"/>
										</billCyclePeriod>
									</xsl:if>
									<xsl:if test="StatusCode">
										<StatusCode>
											<xsl:value-of select="StatusCode"/>
										</StatusCode>
									</xsl:if>
									<xsl:if test="CustomerType">
										<CustomerType>
											<xsl:value-of select="CustomerType"/>
										</CustomerType>
									</xsl:if>
									<xsl:if test="PAHmeiedn">
										<PAHmeiedn>
											<xsl:value-of select="PAHmeiedn"/>
										</PAHmeiedn>
									</xsl:if>
									<xsl:if test="Language">
										<Language>
											<xsl:value-of select="Language"/>
										</Language>
									</xsl:if>
									<xsl:if test="Preferences">
										<Preferences>
											<xsl:value-of select="Preferences"/>
										</Preferences>
									</xsl:if>
									<xsl:if test="ReconciliationDate">
										<ReconciliationDate>
											<xsl:value-of select="ReconciliationDate"/>
										</ReconciliationDate>
									</xsl:if>
									<xsl:for-each select="RoamingPreferences">
										<RoamingPreferences>
											<xsl:if test="RoamingEnabled">
												<RoamingEnabled>
													<xsl:value-of select="RoamingEnabled"/>
												</RoamingEnabled>
											</xsl:if>
											<xsl:if test="LimitType">
												<LimitType>
													<xsl:value-of select="LimitType"/>
												</LimitType>
											</xsl:if>
											<xsl:if test="LimitValue">
												<LimitValue>
													<xsl:value-of select="LimitValue"/>
												</LimitValue>
											</xsl:if>
											<xsl:if test="LimitNotification">
												<LimitNotification>
													<xsl:value-of select="LimitNotification"/>
												</LimitNotification>
											</xsl:if>
										</RoamingPreferences>
									</xsl:for-each>
								</AccountInfo>
							</xsl:for-each>
							<xsl:for-each select="ServiceInfo">
								<ServiceInfo>
									<xsl:if test="VendorID">
										<VendorID>
											<xsl:value-of select="VendorID"/>
										</VendorID>
									</xsl:if>
									<xsl:if test="ServiceLevel">
										<ServiceLevel>
											<xsl:value-of select="ServiceLevel"/>
										</ServiceLevel>
									</xsl:if>
									<xsl:for-each select="Features">
										<Features>
											<xsl:for-each select="Feature">
												<Feature>
													<Name>
														<xsl:value-of select="Name"/>
													</Name>
													<xsl:if test="Messages">
														<Messages>
															<xsl:value-of select="Messages"/>
														</Messages>
													</xsl:if>
													<xsl:if test="ActivityMonitor">
														<ActivityMonitor>
															<xsl:value-of select="ActivityMonitor"/>
														</ActivityMonitor>
													</xsl:if>
													<xsl:if test="StorageMB">
														<StorageMB>
															<xsl:value-of select="StorageMB"/>
														</StorageMB>
													</xsl:if>
													<xsl:if test="ExpirationTime">
														<ExpirationTime>
															<xsl:value-of select="ExpirationTime"/>
														</ExpirationTime>
													</xsl:if>
													<xsl:if test="Effective">
														<Effective>
															<xsl:value-of select="Effective"/>
														</Effective>
													</xsl:if>
													<xsl:for-each select="TimeOfDayBlocking">
														<TimeOfDayBlocking>
															<xsl:if test="Zone">
																<Zone>
																	<xsl:value-of select="Zone"/>
																</Zone>
															</xsl:if>
															<xsl:if test="DaylightSavings">
																<DaylightSavings>
																	<xsl:value-of select="DaylightSavings"/>
																</DaylightSavings>
															</xsl:if>
															<xsl:for-each select="TODRestrictionInfo">
																<TODRestrictionInfo>
																	<xsl:for-each select="day">
																		<day>
																			<xsl:value-of select="."/>
																		</day>
																	</xsl:for-each>
																</TODRestrictionInfo>
															</xsl:for-each>
														</TimeOfDayBlocking>
													</xsl:for-each>
													<xsl:if test="Depleted">
														<Depleted>
															<xsl:value-of select="Depleted"/>
														</Depleted>
													</xsl:if>
													<xsl:if test="Reset">
														<Reset>
															<xsl:value-of select="Reset"/>
														</Reset>
													</xsl:if>
												</Feature>
											</xsl:for-each>
										</Features>
									</xsl:for-each>
									<xsl:for-each select="Counters">
										<Counters>
											<xsl:for-each select="Counter">
												<Counter>
													<CounterId>
														<xsl:value-of select="CounterId"/>
													</CounterId>
													<xsl:if test="CounterOperation">
														<CounterOperation>
															<xsl:value-of select="CounterOperation"/>
														</CounterOperation>
													</xsl:if>
													<xsl:if test="CounterType">
														<CounterType>
															<xsl:value-of select="CounterType"/>
														</CounterType>
													</xsl:if>
													<xsl:if test="CounterEvent">
														<CounterEvent>
															<xsl:value-of select="CounterEvent"/>
														</CounterEvent>
													</xsl:if>
													<xsl:if test="CounterName">
														<CounterName>
															<xsl:value-of select="CounterName"/>
														</CounterName>
													</xsl:if>
													<xsl:if test="CounterValue">
														<CounterValue>
															<xsl:value-of select="CounterValue"/>
														</CounterValue>
													</xsl:if>
													<xsl:if test="CounterCommittedValue">
														<CounterCommittedValue>
															<xsl:value-of select="CounterCommittedValue"/>
														</CounterCommittedValue>
													</xsl:if>
													<xsl:if test="CounterExpiryDate">
														<CounterExpiryDate>
															<xsl:value-of select="CounterExpiryDate"/>
														</CounterExpiryDate>
													</xsl:if>
													<xsl:if test="CounterValidity">
														<CounterValidity>
															<xsl:value-of select="CounterValidity"/>
														</CounterValidity>
													</xsl:if>
													<xsl:if test="CounterRegDate">
														<CounterRegDate>
															<xsl:value-of select="CounterRegDate"/>
														</CounterRegDate>
													</xsl:if>
													<xsl:if test="CounterFirstModDate">
														<CounterFirstModDate>
															<xsl:value-of select="CounterFirstModDate"/>
														</CounterFirstModDate>
													</xsl:if>
													<xsl:if test="CounterLastModDate">
														<CounterLastModDate>
															<xsl:value-of select="CounterLastModDate"/>
														</CounterLastModDate>
													</xsl:if>
													<xsl:if test="CounterRefillStopTime">
														<CounterRefillStopTime>
															<xsl:value-of select="CounterRefillStopTime"/>
														</CounterRefillStopTime>
													</xsl:if>
													<xsl:if test="CounterConsumption">
														<CounterConsumption>
															<xsl:value-of select="CounterConsumption"/>
														</CounterConsumption>
													</xsl:if>
													<xsl:if test="CounterCycle">
														<CounterCycle>
															<xsl:value-of select="CounterCycle"/>
														</CounterCycle>
													</xsl:if>
													<xsl:if test="CounterLowerLimit">
														<CounterLowerLimit>
															<xsl:value-of select="CounterLowerLimit"/>
														</CounterLowerLimit>
													</xsl:if>
													<xsl:if test="CounterUpperLimit">
														<CounterUpperLimit>
															<xsl:value-of select="CounterUpperLimit"/>
														</CounterUpperLimit>
													</xsl:if>
													<xsl:if test="CounterLowerThr1">
														<CounterLowerThr1>
															<xsl:value-of select="CounterLowerThr1"/>
														</CounterLowerThr1>
													</xsl:if>
													<xsl:if test="CounterLowerThr2">
														<CounterLowerThr2>
															<xsl:value-of select="CounterLowerThr2"/>
														</CounterLowerThr2>
													</xsl:if>
													<xsl:if test="CounterUpperThr1">
														<CounterUpperThr1>
															<xsl:value-of select="CounterUpperThr1"/>
														</CounterUpperThr1>
													</xsl:if>
													<xsl:if test="CounterUpperThr2">
														<CounterUpperThr2>
															<xsl:value-of select="CounterUpperThr2"/>
														</CounterUpperThr2>
													</xsl:if>
													<xsl:if test="CounterExpiryThr1">
														<CounterExpiryThr1>
															<xsl:value-of select="CounterExpiryThr1"/>
														</CounterExpiryThr1>
													</xsl:if>
													<xsl:if test="CounterExpiryThr2">
														<CounterExpiryThr2>
															<xsl:value-of select="CounterExpiryThr2"/>
														</CounterExpiryThr2>
													</xsl:if>
													<xsl:if test="CounterActivePeriod">
														<CounterActivePeriod>
															<xsl:value-of select="CounterActivePeriod"/>
														</CounterActivePeriod>
													</xsl:if>
													<xsl:for-each select="CounterHistory">
														<CounterHistory>
															<Date>
																<xsl:value-of select="Date"/>
															</Date>
															<xsl:if test="Value">
																<Value>
																	<xsl:value-of select="Value"/>
																</Value>
															</xsl:if>
														</CounterHistory>
													</xsl:for-each>
													<xsl:for-each select="CounterQuotasRemaining">
														<CounterQuotasRemaining>
															<xsl:for-each select="CounterQuotaRemaining">
																<CounterQuotaRemaining>
																	<xsl:value-of select="."/>
																</CounterQuotaRemaining>
															</xsl:for-each>
														</CounterQuotasRemaining>
													</xsl:for-each>
												</Counter>
											</xsl:for-each>
										</Counters>
									</xsl:for-each>
								</ServiceInfo>
							</xsl:for-each>
							<xsl:copy-of select="ExtraInfo"/>
							<xsl:for-each select="TransactionResults">
								<TransactionResults>
									<xsl:if test="TransactionID">
										<TransactionID>
											<xsl:value-of select="TransactionID"/>
										</TransactionID>
									</xsl:if>
									<ActionSuccessful>
										<xsl:value-of select="ActionSuccessful"/>
									</ActionSuccessful>
									<ResponseMessage>
										<xsl:value-of select="ResponseMessage"/>
									</ResponseMessage>
									<xsl:for-each select="Errors">
										<Errors>
											<xsl:for-each select="Error">
												<Error>
													<ErrorCode>
														<xsl:value-of select="ErrorCode"/>
													</ErrorCode>
													<xsl:if test="ErrorMessage">
														<ErrorMessage>
															<xsl:value-of select="ErrorMessage"/>
														</ErrorMessage>
													</xsl:if>
													<xsl:if test="DebugInfo">
														<DebugInfo>
															<xsl:value-of select="DebugInfo"/>
														</DebugInfo>
													</xsl:if>
												</Error>
											</xsl:for-each>
										</Errors>
									</xsl:for-each>
								</TransactionResults>
							</xsl:for-each>
						</CustomerTransaction>
					</xsl:for-each>
				</CustomerTransactions>
			</xsl:for-each>
			<xsl:if test="$Render-XML/xmlString">
				<data>
					<xsl:value-of select="$Render-XML/xmlString"/>
				</data>
			</xsl:if>
		</root>
	</xsl:template>
</xsl:stylesheet>
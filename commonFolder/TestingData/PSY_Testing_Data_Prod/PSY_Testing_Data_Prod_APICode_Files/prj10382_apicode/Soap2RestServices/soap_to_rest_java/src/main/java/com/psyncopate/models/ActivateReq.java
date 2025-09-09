
package com.psyncopate.models;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>{@code
 * <complexType>
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="customerId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="middleName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="birthDate" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}specialDate" minOccurs="0"/>
 *         <element name="zipCode" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}numericSpecial15" minOccurs="0"/>
 *         <element name="meiedn" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}numeric10"/>
 *         <element name="iesi" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}numeric15"/>
 *         <element name="eimSerial" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}numericSpecial20"/>
 *         <element name="statusCode" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}singleCharType"/>
 *         <choice>
 *           <element name="socCode" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="200" minOccurs="0"/>
 *           <element name="socWithBackDatedFlag" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}socWithBackDatedFlagType" maxOccurs="200" minOccurs="0"/>
 *         </choice>
 *         <element name="custType" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}custTypeType"/>
 *         <element name="converted" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="accountType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="accountSubType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ban" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}numericSpecial10" minOccurs="0"/>
 *         <element name="planIndicator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="billCycleCloseDay" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="unitAllocation" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}unitAllocationDataType" maxOccurs="10" minOccurs="0"/>
 *         <element name="meiednPairs" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}numeric10" minOccurs="0"/>
 *         <element name="pairFlags" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="language" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}languageType" minOccurs="0"/>
 *         <element name="transRef" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}transRefType"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "customerId",
    "firstName",
    "middleName",
    "lastName",
    "birthDate",
    "zipCode",
    "meiedn",
    "iesi",
    "eimSerial",
    "statusCode",
    "socCode",
    "socWithBackDatedFlag",
    "custType",
    "converted",
    "accountType",
    "accountSubType",
    "ban",
    "planIndicator",
    "billCycleCloseDay",
    "unitAllocation",
    "meiednPairs",
    "pairFlags",
    "language",
    "transRef"
})
@XmlRootElement(name = "ActivateReq")
public class ActivateReq {

    protected long customerId;
    protected String firstName;
    protected String middleName;
    protected String lastName;
    protected String birthDate;
    protected String zipCode;
    @XmlElement(required = true)
    protected String meiedn;
    @XmlElement(required = true)
    protected String iesi;
    @XmlElement(required = true)
    protected String eimSerial;
    @XmlElement(required = true)
    protected String statusCode;
    protected List<String> socCode;
    protected List<SocWithBackDatedFlagType> socWithBackDatedFlag;
    @XmlElement(required = true)
    protected BigInteger custType;
    protected String converted;
    protected String accountType;
    protected String accountSubType;
    protected String ban;
    protected String planIndicator;
    protected BigInteger billCycleCloseDay;
    protected List<UnitAllocationDataType> unitAllocation;
    protected String meiednPairs;
    protected BigInteger pairFlags;
    protected String language;
    @XmlElement(required = true)
    protected TransRefType transRef;

    /**
     * Gets the value of the customerId property.
     * 
     */
    public long getCustomerId() {
        return customerId;
    }

    /**
     * Sets the value of the customerId property.
     * 
     */
    public void setCustomerId(long value) {
        this.customerId = value;
    }

    /**
     * Gets the value of the firstName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the value of the firstName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFirstName(String value) {
        this.firstName = value;
    }

    /**
     * Gets the value of the middleName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMiddleName() {
        return middleName;
    }

    /**
     * Sets the value of the middleName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMiddleName(String value) {
        this.middleName = value;
    }

    /**
     * Gets the value of the lastName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the value of the lastName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastName(String value) {
        this.lastName = value;
    }

    /**
     * Gets the value of the birthDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBirthDate() {
        return birthDate;
    }

    /**
     * Sets the value of the birthDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBirthDate(String value) {
        this.birthDate = value;
    }

    /**
     * Gets the value of the zipCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZipCode() {
        return zipCode;
    }

    /**
     * Sets the value of the zipCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZipCode(String value) {
        this.zipCode = value;
    }

    /**
     * Gets the value of the meiedn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMeiedn() {
        return meiedn;
    }

    /**
     * Sets the value of the meiedn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMeiedn(String value) {
        this.meiedn = value;
    }

    /**
     * Gets the value of the iesi property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIesi() {
        return iesi;
    }

    /**
     * Sets the value of the iesi property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIesi(String value) {
        this.iesi = value;
    }

    /**
     * Gets the value of the eimSerial property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEimSerial() {
        return eimSerial;
    }

    /**
     * Sets the value of the eimSerial property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEimSerial(String value) {
        this.eimSerial = value;
    }

    /**
     * Gets the value of the statusCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatusCode() {
        return statusCode;
    }

    /**
     * Sets the value of the statusCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatusCode(String value) {
        this.statusCode = value;
    }

    /**
     * Gets the value of the socCode property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the socCode property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getSocCode().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * </p>
     * 
     * 
     * @return
     *     The value of the socCode property.
     */
    public List<String> getSocCode() {
        if (socCode == null) {
            socCode = new ArrayList<>();
        }
        return this.socCode;
    }

    /**
     * Gets the value of the socWithBackDatedFlag property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the socWithBackDatedFlag property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getSocWithBackDatedFlag().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SocWithBackDatedFlagType }
     * </p>
     * 
     * 
     * @return
     *     The value of the socWithBackDatedFlag property.
     */
    public List<SocWithBackDatedFlagType> getSocWithBackDatedFlag() {
        if (socWithBackDatedFlag == null) {
            socWithBackDatedFlag = new ArrayList<>();
        }
        return this.socWithBackDatedFlag;
    }

    /**
     * Gets the value of the custType property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCustType() {
        return custType;
    }

    /**
     * Sets the value of the custType property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCustType(BigInteger value) {
        this.custType = value;
    }

    /**
     * Gets the value of the converted property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConverted() {
        return converted;
    }

    /**
     * Sets the value of the converted property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConverted(String value) {
        this.converted = value;
    }

    /**
     * Gets the value of the accountType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountType() {
        return accountType;
    }

    /**
     * Sets the value of the accountType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountType(String value) {
        this.accountType = value;
    }

    /**
     * Gets the value of the accountSubType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountSubType() {
        return accountSubType;
    }

    /**
     * Sets the value of the accountSubType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountSubType(String value) {
        this.accountSubType = value;
    }

    /**
     * Gets the value of the ban property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBan() {
        return ban;
    }

    /**
     * Sets the value of the ban property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBan(String value) {
        this.ban = value;
    }

    /**
     * Gets the value of the planIndicator property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlanIndicator() {
        return planIndicator;
    }

    /**
     * Sets the value of the planIndicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlanIndicator(String value) {
        this.planIndicator = value;
    }

    /**
     * Gets the value of the billCycleCloseDay property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getBillCycleCloseDay() {
        return billCycleCloseDay;
    }

    /**
     * Sets the value of the billCycleCloseDay property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setBillCycleCloseDay(BigInteger value) {
        this.billCycleCloseDay = value;
    }

    /**
     * Gets the value of the unitAllocation property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the unitAllocation property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getUnitAllocation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link UnitAllocationDataType }
     * </p>
     * 
     * 
     * @return
     *     The value of the unitAllocation property.
     */
    public List<UnitAllocationDataType> getUnitAllocation() {
        if (unitAllocation == null) {
            unitAllocation = new ArrayList<>();
        }
        return this.unitAllocation;
    }

    /**
     * Gets the value of the meiednPairs property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMeiednPairs() {
        return meiednPairs;
    }

    /**
     * Sets the value of the meiednPairs property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMeiednPairs(String value) {
        this.meiednPairs = value;
    }

    /**
     * Gets the value of the pairFlags property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getPairFlags() {
        return pairFlags;
    }

    /**
     * Sets the value of the pairFlags property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setPairFlags(BigInteger value) {
        this.pairFlags = value;
    }

    /**
     * Gets the value of the language property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLanguage() {
        return language;
    }

    /**
     * Sets the value of the language property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLanguage(String value) {
        this.language = value;
    }

    /**
     * Gets the value of the transRef property.
     * 
     * @return
     *     possible object is
     *     {@link TransRefType }
     *     
     */
    public TransRefType getTransRef() {
        return transRef;
    }

    /**
     * Sets the value of the transRef property.
     * 
     * @param value
     *     allowed object is
     *     {@link TransRefType }
     *     
     */
    public void setTransRef(TransRefType value) {
        this.transRef = value;
    }

}

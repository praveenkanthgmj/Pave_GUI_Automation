
package com.psyncopate.models;

import java.math.BigInteger;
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
 *         <element name="friendlyFirstName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="friendlyMiddleName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="friendlyLastName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="registrationStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="birthDate" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}specialDate" minOccurs="0"/>
 *         <element name="zipCode" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}numericSpecial15" minOccurs="0"/>
 *         <element name="email" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="question" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="answer" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="password" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="custType" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}custTypeType"/>
 *         <element name="multilineCustType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "friendlyFirstName",
    "friendlyMiddleName",
    "friendlyLastName",
    "registrationStatus",
    "birthDate",
    "zipCode",
    "email",
    "question",
    "answer",
    "password",
    "custType",
    "multilineCustType",
    "language",
    "transRef"
})
@XmlRootElement(name = "UpdateCustomerProfileReq")
public class UpdateCustomerProfileReq {

    protected long customerId;
    protected String friendlyFirstName;
    protected String friendlyMiddleName;
    protected String friendlyLastName;
    protected String registrationStatus;
    protected String birthDate;
    protected String zipCode;
    protected String email;
    protected String question;
    protected String answer;
    protected String password;
    @XmlElement(required = true)
    protected BigInteger custType;
    protected String multilineCustType;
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
     * Gets the value of the friendlyFirstName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFriendlyFirstName() {
        return friendlyFirstName;
    }

    /**
     * Sets the value of the friendlyFirstName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFriendlyFirstName(String value) {
        this.friendlyFirstName = value;
    }

    /**
     * Gets the value of the friendlyMiddleName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFriendlyMiddleName() {
        return friendlyMiddleName;
    }

    /**
     * Sets the value of the friendlyMiddleName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFriendlyMiddleName(String value) {
        this.friendlyMiddleName = value;
    }

    /**
     * Gets the value of the friendlyLastName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFriendlyLastName() {
        return friendlyLastName;
    }

    /**
     * Sets the value of the friendlyLastName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFriendlyLastName(String value) {
        this.friendlyLastName = value;
    }

    /**
     * Gets the value of the registrationStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRegistrationStatus() {
        return registrationStatus;
    }

    /**
     * Sets the value of the registrationStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRegistrationStatus(String value) {
        this.registrationStatus = value;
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
     * Gets the value of the email property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the value of the email property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEmail(String value) {
        this.email = value;
    }

    /**
     * Gets the value of the question property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Sets the value of the question property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQuestion(String value) {
        this.question = value;
    }

    /**
     * Gets the value of the answer property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * Sets the value of the answer property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAnswer(String value) {
        this.answer = value;
    }

    /**
     * Gets the value of the password property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the value of the password property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPassword(String value) {
        this.password = value;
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
     * Gets the value of the multilineCustType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMultilineCustType() {
        return multilineCustType;
    }

    /**
     * Sets the value of the multilineCustType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMultilineCustType(String value) {
        this.multilineCustType = value;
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

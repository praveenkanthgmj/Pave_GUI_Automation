
package com.psyncopate.models;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for socWithBackDatedFlagType complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>{@code
 * <complexType name="socWithBackDatedFlagType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="socCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="isBackDatedFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="expirationTime" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}specialDateTime" minOccurs="0"/>
 *         <element name="resetFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="adjustValue" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="adjustValueExpirationTime" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}specialDateTime" minOccurs="0"/>
 *         <element name="device" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="5" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "socWithBackDatedFlagType", propOrder = {
    "socCode",
    "isBackDatedFlag",
    "expirationTime",
    "resetFlag",
    "adjustValue",
    "adjustValueExpirationTime",
    "device"
})
public class SocWithBackDatedFlagType {

    @XmlElement(required = true)
    protected String socCode;
    protected Boolean isBackDatedFlag;
    protected String expirationTime;
    protected Boolean resetFlag;
    protected Integer adjustValue;
    protected String adjustValueExpirationTime;
    protected List<String> device;

    /**
     * Gets the value of the socCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSocCode() {
        return socCode;
    }

    /**
     * Sets the value of the socCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSocCode(String value) {
        this.socCode = value;
    }

    /**
     * Gets the value of the isBackDatedFlag property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIsBackDatedFlag() {
        return isBackDatedFlag;
    }

    /**
     * Sets the value of the isBackDatedFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIsBackDatedFlag(Boolean value) {
        this.isBackDatedFlag = value;
    }

    /**
     * Gets the value of the expirationTime property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExpirationTime() {
        return expirationTime;
    }

    /**
     * Sets the value of the expirationTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExpirationTime(String value) {
        this.expirationTime = value;
    }

    /**
     * Gets the value of the resetFlag property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isResetFlag() {
        return resetFlag;
    }

    /**
     * Sets the value of the resetFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setResetFlag(Boolean value) {
        this.resetFlag = value;
    }

    /**
     * Gets the value of the adjustValue property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getAdjustValue() {
        return adjustValue;
    }

    /**
     * Sets the value of the adjustValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setAdjustValue(Integer value) {
        this.adjustValue = value;
    }

    /**
     * Gets the value of the adjustValueExpirationTime property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdjustValueExpirationTime() {
        return adjustValueExpirationTime;
    }

    /**
     * Sets the value of the adjustValueExpirationTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdjustValueExpirationTime(String value) {
        this.adjustValueExpirationTime = value;
    }

    /**
     * Gets the value of the device property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the device property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getDevice().add(newItem);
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
     *     The value of the device property.
     */
    public List<String> getDevice() {
        if (device == null) {
            device = new ArrayList<>();
        }
        return this.device;
    }

}

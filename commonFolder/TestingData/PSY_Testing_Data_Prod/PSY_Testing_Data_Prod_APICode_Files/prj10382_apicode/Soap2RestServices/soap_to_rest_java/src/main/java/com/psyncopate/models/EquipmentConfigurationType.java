
package com.psyncopate.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for equipmentConfigurationType complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>{@code
 * <complexType name="equipmentConfigurationType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="accessMode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="isBlacklisted" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         <element name="status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="radioType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "equipmentConfigurationType", propOrder = {
    "accessMode",
    "isBlacklisted",
    "status",
    "radioType"
})
public class EquipmentConfigurationType {

    @XmlElement(required = true)
    protected String accessMode;
    @XmlElement(defaultValue = "false")
    protected boolean isBlacklisted;
    @XmlElement(required = true)
    protected String status;
    protected String radioType;

    /**
     * Gets the value of the accessMode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccessMode() {
        return accessMode;
    }

    /**
     * Sets the value of the accessMode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccessMode(String value) {
        this.accessMode = value;
    }

    /**
     * Gets the value of the isBlacklisted property.
     * 
     */
    public boolean isIsBlacklisted() {
        return isBlacklisted;
    }

    /**
     * Sets the value of the isBlacklisted property.
     * 
     */
    public void setIsBlacklisted(boolean value) {
        this.isBlacklisted = value;
    }

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Gets the value of the radioType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRadioType() {
        return radioType;
    }

    /**
     * Sets the value of the radioType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRadioType(String value) {
        this.radioType = value;
    }

}

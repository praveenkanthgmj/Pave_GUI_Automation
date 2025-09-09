
package com.psyncopate.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for equipmentType complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>{@code
 * <complexType name="equipmentType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="oui" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="serialNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="csgId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="sku" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="imei" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="configuration" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}equipmentConfigurationType"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "equipmentType", propOrder = {
    "oui",
    "serialNumber",
    "csgId",
    "sku",
    "imei",
    "configuration"
})
public class EquipmentType {

    @XmlElement(required = true)
    protected String oui;
    @XmlElement(required = true)
    protected String serialNumber;
    protected String csgId;
    protected String sku;
    protected String imei;
    @XmlElement(required = true)
    protected EquipmentConfigurationType configuration;

    /**
     * Gets the value of the oui property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOui() {
        return oui;
    }

    /**
     * Sets the value of the oui property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOui(String value) {
        this.oui = value;
    }

    /**
     * Gets the value of the serialNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSerialNumber() {
        return serialNumber;
    }

    /**
     * Sets the value of the serialNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSerialNumber(String value) {
        this.serialNumber = value;
    }

    /**
     * Gets the value of the csgId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsgId() {
        return csgId;
    }

    /**
     * Sets the value of the csgId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsgId(String value) {
        this.csgId = value;
    }

    /**
     * Gets the value of the sku property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSku() {
        return sku;
    }

    /**
     * Sets the value of the sku property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSku(String value) {
        this.sku = value;
    }

    /**
     * Gets the value of the imei property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getImei() {
        return imei;
    }

    /**
     * Sets the value of the imei property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setImei(String value) {
        this.imei = value;
    }

    /**
     * Gets the value of the configuration property.
     * 
     * @return
     *     possible object is
     *     {@link EquipmentConfigurationType }
     *     
     */
    public EquipmentConfigurationType getConfiguration() {
        return configuration;
    }

    /**
     * Sets the value of the configuration property.
     * 
     * @param value
     *     allowed object is
     *     {@link EquipmentConfigurationType }
     *     
     */
    public void setConfiguration(EquipmentConfigurationType value) {
        this.configuration = value;
    }

}

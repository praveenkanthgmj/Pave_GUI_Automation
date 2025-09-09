
package com.psyncopate.models;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for equipmentWithAddressType complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>{@code
 * <complexType name="equipmentWithAddressType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="oui" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="serialNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="csgId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="sku" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="imei" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="configuration" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}equipmentConfigurationType"/>
 *         <element name="address" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}addressType" maxOccurs="5" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "equipmentWithAddressType", propOrder = {
    "oui",
    "serialNumber",
    "csgId",
    "sku",
    "imei",
    "configuration",
    "address"
})
public class EquipmentWithAddressType {

    @XmlElement(required = true)
    protected String oui;
    @XmlElement(required = true)
    protected String serialNumber;
    protected String csgId;
    protected String sku;
    protected String imei;
    @XmlElement(required = true)
    protected EquipmentConfigurationType configuration;
    protected List<AddressType> address;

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

    /**
     * Gets the value of the address property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the address property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getAddress().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AddressType }
     * </p>
     * 
     * 
     * @return
     *     The value of the address property.
     */
    public List<AddressType> getAddress() {
        if (address == null) {
            address = new ArrayList<>();
        }
        return this.address;
    }

}


package com.psyncopate.models;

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
 *         <element name="msisdn" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}numeric10"/>
 *         <element name="iesi" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}numeric15"/>
 *         <element name="customerId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         <choice>
 *           <sequence>
 *             <element name="oui" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *             <element name="serialNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *           </sequence>
 *           <element name="csgId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         </choice>
 *         <element name="address" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}addressType"/>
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
    "msisdn",
    "iesi",
    "customerId",
    "oui",
    "serialNumber",
    "csgId",
    "address",
    "transRef"
})
@XmlRootElement(name = "UpdateSmallCellAddressReq")
public class UpdateSmallCellAddressReq {

    @XmlElement(required = true)
    protected String msisdn;
    @XmlElement(required = true)
    protected String iesi;
    protected Long customerId;
    protected String oui;
    protected String serialNumber;
    protected String csgId;
    @XmlElement(required = true)
    protected AddressType address;
    @XmlElement(required = true)
    protected TransRefType transRef;

    /**
     * Gets the value of the msisdn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMsisdn() {
        return msisdn;
    }

    /**
     * Sets the value of the msisdn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMsisdn(String value) {
        this.msisdn = value;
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
     * Gets the value of the customerId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCustomerId() {
        return customerId;
    }

    /**
     * Sets the value of the customerId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCustomerId(Long value) {
        this.customerId = value;
    }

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
     * Gets the value of the address property.
     * 
     * @return
     *     possible object is
     *     {@link AddressType }
     *     
     */
    public AddressType getAddress() {
        return address;
    }

    /**
     * Sets the value of the address property.
     * 
     * @param value
     *     allowed object is
     *     {@link AddressType }
     *     
     */
    public void setAddress(AddressType value) {
        this.address = value;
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

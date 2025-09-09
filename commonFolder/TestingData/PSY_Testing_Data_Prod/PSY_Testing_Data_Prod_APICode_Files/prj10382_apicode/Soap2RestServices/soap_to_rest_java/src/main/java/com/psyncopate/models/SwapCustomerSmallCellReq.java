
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
 *             <element name="oldOui" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *             <element name="oldSerialNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *           </sequence>
 *           <element name="oldCsgId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         </choice>
 *         <element name="equipment" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}equipmentType"/>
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
    "oldOui",
    "oldSerialNumber",
    "oldCsgId",
    "equipment",
    "transRef"
})
@XmlRootElement(name = "SwapCustomerSmallCellReq")
public class SwapCustomerSmallCellReq {

    @XmlElement(required = true)
    protected String msisdn;
    @XmlElement(required = true)
    protected String iesi;
    protected Long customerId;
    protected String oldOui;
    protected String oldSerialNumber;
    protected String oldCsgId;
    @XmlElement(required = true)
    protected EquipmentType equipment;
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
     * Gets the value of the oldOui property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOldOui() {
        return oldOui;
    }

    /**
     * Sets the value of the oldOui property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOldOui(String value) {
        this.oldOui = value;
    }

    /**
     * Gets the value of the oldSerialNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOldSerialNumber() {
        return oldSerialNumber;
    }

    /**
     * Sets the value of the oldSerialNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOldSerialNumber(String value) {
        this.oldSerialNumber = value;
    }

    /**
     * Gets the value of the oldCsgId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOldCsgId() {
        return oldCsgId;
    }

    /**
     * Sets the value of the oldCsgId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOldCsgId(String value) {
        this.oldCsgId = value;
    }

    /**
     * Gets the value of the equipment property.
     * 
     * @return
     *     possible object is
     *     {@link EquipmentType }
     *     
     */
    public EquipmentType getEquipment() {
        return equipment;
    }

    /**
     * Sets the value of the equipment property.
     * 
     * @param value
     *     allowed object is
     *     {@link EquipmentType }
     *     
     */
    public void setEquipment(EquipmentType value) {
        this.equipment = value;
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

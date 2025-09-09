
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
 *         <element name="ownerIesi" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ownerMeiedn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <sequence>
 *           <element name="equipment" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}equipmentWithAddressType" maxOccurs="50" minOccurs="0"/>
 *         </sequence>
 *         <element name="resultCode" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
    "ownerIesi",
    "ownerMeiedn",
    "equipment",
    "resultCode",
    "transRef"
})
@XmlRootElement(name = "GetSmallCellRes")
public class GetSmallCellRes {

    protected String ownerIesi;
    protected String ownerMeiedn;
    protected List<EquipmentWithAddressType> equipment;
    @XmlElement(required = true)
    protected BigInteger resultCode;
    @XmlElement(required = true)
    protected TransRefType transRef;

    /**
     * Gets the value of the ownerIesi property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOwnerIesi() {
        return ownerIesi;
    }

    /**
     * Sets the value of the ownerIesi property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOwnerIesi(String value) {
        this.ownerIesi = value;
    }

    /**
     * Gets the value of the ownerMeiedn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOwnerMeiedn() {
        return ownerMeiedn;
    }

    /**
     * Sets the value of the ownerMeiedn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOwnerMeiedn(String value) {
        this.ownerMeiedn = value;
    }

    /**
     * Gets the value of the equipment property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the equipment property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getEquipment().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link EquipmentWithAddressType }
     * </p>
     * 
     * 
     * @return
     *     The value of the equipment property.
     */
    public List<EquipmentWithAddressType> getEquipment() {
        if (equipment == null) {
            equipment = new ArrayList<>();
        }
        return this.equipment;
    }

    /**
     * Gets the value of the resultCode property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getResultCode() {
        return resultCode;
    }

    /**
     * Sets the value of the resultCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setResultCode(BigInteger value) {
        this.resultCode = value;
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

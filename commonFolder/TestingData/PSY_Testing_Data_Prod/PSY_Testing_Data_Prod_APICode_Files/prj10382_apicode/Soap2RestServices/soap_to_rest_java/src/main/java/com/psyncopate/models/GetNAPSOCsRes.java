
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
 *         <element name="resultCode" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         <element name="socData" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}socDataType" maxOccurs="unbounded"/>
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
    "resultCode",
    "socData",
    "transRef"
})
@XmlRootElement(name = "GetNAPSOCsRes")
public class GetNAPSOCsRes {

    @XmlElement(required = true)
    protected BigInteger resultCode;
    @XmlElement(required = true)
    protected List<SocDataType> socData;
    @XmlElement(required = true)
    protected TransRefType transRef;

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
     * Gets the value of the socData property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the socData property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getSocData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SocDataType }
     * </p>
     * 
     * 
     * @return
     *     The value of the socData property.
     */
    public List<SocDataType> getSocData() {
        if (socData == null) {
            socData = new ArrayList<>();
        }
        return this.socData;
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

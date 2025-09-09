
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
 *         <element name="customerProfile" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}custProfileType"/>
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
    "customerProfile",
    "resultCode",
    "transRef"
})
@XmlRootElement(name = "GetCustomerForMeiednRes")
public class GetCustomerForMeiednRes {

    @XmlElement(required = true)
    protected CustProfileType customerProfile;
    @XmlElement(required = true)
    protected BigInteger resultCode;
    @XmlElement(required = true)
    protected TransRefType transRef;

    /**
     * Gets the value of the customerProfile property.
     * 
     * @return
     *     possible object is
     *     {@link CustProfileType }
     *     
     */
    public CustProfileType getCustomerProfile() {
        return customerProfile;
    }

    /**
     * Sets the value of the customerProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link CustProfileType }
     *     
     */
    public void setCustomerProfile(CustProfileType value) {
        this.customerProfile = value;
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

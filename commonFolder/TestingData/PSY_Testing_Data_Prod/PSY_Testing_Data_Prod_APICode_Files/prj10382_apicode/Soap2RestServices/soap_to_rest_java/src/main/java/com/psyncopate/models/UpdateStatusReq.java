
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
 *         <element name="statusCode" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}singleCharType"/>
 *         <element name="custType" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}custTypeType"/>
 *         <element name="subStatusReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "statusCode",
    "custType",
    "subStatusReasonCode",
    "transRef"
})
@XmlRootElement(name = "UpdateStatusReq")
public class UpdateStatusReq {

    protected long customerId;
    @XmlElement(required = true)
    protected String statusCode;
    @XmlElement(required = true)
    protected BigInteger custType;
    protected String subStatusReasonCode;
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
     * Gets the value of the statusCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatusCode() {
        return statusCode;
    }

    /**
     * Sets the value of the statusCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatusCode(String value) {
        this.statusCode = value;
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
     * Gets the value of the subStatusReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubStatusReasonCode() {
        return subStatusReasonCode;
    }

    /**
     * Sets the value of the subStatusReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubStatusReasonCode(String value) {
        this.subStatusReasonCode = value;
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

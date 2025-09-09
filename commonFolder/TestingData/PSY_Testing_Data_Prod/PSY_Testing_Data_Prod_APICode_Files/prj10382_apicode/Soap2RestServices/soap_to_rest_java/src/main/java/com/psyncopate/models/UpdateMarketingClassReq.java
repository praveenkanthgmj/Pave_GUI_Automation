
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
 *         <element name="meiedn" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="marketingClass" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
    "meiedn",
    "marketingClass",
    "transRef"
})
@XmlRootElement(name = "UpdateMarketingClassReq")
public class UpdateMarketingClassReq {

    @XmlElement(required = true)
    protected String meiedn;
    protected BigInteger marketingClass;
    @XmlElement(required = true)
    protected TransRefType transRef;

    /**
     * Gets the value of the meiedn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMeiedn() {
        return meiedn;
    }

    /**
     * Sets the value of the meiedn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMeiedn(String value) {
        this.meiedn = value;
    }

    /**
     * Gets the value of the marketingClass property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getMarketingClass() {
        return marketingClass;
    }

    /**
     * Sets the value of the marketingClass property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setMarketingClass(BigInteger value) {
        this.marketingClass = value;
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

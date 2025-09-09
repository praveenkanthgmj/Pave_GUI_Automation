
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
 *         <element name="customerId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <choice>
 *           <element name="socCode" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="200"/>
 *           <element name="socWithBackDatedFlag" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}socWithBackDatedFlagType" maxOccurs="200"/>
 *         </choice>
 *         <element name="custType" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}custTypeType"/>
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
    "socCode",
    "socWithBackDatedFlag",
    "custType",
    "transRef"
})
@XmlRootElement(name = "DeleteMultipleSOCfromCustomerReq")
public class DeleteMultipleSOCfromCustomerReq {

    protected long customerId;
    protected List<String> socCode;
    protected List<SocWithBackDatedFlagType> socWithBackDatedFlag;
    @XmlElement(required = true)
    protected BigInteger custType;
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
     * Gets the value of the socCode property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the socCode property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getSocCode().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * </p>
     * 
     * 
     * @return
     *     The value of the socCode property.
     */
    public List<String> getSocCode() {
        if (socCode == null) {
            socCode = new ArrayList<>();
        }
        return this.socCode;
    }

    /**
     * Gets the value of the socWithBackDatedFlag property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the socWithBackDatedFlag property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getSocWithBackDatedFlag().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SocWithBackDatedFlagType }
     * </p>
     * 
     * 
     * @return
     *     The value of the socWithBackDatedFlag property.
     */
    public List<SocWithBackDatedFlagType> getSocWithBackDatedFlag() {
        if (socWithBackDatedFlag == null) {
            socWithBackDatedFlag = new ArrayList<>();
        }
        return this.socWithBackDatedFlag;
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

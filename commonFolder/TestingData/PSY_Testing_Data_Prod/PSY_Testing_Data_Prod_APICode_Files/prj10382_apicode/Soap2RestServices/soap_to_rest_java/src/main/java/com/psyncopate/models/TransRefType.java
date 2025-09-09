
package com.psyncopate.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for transRefType complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>{@code
 * <complexType name="transRefType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="clientName" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}string1to30"/>
 *         <element name="clientRequestId" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}string1to50"/>
 *         <element name="serverName" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}string1to30" minOccurs="0"/>
 *         <element name="serverResponseId" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}string1to50" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "transRefType", propOrder = {
    "clientName",
    "clientRequestId",
    "serverName",
    "serverResponseId"
})
public class TransRefType {

    @XmlElement(required = true)
    protected String clientName;
    @XmlElement(required = true)
    protected String clientRequestId;
    protected String serverName;
    protected String serverResponseId;

    /**
     * Gets the value of the clientName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClientName() {
        return clientName;
    }

    /**
     * Sets the value of the clientName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClientName(String value) {
        this.clientName = value;
    }

    /**
     * Gets the value of the clientRequestId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClientRequestId() {
        return clientRequestId;
    }

    /**
     * Sets the value of the clientRequestId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClientRequestId(String value) {
        this.clientRequestId = value;
    }

    /**
     * Gets the value of the serverName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServerName() {
        return serverName;
    }

    /**
     * Sets the value of the serverName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServerName(String value) {
        this.serverName = value;
    }

    /**
     * Gets the value of the serverResponseId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServerResponseId() {
        return serverResponseId;
    }

    /**
     * Sets the value of the serverResponseId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServerResponseId(String value) {
        this.serverResponseId = value;
    }

}

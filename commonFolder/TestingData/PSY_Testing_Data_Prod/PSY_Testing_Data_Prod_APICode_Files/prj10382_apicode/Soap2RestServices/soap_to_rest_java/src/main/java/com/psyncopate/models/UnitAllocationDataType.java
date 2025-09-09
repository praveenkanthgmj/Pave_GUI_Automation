
package com.psyncopate.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for unitAllocationDataType complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>{@code
 * <complexType name="unitAllocationDataType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="unitAllocationType" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="unitAllocationValue" type="{http://www.apertio.com/webservice/PHSUsNapSoap/v1}numericSpecial10"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "unitAllocationDataType", propOrder = {
    "unitAllocationType",
    "unitAllocationValue"
})
public class UnitAllocationDataType {

    protected int unitAllocationType;
    @XmlElement(required = true)
    protected String unitAllocationValue;

    /**
     * Gets the value of the unitAllocationType property.
     * 
     */
    public int getUnitAllocationType() {
        return unitAllocationType;
    }

    /**
     * Sets the value of the unitAllocationType property.
     * 
     */
    public void setUnitAllocationType(int value) {
        this.unitAllocationType = value;
    }

    /**
     * Gets the value of the unitAllocationValue property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUnitAllocationValue() {
        return unitAllocationValue;
    }

    /**
     * Sets the value of the unitAllocationValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUnitAllocationValue(String value) {
        this.unitAllocationValue = value;
    }

}

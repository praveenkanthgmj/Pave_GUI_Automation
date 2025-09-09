package com.psyncopate;

import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.apache.cxf.spring.boot.autoconfigure.CxfAutoConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;
import jakarta.xml.ws.Endpoint;
import com.psyncopate.PHSUsNapSoapServicePortType;
import com.psyncopate.PHSUsNapSoapServicePortTypeImpl;

@SpringBootApplication(scanBasePackages = "com.psyncopate")
@Import({CxfAutoConfiguration.class})
public class PHSUsNapSoapServiceApplication {

    @Autowired
    private PHSUsNapSoapServicePortTypeImpl serviceImpl;

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setPackagesToScan("com.psyncopate");
        return marshaller;
    }

    @Bean
    public WebServiceTemplate webServiceTemplate(Jaxb2Marshaller marshaller) {
        WebServiceTemplate template = new WebServiceTemplate();
        template.setMarshaller(marshaller);
        template.setUnmarshaller(marshaller);
        return template;
    }

    @Bean
    public Endpoint endpoint(Bus bus) {
        EndpointImpl endpoint = new EndpointImpl(bus, serviceImpl);
        endpoint.publish("/PHSUsNapSoapService");
        return endpoint;
    }

    public static void main(String[] args) {
        SpringApplication.run(PHSUsNapSoapServiceApplication.class, args);
    }
}
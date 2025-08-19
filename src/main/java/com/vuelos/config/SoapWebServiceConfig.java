package com.vuelos.config;

import com.vuelos.soap.FlightHistorySoapService;
import com.vuelos.soap.FlightSoapService;
import com.vuelos.soap.PassengerSoapService;
import com.vuelos.soap.PilotSoapService;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SoapWebServiceConfig {

    @Bean
    public Endpoint flightEndpoint(Bus bus, FlightSoapService flightSoapService) {
        EndpointImpl endpoint = new EndpointImpl(bus, flightSoapService);
        endpoint.publish("/flightws");
        return endpoint;
    }

    @Bean
    public Endpoint passengerEndpoint(Bus bus, PassengerSoapService passengerSoapService) {
        EndpointImpl endpoint = new EndpointImpl(bus, passengerSoapService);
        endpoint.publish("/passengerws");
        return endpoint;
    }

    @Bean
    public Endpoint pilotEndpoint(Bus bus, PilotSoapService pilotSoapService) {
        EndpointImpl endpoint = new EndpointImpl(bus, pilotSoapService);
        endpoint.publish("/pilotws");
        return endpoint;
    }

    @Bean
    public Endpoint historyEndpoint(Bus bus, FlightHistorySoapService flightHistorySoapService) {
        EndpointImpl endpoint = new EndpointImpl(bus, flightHistorySoapService);
        endpoint.publish("/historyws");
        return endpoint;
    }
}
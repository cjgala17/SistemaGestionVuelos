package com.vuelos.soap;

import com.vuelos.entity.Pilot;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

@WebService
public interface PilotSoapService {

    @WebMethod
    List<Pilot> getAllPilots();

    @WebMethod
    Pilot getPilotById(@WebParam(name = "id") int id);

    @WebMethod
    String createPilot(@WebParam(name = "pilot") Pilot pilot);
}

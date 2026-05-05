package ni.edu.uam.ejemplo_api.controllers;

import ni.edu.uam.ejemplo_api.models.Persona;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    /*Decir si es mayor o menor de edad */
    @PostMapping
    public Map<String, String> validacionEdad(@RequestBody Persona persona){
        Map<String, String> respuesta  = new HashMap<>();
        respuesta.put("nombre", persona.getNombre());

        if(persona.getEdad() >=18){
            respuesta.put("mensaje", "Es mayor de edad");
        }else{
            respuesta.put("mensaje", "Es menor de edad");
        }

        return respuesta;
    }

}

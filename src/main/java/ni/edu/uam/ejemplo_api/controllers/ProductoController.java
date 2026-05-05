package ni.edu.uam.ejemplo_api.controllers;

import ni.edu.uam.ejemplo_api.models.Producto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    /*Precio por descuento*/
    @PostMapping
    public Map<String, String> calculoDescuento(@RequestBody Producto producto){

        Map<String, String> respuesta  = new HashMap<>();
        respuesta.put("nombre", producto.getNombre());

        if(producto.getDescuento() == 0){
            respuesta.put("mensaje", Float.toString(producto.getPrecio()));
        }else{
            float precio = producto.getPrecio() - (producto.getPrecio()*(producto.getDescuento()/100));
            respuesta.put("mensaje", Float.toString(precio));
        }
        return respuesta;
    }
}

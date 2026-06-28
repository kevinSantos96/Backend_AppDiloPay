package com.dilopay.Backend.controller;

import com.dilopay.Backend.dto.ApiResponse;
import com.dilopay.Backend.dto.VersionResponse;
import com.dilopay.Backend.model.Ordenes;
import com.dilopay.Backend.repo.OrdenRepo;
import com.dilopay.Backend.util.VersionUtil;
import org.aspectj.weaver.ast.Or;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;


@RestController
public class OrdenController {

    @Autowired
    private OrdenRepo ordenRepo;

    @GetMapping("/api/v1/ordenes")
    //Obtener las Ordenes
    public ResponseEntity<ApiResponse <List<Ordenes>>> obtenerTodasOrdnes(){
        try {
            List<Ordenes> ordenesList = new ArrayList<>();
            ordenRepo.findAll().forEach(ordenesList::add);

            if(ordenesList.isEmpty()){
                ApiResponse<List<Ordenes>> response = new ApiResponse<>(
                        ordenesList,
                        "No se obtuvieron resultados",
                        HttpStatus.NO_CONTENT.value()
                );
                return  new ResponseEntity<>(response,HttpStatus.OK);
            }
            ApiResponse<List<Ordenes>> response = new ApiResponse<>(
                    ordenesList,
                    "Ordenes recuperadas con exito.",
                    HttpStatus.OK.value()
            );
            return  new ResponseEntity<>(response,HttpStatus.OK);
        }catch (Exception ex){
            ApiResponse<List<Ordenes>> response = new ApiResponse<>(
                    null,
                    "No se pudo comunicar con el api ",
                    HttpStatus.INTERNAL_SERVER_ERROR.value()
            );
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/api/v1/ordenes/{referencia}")
    //Obtener Orden por la referencia
    public ResponseEntity<ApiResponse <Ordenes>> obtenerOrdenPorReferencia(@PathVariable Integer referencia){
        try {
          Optional<Ordenes> ordenData= ordenRepo.findById(referencia);
          if(ordenData.isPresent()){
              ApiResponse<Ordenes> response = new ApiResponse<>(
                      ordenData.get(),
                      "Ordenes recuperadas con exito.",
                      HttpStatus.OK.value()
              );
              return new ResponseEntity<>(response,HttpStatus.OK);
          }
            ApiResponse<Ordenes> response = new ApiResponse<>(
                    null,
                    "Ordenes recuperadas con exito.",
                    HttpStatus.NOT_FOUND.value()
            );
            return  new ResponseEntity<>(response,HttpStatus.OK);
        }catch (Exception ex){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/api/v1/nuevaOrden")
    //Crear una nueva Orden
    public ResponseEntity<ApiResponse<Ordenes>> agregarNuevaOrden(@RequestBody Ordenes orden){
        try {
           Ordenes ordenObj= ordenRepo.save(orden);
            ApiResponse<Ordenes> response = new ApiResponse<>(
                    null,
                    "Orden creada con exito.",
                    HttpStatus.OK.value()
            );
           return new ResponseEntity<>(response,HttpStatus.OK);
        }catch (Exception ex){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/api/v1/actualizarOrden/{referenciaId}")
    //Actualizar estado de nueva Orden por referencia
    public ResponseEntity<ApiResponse<?>> actualizarEstadoOrden(@PathVariable Integer referenciaId,@RequestBody Ordenes newOrdenData){
        try{
            Optional<Ordenes> ordenData= ordenRepo.findById(referenciaId);

            if(ordenData.isPresent()){
               Ordenes actualizarOrdenData= ordenData.get();

               //Estado actual de la solicitud
                String estadoActual = actualizarOrdenData.getEstado();
                String nuevoEstado = newOrdenData.getEstado();

                if ("REVERSADA".equalsIgnoreCase(nuevoEstado) && !"PAGADA".equalsIgnoreCase(estadoActual)){
                    ApiResponse<Void> response = new ApiResponse<>(
                            null,
                            "No se puede reversar una orden que no esté PAGADA. Estado actual: " + estadoActual,
                            HttpStatus.BAD_REQUEST.value()
                            );
                    return  new ResponseEntity<>(response,HttpStatus.OK);
                }


               actualizarOrdenData.setEstado(newOrdenData.getEstado());


               Ordenes ordenObj =  ordenRepo.save(actualizarOrdenData);
               ApiResponse<Ordenes> response = new ApiResponse<>(
                       ordenObj,
                       "Orden actualizada con exito",
                       HttpStatus.OK.value()
               );
               return new ResponseEntity<>(response,HttpStatus.OK);
            }
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }catch (Exception ex){
            ApiResponse<Void> response = new ApiResponse<>(
                    null,
                    "No se pudo comunicar con el api ",
                    HttpStatus.INTERNAL_SERVER_ERROR.value()
            );
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //version minima requerida
    @PostMapping("/api/v1/app_config")
    public ResponseEntity<ApiResponse<Map<String,Object>>> obtenerVersionMinima(@RequestBody Map<String,String> body){
        try {
            String versionCliente = body.get("version");
            String versionMinima = "1.1.0";
            boolean cumpleVersion = VersionUtil.compararVersiones(versionCliente,versionMinima);
            if(!cumpleVersion){
                ApiResponse<Map<String, Object>> response = new ApiResponse<>(
                        null,
                        "No cumples con la version minima requrida",
                        HttpStatus.BAD_REQUEST.value()
                );
                        return new ResponseEntity<>(response,HttpStatus.OK);
            }
            ApiResponse<Map<String, Object>> response = new ApiResponse<>(
                    null,
                    "cumples con la version minima requrida",
                    HttpStatus.OK.value()
            );
            return new ResponseEntity<>(response,HttpStatus.OK);
        }catch (Exception ex){
            ApiResponse<Map<String, Object>> response = new ApiResponse<>(
                    null,
                    "Error: "+ ex.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR.value()
            );
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}


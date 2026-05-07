package com.primerproyectospring.primerproyectospring.controllers;

import com.primerproyectospring.primerproyectospring.entities.Localidad;
import com.primerproyectospring.primerproyectospring.services.LocalidadServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/localidades")
public class LocalidadController extends BaseControllerImpl<Localidad, LocalidadServiceImpl>{
}

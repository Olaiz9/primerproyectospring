package com.primerproyectospring.primerproyectospring.services;

import com.primerproyectospring.primerproyectospring.entities.Localidad;
import com.primerproyectospring.primerproyectospring.repositories.BaseRepository;
import org.springframework.stereotype.Service;

@Service
public class LocalidadServiceImpl extends BaseServiceImpl<Localidad, Long> implements LocalidadService{
    public LocalidadServiceImpl(BaseRepository<Localidad, Long> baseRepository) {
        super(baseRepository);
    }
}

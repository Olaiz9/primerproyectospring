package com.primerproyectospring.primerproyectospring.services;

import com.primerproyectospring.primerproyectospring.entities.Autor;
import com.primerproyectospring.primerproyectospring.repositories.AutorRepository;
import com.primerproyectospring.primerproyectospring.repositories.BaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AutorServiceImpl extends BaseServiceImpl<Autor, Long> implements AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public AutorServiceImpl(BaseRepository<Autor, Long> baseRepository) {
        super(baseRepository);
    }
}

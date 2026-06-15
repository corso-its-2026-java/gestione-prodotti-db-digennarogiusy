package com.example.gestioneprodottidb.service;

import com.example.gestioneprodottidb.entity.Prodotto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ProdottoService {
    List<Prodotto> getAll();
    Optional<Prodotto> findById(Long id);
    String  removeById(Long id);

    String create(Prodotto prodotti);



}

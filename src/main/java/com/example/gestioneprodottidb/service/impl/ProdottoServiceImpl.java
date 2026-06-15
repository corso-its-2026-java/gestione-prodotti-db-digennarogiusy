package com.example.gestioneprodottidb.service.impl;

import com.example.gestioneprodottidb.entity.Prodotto;
import com.example.gestioneprodottidb.service.ProdottoRepository;
import com.example.gestioneprodottidb.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdottoServiceImpl implements ProdottoService {

    @Autowired
    private ProdottoRepository prodottoRepository;


    @Override
    public List<Prodotto> getAll() {
        return prodottoRepository.findAll();
    }

    @Override
    public Optional<Prodotto> findById(Long id) {
        return prodottoRepository.findById(id);
    }

    @Override
    public String removeById(Long id) {
         prodottoRepository.deleteById(id);
         return "Eliminato il prodotto con id: " + id;
    }


    @Override
    public String create(Prodotto prodotto) {
        if (prodotto.getNome() != null || !prodotto.getNome().isEmpty()) {
            prodottoRepository.save(prodotto);
            return "Prodotto aggiunto con successo nel database.";
        }

//        String nome = prodottoRepository.findByNome(prodotto.getNome());
//            if(prodotto.getNome().equals(nome)){
//                return prodotto.getId() + "-" + prodotto.getNome();
//            } else {
//                return prodotto.getNome();
//            }
            return "";
    }
}


package com.example.gestioneprodottidb.controller;

import com.example.gestioneprodottidb.entity.Prodotto;
import com.example.gestioneprodottidb.service.ProdottoRepository;
import com.example.gestioneprodottidb.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/prodotti")
class ProdottoController {

    @Autowired
    private ProdottoService prodottoService;

    @GetMapping("/get-all")
    public List<Prodotto> getAll() {
         return prodottoService.getAll();
    }

    @GetMapping("/cerca-elemento/{id}")
    public Optional<Prodotto> getProdottoById(@PathVariable Long id){
        return prodottoService.findById(id);
    }

    @GetMapping("/rimuovi-elemento/{id}")
    //optional è un contenitore che contiene le entità,
    //nel caso in cui fosse vuoto ti da "null".
    public String  removeProdottoById(@PathVariable Long id){
        return prodottoService.removeById(id);

    }

    @PostMapping("salva-elemento")
    public String create(@RequestBody Prodotto prodotto){
        return prodottoService.create(prodotto);
    }
}

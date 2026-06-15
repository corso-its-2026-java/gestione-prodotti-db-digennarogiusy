package com.example.gestioneprodottidb.service;

import com.example.gestioneprodottidb.entity.Prodotto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
//<ENTITA' + TIPO DELL'ID>
public interface ProdottoRepository extends JpaRepository<Prodotto,Long> {

    //QUERY PER NOME
//    String findByNome(String nome);
}

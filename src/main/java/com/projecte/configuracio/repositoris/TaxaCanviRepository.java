package com.projecte.configuracio.repositoris;

import com.projecte.classes.TaxaCanvi;
import com.projecte.classes.enums.cli.Divisa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaxaCanviRepository extends JpaRepository<TaxaCanvi, Long> {
    Optional<TaxaCanvi> findFirstByDivisaOrderByDataActualitzacioDesc(Divisa divisa);
}

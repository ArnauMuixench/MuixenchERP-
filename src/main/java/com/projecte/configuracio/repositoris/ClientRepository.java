package com.projecte.configuracio.repositoris;

import com.projecte.classes.Client;

import com.projecte.classes.enums.cli.EstatComanda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer>, JpaSpecificationExecutor<Client> {
    long countByEstat(EstatComanda estat);
    long countByDataEntregaPrevistaBetween(LocalDate desDe, LocalDate finsA);
    long countByDataEntregaPrevistaBetweenAndEstat(LocalDate desDe, LocalDate finsA, EstatComanda estat);
    long countByDataEntregaPrevista(LocalDate avui);
    long countByDataEntregaFinalBetween(LocalDate desDe, LocalDate finsA);
    long countByDataEntregaPrevistaBeforeAndEstatNot(LocalDate data, EstatComanda estat);
    long countByDataEntregaFinal(LocalDate entrega);
    long countByDataEntregaPrevistaAndEstat(LocalDate dataEntregaPrevista, EstatComanda estat);
    @Query("""
    SELECT COUNT(c)
    FROM Client c
    WHERE c.estat = :estat
      AND c.dataEntregaFinal IS NOT NULL
      AND c.dataEntregaPrevista IS NOT NULL
      AND c.dataEntregaFinal > c.dataEntregaPrevista
""")
    long countEntregadesTard(@Param("estat") EstatComanda estat);
    long countByDataEntregaPrevistaBeforeAndEstat(LocalDate avui, EstatComanda estat);

    List<Client> findByEstat(EstatComanda estat);

    List<Client> findByDataEntregaPrevista(LocalDate prevista);

    List<Client> findByDataEntregaPrevistaBetween(LocalDate desDe, LocalDate finsA);

    List<Client> findByDataEntregaPrevistaBeforeAndEstatNot(LocalDate data, EstatComanda estat);

    List<Client> findTop5ByOrderByDataEntregaPrevistaAsc();

    List<Client> findTop5ByEstatOrderByDataEntregaPrevistaAsc(EstatComanda estat);

    List<Client> findTop10ByOrderByDataEntregaPrevistaAsc();

    Optional<Client> findByNomClient(String nomClient);

    List<Client> findByDataEntregaPrevistaGreaterThanEqualOrderByDataEntregaPrevistaAsc(LocalDate avui);

    List<Client> findTop5ByDataEntregaPrevistaGreaterThanEqualAndEstatNotOrderByDataEntregaPrevistaAsc(
            LocalDate avui,
            EstatComanda estat
    );
}

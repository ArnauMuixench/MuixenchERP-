package com.projecte.configuracio.repositoris;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer>, JpaSpecificationExecutor<Client> {

    long countByEstat(EstatComanda estat);
    long countByDataEntregaPrevistaBetween(LocalDate desDe, LocalDate finsA);
    long countByDataEntregaPrevistaBetweenAndEstat(LocalDate desDe, LocalDate finsA, EstatComanda estat);
    long countByDataEntregaPrevista(LocalDate avui);
    long countByDataEntregaPrevistaBeforeAndEstatNot(LocalDate data, EstatComanda estat);
    long countByDataEntregaPrevistaAndEstat(LocalDate dataEntregaPrevista, EstatComanda estat);
    long countByDataEntregaPrevistaBeforeAndEstat(LocalDate avui, EstatComanda estat);

    @Query("""
        SELECT COUNT(c) FROM Client c
        WHERE c.estat = :estat
          AND c.dataEntregaFinal IS NOT NULL
          AND c.dataEntregaPrevista IS NOT NULL
          AND c.dataEntregaFinal > c.dataEntregaPrevista
    """)
    long countEntregadesTard(@Param("estat") EstatComanda estat);

    List<Client> findByEstat(EstatComanda estat);
    List<Client> findByDataEntregaPrevista(LocalDate prevista);
    List<Client> findByDataEntregaPrevistaBetween(LocalDate desDe, LocalDate finsA);
    Optional<Client> findByNomClient(String nomClient);
    List<Client> findTop5ByDataEntregaPrevistaGreaterThanEqualAndEstatNotOrderByDataEntregaPrevistaAsc(
            LocalDate avui, EstatComanda estat);

    @Query("""
        SELECT c.divisa, 
               COALESCE(SUM(
                   CASE 
                       WHEN c.contacte = com.projecte.classes.enums.cli.PlataformaContacte.UPWORK 
                       THEN c.preuTotalHores 
                       ELSE c.preuIntroduit 
                   END
               ), 0)
        FROM Client c
        WHERE c.estat = com.projecte.classes.enums.cli.EstatComanda.ENTREGADA
          AND c.dataEntregaFinal IS NOT NULL
        GROUP BY c.divisa
    """)
    List<Object[]> sumarIngressosAgrupatsPerDivisa();

    @Query("""
        SELECT COALESCE(SUM(c.numHoresTreballades), 0) 
        FROM Client c 
        WHERE c.estat = com.projecte.classes.enums.cli.EstatComanda.ENTREGADA
    """)
    Integer sumarHoresTotals();

    @Query("SELECT COUNT(c) FROM Client c WHERE c.dataEntregaFinal >= :inici AND c.dataEntregaFinal <= :fi")
    long comptarProjectesEntreDates(@Param("inici") LocalDate inici, @Param("fi") LocalDate fi);

    @Query("""
        SELECT c FROM Client c 
        WHERE c.estat <> com.projecte.classes.enums.cli.EstatComanda.ENTREGADA
          AND c.estat <> com.projecte.classes.enums.cli.EstatComanda.CANCELADA
          AND c.dataEntregaPrevista <= :dataLimit
        ORDER BY c.dataEntregaPrevista ASC
    """)
    List<Client> trobarEntreguesProperes(@Param("dataLimit") LocalDate dataLimit);

    @Query("""
        SELECT c FROM Client c 
        WHERE c.estat = com.projecte.classes.enums.cli.EstatComanda.PENDENT
          AND c.dataEntregaPrevista < :avui
        ORDER BY c.dataEntregaPrevista ASC
    """)
    List<Client> trobarEntreguesEndarrerides(@Param("avui") LocalDate avui);

    @Query("SELECT c.pais, COUNT(c) FROM Client c GROUP BY c.pais")
    List<Object[]> comptarClientsPerPais();

    @Query("SELECT c.contacte, COUNT(c) FROM Client c GROUP BY c.contacte")
    List<Object[]> comptarClientsPerPlataforma();

    @Query("SELECT c.divisa, SUM(c.beneficiBrut) FROM Client c WHERE c.beneficiBrut > 0 GROUP BY c.divisa")
    List<Object[]> sumarBeneficiBrutPerDivisa();

    @Query("SELECT c.divisa, SUM(c.ivaImport) FROM Client c WHERE c.ivaImport > 0 GROUP BY c.divisa")
    List<Object[]> sumarImpostosPerDivisa();

    @Query("SELECT c.divisa, SUM(c.beneficiNet) FROM Client c WHERE c.beneficiNet > 0 GROUP BY c.divisa")
    List<Object[]> sumarBeneficiNetPerDivisa();

    @Query("""
        SELECT c FROM Client c
        WHERE (:text IS NULL OR LOWER(c.nomClient) LIKE LOWER(CONCAT('%', :text, '%')) OR LOWER(c.serveiSolicitat) LIKE LOWER(CONCAT('%', :text, '%')))
          AND (:plataforma IS NULL OR c.contacte = :plataforma)
          AND (:estat IS NULL OR c.estat = :estat)
          AND (:pais IS NULL OR c.pais = :pais)
        ORDER BY c.dataEntregaPrevista ASC
    """)
    List<Client> cercarClientsFiltrats(
            @Param("text") String text,
            @Param("plataforma") PlataformaContacte plataforma,
            @Param("estat") EstatComanda estat,
            @Param("pais") Pais pais
    );

    @Query("SELECT c.divisa, SUM(c.comissioImport) FROM Client c WHERE c.comissioImport > 0 GROUP BY c.divisa")
    List<Object[]> sumarComissionsPerDivisa();
}

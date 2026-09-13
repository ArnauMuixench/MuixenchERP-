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

    // --- COMPTATGES BÀSICS ---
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

    // --- LLISTATS ---
    List<Client> findByEstat(EstatComanda estat);
    List<Client> findByDataEntregaPrevista(LocalDate prevista);
    List<Client> findByDataEntregaPrevistaBetween(LocalDate desDe, LocalDate finsA);
    Optional<Client> findByNomClient(String nomClient);
    List<Client> findTop5ByDataEntregaPrevistaGreaterThanEqualAndEstatNotOrderByDataEntregaPrevistaAsc(
            LocalDate avui, EstatComanda estat);

    // --- ESTADÍSTIQUES AGREGADES (LA CLAU!) ---

    /**
     * Suma els ingressos en una divisa concreta, tenint en compte:
     * - Upwork → preuTotalHores
     * - Fiverr/Wallapop → preuIntroduit
     * Només comanda ENTREGADA i amb dataEntregaFinal (regla de negoci)
     */
    @Query("""
        SELECT COALESCE(SUM(
            CASE 
                WHEN c.contacte = com.projecte.classes.enums.cli.PlataformaContacte.UPWORK 
                THEN c.preuTotalHores 
                ELSE c.preuIntroduit 
            END
        ), 0)
        FROM Client c
        WHERE c.estat = com.projecte.classes.enums.cli.EstatComanda.ENTREGADA
          AND c.dataEntregaFinal IS NOT NULL
          AND c.divisa = :divisa
    """)
    BigDecimal sumarIngressosPerDivisa(@Param("divisa") Divisa divisa);

    /**
     * Retorna ingressos agrupats per divisa (més eficient que 3 consultes separades)
     */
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

    @Query("SELECT COUNT(c) FROM Client c WHERE c.contacte = :plataforma")
    long comptarPerPlataforma(@Param("plataforma") PlataformaContacte plataforma);

    @Query("SELECT COUNT(c) FROM Client c WHERE c.pais = :pais")
    long comptarPerPais(@Param("pais") Pais pais);

    // --- RECORDATORIS ---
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
}
package com.projecte.api;

import com.projecte.api.dtos.ClientDTO;
import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.configuracio.servei.ServeiClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clients")
public class ControladorClients {
    private final ServeiClient serveiClient;

    public ControladorClients(ServeiClient serveiClient) {
        this.serveiClient = serveiClient;
    }

    @GetMapping
    public ResponseEntity<List<ClientDTO>> obtenirClients(
            @RequestParam(required = false) String text,
            @RequestParam(required = false) PlataformaContacte plataforma,
            @RequestParam(required = false) EstatComanda estat,
            @RequestParam(required = false) Pais pais
    ) {
        // Cridem al nou mètode de filtratge en lloc d'obtenirTots()
        List<Client> clients = serveiClient.cercarClientsFiltrats(text, plataforma, estat, pais);

        List<ClientDTO> dtos = clients.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> obtenirClient(@PathVariable int id) {
        Client client = serveiClient.obtenirPerId(id);
        return ResponseEntity.ok(convertirADTO(client));
    }

    @PostMapping
    public ResponseEntity<ClientDTO> crearClient(@RequestBody Client nouClient) {
        serveiClient.desar(nouClient);
        return ResponseEntity.status(201).body(convertirADTO(nouClient));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientDTO> modificarClient(@PathVariable int id, @RequestBody ClientDTO clientModificat) {
        Client existent = serveiClient.obtenirPerId(id);

        existent.setNomClient(clientModificat.getNomClient());
        existent.setContacte(clientModificat.getContacte());
        existent.setServeiSolicitat(clientModificat.getServeiSolicitat());
        existent.setDivisa(clientModificat.getDivisa());
        existent.setPais(clientModificat.getPais());
        existent.setPreuIntroduit(clientModificat.getPreuIntroduit());
        existent.setNumHoresTreballades(clientModificat.getNumHoresTreballades());
        existent.setPreuTotalHores(clientModificat.getPreuTotalHores());
        existent.setDataRebuda(clientModificat.getDataRebuda());
        existent.setDataEntregaPrevista(clientModificat.getDataEntregaPrevista());
        existent.setDataEntregaFinal(clientModificat.getDataEntregaFinal());
        existent.setEstat(clientModificat.getEstat());

        serveiClient.modificar(existent);
        return ResponseEntity.ok(convertirADTO(existent));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarClient(@PathVariable int id) {
        Client client = serveiClient.obtenirPerId(id);
        serveiClient.eliminar(client);
        return ResponseEntity.noContent().build();
    }

    private ClientDTO convertirADTO(Client client) {
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setNomClient(client.getNomClient());
        dto.setContacte(client.getContacte());
        dto.setServeiSolicitat(client.getServeiSolicitat());
        dto.setDivisa(client.getDivisa());
        dto.setPais(client.getPais());
        dto.setPreuIntroduit(client.getPreuIntroduit());
        dto.setNumHoresTreballades(client.getNumHoresTreballades());
        dto.setPreuTotalHores(client.getPreuTotalHores());
        dto.setDataRebuda(client.getDataRebuda());
        dto.setDataEntregaPrevista(client.getDataEntregaPrevista());
        dto.setDataEntregaFinal(client.getDataEntregaFinal());
        dto.setEstat(client.getEstat());

        dto.setBaseImposable(client.getBaseImposable());
        dto.setComissioImport(client.getComissioImport());
        dto.setBeneficiBrut(client.getBeneficiBrut());
        dto.setIvaImport(client.getIvaImport());
        dto.setBeneficiNet(client.getBeneficiNet());

        if (client.getPais() != null) {
            dto.setIvaPercentatge(client.getPais().getIva().multiply(BigDecimal.valueOf(100)));
        }

        if (client.getContacte() != null) {
            dto.setComissioPercentatge(client.getContacte().getComissio().multiply(BigDecimal.valueOf(100)));
        }

        return dto;
    }

    @GetMapping("/public/paisos")
    public ResponseEntity<List<String>> obtenirPaisos() {
        List<String> llistaPaisos = Arrays.stream(Pais.values()).map(Enum::name).collect(Collectors.toList());

        return ResponseEntity.ok(llistaPaisos);
    }
}

package com.projecte.api;

import com.projecte.api.dtos.RecordatoriDTO;
import com.projecte.configuracio.servei.ServeiRecordatoris;
import com.projecte.classes.recordatoris.Recordatori;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/recordatoris")
public class ControladorRecordatoris {
    private final ServeiRecordatoris serveiRecordatoris;

    public ControladorRecordatoris(ServeiRecordatoris serveiRecordatoris) {
        this.serveiRecordatoris = serveiRecordatoris;
    }

    @GetMapping
    public ResponseEntity<List<RecordatoriDTO>> obtenirRecordatoris() {
        List<Recordatori> recordatoris = serveiRecordatoris.obtenirRecordatoris();

        List<RecordatoriDTO> dtos = recordatoris.stream()
                .map(r -> new RecordatoriDTO(
                        r.getClient().getNomClient(),
                        r.getDataEntrega(),
                        r.getDiesRestants(),
                        r.getPrioritat(),
                        r.getMissatge()
                )).collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }
}

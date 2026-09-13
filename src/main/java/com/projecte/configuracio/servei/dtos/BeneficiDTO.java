package com.projecte.configuracio.servei.dtos;

import java.math.BigDecimal;

public record BeneficiDTO(BigDecimal ingressosBruts,
                          BigDecimal costosOperatius,
                          BigDecimal comissionsPlataforma,
                          BigDecimal impostos,
                          BigDecimal beneficiNet) {
}

package com.projecte.configuracio.servei.dtos;

import java.math.BigDecimal;

public record BeneficiDTO(BigDecimal ingressosBruts,
                          BigDecimal comissionsPlataforma,
                          BigDecimal beneficiBrut,
                          BigDecimal ivaImport,
                          BigDecimal beneficiNet) {
}

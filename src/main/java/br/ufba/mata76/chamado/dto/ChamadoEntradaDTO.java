package br.ufba.mata76.chamado.dto;

import br.ufba.mata76.chamado.model.Prioridade;
import br.ufba.mata76.chamado.model.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoEntradaDTO(
    @NotBlank(message = "Titulo é obrigatório") String titulo,
    @NotBlank(message = "Solicitante é obrigatório") String solicitante,
    @NotNull(message = "Prioridade é obrigatório") Prioridade prioridade,
    @NotBlank(message = "Setor é obrigatório") String setor,
    Status status
) { }

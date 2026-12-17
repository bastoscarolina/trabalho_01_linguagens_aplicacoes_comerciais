package br.ufba.mata76.chamado.dto;

import br.ufba.mata76.chamado.model.Chamado;
import br.ufba.mata76.chamado.model.Prioridade;
import br.ufba.mata76.chamado.model.Status;

public record ChamadoSaidaDTO(Integer id, String titulo, String solicitante, String setor, Prioridade prioridade, Status status) {
    public static ChamadoSaidaDTO de(Chamado chamado) {
        return new ChamadoSaidaDTO(chamado.getId(), chamado.getTitulo(),
                chamado.getSolicitante(), chamado.getSetor(), chamado.getPrioridade(), chamado.getStatus());
    }
}

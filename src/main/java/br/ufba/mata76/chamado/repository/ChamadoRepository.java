package br.ufba.mata76.chamado.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import br.ufba.mata76.chamado.model.Chamado;
import br.ufba.mata76.chamado.model.Prioridade;
import br.ufba.mata76.chamado.model.Status;

public interface ChamadoRepository extends JpaRepository<Chamado, Integer> {
    List<Chamado> findByTituloContainingIgnoreCase(String titulo);
    List<Chamado> findBySetorContainingIgnoreCase(String setor);
    List<Chamado> findByPrioridadeAndStatusNot(Prioridade prioridade, Status status);
    List<Chamado> findByPrioridade(Prioridade prioridade);
    Long countByStatus(Status status);
}
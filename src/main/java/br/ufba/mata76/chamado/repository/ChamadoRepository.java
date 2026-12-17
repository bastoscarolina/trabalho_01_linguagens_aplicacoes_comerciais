package br.ufba.mata76.chamado.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import br.ufba.mata76.chamado.model.Chamado;
import br.ufba.mata76.chamado.model.Prioridade;
import br.ufba.mata76.chamado.model.Status;

public interface ChamadoRepository extends JpaRepository<Chamado, Integer> {
    List<Chamado> findByTituloContainingIgnoreCaseOrderById(String titulo);
    List<Chamado> findBySetorContainingIgnoreCaseOrderById(String setor);
    List<Chamado> findByPrioridadeAndStatusNotOrderById(Prioridade prioridade, Status status);
    List<Chamado> findByPrioridadeInOrderById(List<Prioridade> prioridades);
    Integer countByStatus(Status status);
}
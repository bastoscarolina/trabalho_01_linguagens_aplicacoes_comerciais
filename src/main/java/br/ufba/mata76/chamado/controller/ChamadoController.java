package br.ufba.mata76.chamado.controller;

import java.net.URI;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import br.ufba.mata76.chamado.model.Chamado; 
import br.ufba.mata76.chamado.model.Prioridade; 
import br.ufba.mata76.chamado.model.Status; 
import br.ufba.mata76.chamado.dto.ChamadoEntradaDTO;
import br.ufba.mata76.chamado.dto.ChamadoSaidaDTO;
import br.ufba.mata76.chamado.repository.ChamadoRepository;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/chamados")
public class ChamadoController{
   private final ChamadoRepository repository;
   public ChamadoController(ChamadoRepository repository){
    this.repository = repository;
   }

   @GetMapping
   public List<ChamadoSaidaDTO> listar(){
       return repository.findAll().stream().map(ChamadoSaidaDTO::de).toList();
   }

   @GetMapping("/{id}")
   public ChamadoSaidaDTO buscarChamadosPorId(@PathVariable Integer id){
       return ChamadoSaidaDTO.de(obter(id));
   }

   @GetMapping("/setor")
   public List<ChamadoSaidaDTO> filtrarChamadoPorSetor(@RequestParam("nome") String setor){
       return repository.findBySetorContainingIgnoreCase(setor).stream().map(ChamadoSaidaDTO::de).toList();
   }

   @GetMapping("/prioridade")
   public List<ChamadoSaidaDTO> filtrarChamadoPorPrioridade(@RequestParam("nivel") String nivel){
       Prioridade prioridade;
       prioridade = Prioridade.valueOf(nivel.toUpperCase());
       return repository.findByPrioridade(prioridade).stream().map(ChamadoSaidaDTO::de).toList();
   }

   @GetMapping("/busca")
   public List<ChamadoSaidaDTO> filtrarChamadoPorTitulo(@RequestParam("texto") String titulo){
       return repository.findByTituloContainingIgnoreCase(titulo).stream().map(ChamadoSaidaDTO::de).toList();
   }

   @GetMapping("/criticos")
   public List<ChamadoSaidaDTO> filtrarChamadosCriticos(){
       return repository.findByPrioridadeAndStatusNot(Prioridade.ALTA, Status.RESOLVIDO).stream().map(ChamadoSaidaDTO::de).toList();
   }

   @GetMapping("/resumo")
   public Map<String, Long> resumirChamados(){
        Map<String, Long> resumo = new LinkedHashMap<>();
        resumo.put("ABERTOS",repository.countByStatus(Status.ABERTO));
        resumo.put("EM_ANDAMENTO",repository.countByStatus(Status.EM_ANDAMENTO));  
        resumo.put("RESOLVIDOS",repository.countByStatus(Status.RESOLVIDO));  
        resumo.put("TOTAL",repository.count());             
       return resumo;
   }

   @PostMapping
   public ResponseEntity<ChamadoSaidaDTO> cadastrar(@Valid @RequestBody ChamadoEntradaDTO dto) {
        Chamado salvo = repository.save(new Chamado(dto.titulo(), dto.solicitante(), dto.setor(), dto.prioridade(), Status.ABERTO));
        return ResponseEntity.created(URI.create("/chamados/" + salvo.getId()))
                .body(ChamadoSaidaDTO.de(salvo));
    }

    @PutMapping("/{id}")
    public ChamadoSaidaDTO atualizar(@PathVariable Integer id, @Valid @RequestBody ChamadoEntradaDTO dto) {
        Chamado chamado = obter(id);
        chamado.setTitulo(dto.titulo());
        chamado.setSolicitante(dto.solicitante());
        chamado.setSetor(dto.setor());
        chamado.setPrioridade(dto.prioridade());
        if(dto.status()!=null){
            chamado.setStatus(dto.status());
        }
        
        return ChamadoSaidaDTO.de(repository.save(chamado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        repository.delete(obter(id));
        return ResponseEntity.noContent().build();
    }
    private Chamado obter(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado"));
    }
   }
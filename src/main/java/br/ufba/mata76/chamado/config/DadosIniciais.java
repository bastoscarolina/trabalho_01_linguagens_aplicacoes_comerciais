package br.ufba.mata76.chamado.config;

import br.ufba.mata76.chamado.repository.ChamadoRepository;
import br.ufba.mata76.chamado.model.Chamado;
import br.ufba.mata76.chamado.model.Prioridade;
import br.ufba.mata76.chamado.model.Status;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DadosIniciais {
    @Bean
    CommandLineRunner seed(ChamadoRepository chamados) {
        return args -> {
            if (chamados.count() > 0) return; // não duplica a cada reinício
            chamados.save(new Chamado("Esqueci minha senha", "Adriana Lima", "RH", Prioridade.MEDIA, Status.ABERTO));
            chamados.save(new Chamado("Mouse não funciona", "Camila Santana", "Financeiro", Prioridade.BAIXA, Status.EM_ANDAMENTO));
            chamados.save(new Chamado("Impressora não conecta", "Danilo Mesquita", "Marketing", Prioridade.ALTA, Status.ABERTO));
            chamados.save(new Chamado("Computador não liga", "Evandro Mesquita", "RH", Prioridade.ALTA, Status.RESOLVIDO));
            chamados.save(new Chamado("Computador não conecta com wifi", "Fernanda Gentil", "Redação", Prioridade.MEDIA, Status.EM_ANDAMENTO));
            chamados.save(new Chamado("Recuperar senha", "Gustavo Kirten", "Financeiro", Prioridade.MEDIA, Status.ABERTO));
            chamados.save(new Chamado("Teclado não funciona", "Humberto Leão", "Operações", Prioridade.BAIXA, Status.RESOLVIDO));
            chamados.save(new Chamado("Substituição cartão de acesso", "Iana Marques", "Marketing", Prioridade.ALTA, Status.EM_ANDAMENTO));
            chamados.save(new Chamado("Projetor não liga", "Julia Lins", "Marketing", Prioridade.MEDIA, Status.RESOLVIDO));
            chamados.save(new Chamado("Substituição carregador do computador", "Livia Magnavita", "Redação", Prioridade.BAIXA, Status.ABERTO));
        };
    }
}

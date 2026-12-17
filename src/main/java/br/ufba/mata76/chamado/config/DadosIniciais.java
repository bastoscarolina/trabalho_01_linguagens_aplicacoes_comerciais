package br.ufba.mata76.chamado.config;

import br.ufba.mata76.chamado.repository.ChamadoRepository;
import br.ufba.mata76.chamado.model.Chamado;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DadosIniciais {
    @Bean
    CommandLineRunner seed(ChamadoRepository chamados) {
        return args -> {
            if (chamados.count() > 0) return; // não duplica a cada reinício
            chamados.save(new Chamado("Esqueci minha senha", "Adriana Lima", "RH", MEDIA, ABERTO));
            chamados.save(new Chamado("Mouse não funciona", "Camila Santana", "Financeiro", BAIXA, EM_ANDAMENTO));
            chamados.save(new Chamado("Impressora não conecta", "Danilo Mesquita", "Marketing", ALTA, ABERTO));
            chamados.save(new Chamado("Computador não liga", "Evandro Mesquita", "RH", ALTA, RESOLVIDO));
            chamados.save(new Chamado("Computador não conecta com wifi", "Fernanda Gentil", "Redação", MEDIA, EM_ANDAMENTO));
            chamados.save(new Chamado("Recuperar senha", "Gustavo Kirten", "Financeiro", MEDIA, ABERTO));
            chamados.save(new Chamado("Teclado não funciona", "Humberto Leão", "Operações", BAIXA, RESOLVIDO));
            chamados.save(new Chamado("Substituição cartão de acesso", "Iana Marques", "Marketing", ALTA, EM_ANDAMENTO));
            chamados.save(new Chamado("Projetor não liga", "Julia Lins", "Marketing", MEDIA, RESOLVIDO));
            chamados.save(new Chamado("Substituição carregador do computador", "Livia Magnavita", "Redação", BAIXA, ABERTO));
        };
    }
}

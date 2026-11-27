package com.example.VoComprarAPI.config;

import com.example.VoComprarAPI.model.Mercado;
import com.example.VoComprarAPI.model.Preco;
import com.example.VoComprarAPI.model.Produto;
import com.example.VoComprarAPI.model.Usuario;
import com.example.VoComprarAPI.repository.MercadoRepository;
import com.example.VoComprarAPI.repository.PrecoRepository;
import com.example.VoComprarAPI.repository.ProdutoRepository;
import com.example.VoComprarAPI.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final MercadoRepository mercadoRepository;
    private final ProdutoRepository produtoRepository;
    private final PrecoRepository precoRepository;
    private final JdbcTemplate jdbc;

    @Value("${app.seed.reset:false}")
    private boolean reset;

    public DataSeeder(UsuarioRepository usuarioRepository,
                      MercadoRepository mercadoRepository,
                      ProdutoRepository produtoRepository,
                      PrecoRepository precoRepository,
                      JdbcTemplate jdbc) {
        this.usuarioRepository = usuarioRepository;
        this.mercadoRepository = mercadoRepository;
        this.produtoRepository = produtoRepository;
        this.precoRepository = precoRepository;
        this.jdbc = jdbc;
    }

    // nome, endereço, fator de preço do mercado
    private static final String[][] MERCADOS = {
            {"Tático", "Asa Sul, Brasília - DF", "0.92"},
            {"Dia a Dia", "Guará, Brasília - DF", "1.00"},
            {"Supermercados BH", "Cruzeiro, Brasília - DF", "1.08"},
            {"Atacadão", "Taguatinga, Brasília - DF", "0.90"},
            {"Carrefour", "Águas Claras, Brasília - DF", "1.04"},
            {"Assaí", "Ceilândia, Brasília - DF", "0.94"}
    };

    // nome, marca, categoria, preço base
    private static final String[][] PRODUTOS = {
            {"Arroz Branco 5kg", "Camil", "Grãos", "28.90"},
            {"Arroz Integral 1kg", "Tio João", "Grãos", "7.50"},
            {"Feijão Carioca 1kg", "Camil", "Grãos", "8.20"},
            {"Feijão Preto 1kg", "Kicaldo", "Grãos", "9.10"},
            {"Macarrão Espaguete 500g", "Renata", "Grãos", "4.80"},
            {"Leite Integral 1L", "Piracanjuba", "Laticínios", "5.40"},
            {"Queijo Mussarela 200g", "Tirolez", "Laticínios", "13.90"},
            {"Iogurte Natural 170g", "Nestlé", "Laticínios", "3.20"},
            {"Manteiga 200g", "Aviação", "Laticínios", "12.50"},
            {"Detergente Líquido 500ml", "Ypê", "Limpeza", "2.60"},
            {"Sabão em Pó 1kg", "Omo", "Limpeza", "14.90"},
            {"Desinfetante 1L", "Pinho Sol", "Limpeza", "8.30"},
            {"Arroz Canela 5kg", "Canela", "Grãos", "26.50"},
            {"Refrigerante Cola 2L", "Coca-Cola", "Bebidas", "10.50"},
            {"Suco de Uva 1L", "Del Valle", "Bebidas", "8.90"},
            {"Cerveja Lata 350ml", "Skol", "Bebidas", "3.90"},
            {"Sabonete 90g", "Dove", "Higiene", "3.10"},
            {"Creme Dental 90g", "Colgate", "Higiene", "4.70"},
            {"Papel Higiênico 12un", "Neve", "Higiene", "19.90"},
            {"Banana Prata 1kg", "Granel", "Hortifruti", "6.90"}
    };

    @Override
    public void run(String... args) {
        if (reset) {
            jdbc.execute("SET REFERENTIAL_INTEGRITY FALSE");
            for (String t : new String[]{"item_lista", "lista", "preco", "produto", "mercado", "usuario"}) {
                jdbc.execute("TRUNCATE TABLE " + t + " RESTART IDENTITY");
            }
            jdbc.execute("SET REFERENTIAL_INTEGRITY TRUE");
        }

        if (mercadoRepository.count() > 0) return; // já populado

        if (usuarioRepository.count() == 0) {
            Usuario u = new Usuario();
            u.setNome("Eustaquio");
            usuarioRepository.save(u);
        }

        List<Mercado> mercados = new ArrayList<>();
        for (String[] m : MERCADOS) {
            Mercado mercado = new Mercado();
            mercado.setNome(m[0]);
            mercado.setEndereco(m[1]);
            mercados.add(mercadoRepository.save(mercado));
        }

        List<Produto> produtos = new ArrayList<>();
        for (String[] p : PRODUTOS) {
            Produto produto = new Produto();
            produto.setNome(p[0]);
            produto.setMarca(p[1]);
            produto.setCategoria(p[2]);
            produtos.add(produtoRepository.save(produto));
        }

        for (int m = 0; m < mercados.size(); m++) {
            BigDecimal fator = new BigDecimal(MERCADOS[m][2]);
            for (int p = 0; p < produtos.size(); p++) {
                if ((p + m * 2 + 3) % 7 == 0) continue; // sem preço = indisponível
                BigDecimal base = new BigDecimal(PRODUTOS[p][3]);
                BigDecimal variacao = new BigDecimal(((p * 7 + m * 3) % 5) * 0.10);
                BigDecimal valor = base.multiply(fator).add(variacao).setScale(2, RoundingMode.HALF_UP);
                precoRepository.save(new Preco(valor, produtos.get(p), mercados.get(m)));
            }
        }
        System.out.println(">>> Seed concluído: " + mercados.size() + " mercados, "
                + produtos.size() + " produtos.");
    }
}
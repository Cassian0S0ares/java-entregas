package br.com.escola.jogos;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jokenpo")
public class JokenpoController {
    private final Random random = new Random();

    // GET /jokenpo/jogar?nome=Ana&jogada=pedra
    @GetMapping("/jogar")
    public Map<String, Object> jogar(@RequestParam(defaultValue = "Jogador") String nome,
                                     @RequestParam String jogada) {
        Map<String, Object> resposta = new LinkedHashMap<>();
        Jogada doJogador;
        try {
            doJogador = Jogada.deTexto(jogada);
        } catch (IllegalArgumentException e) {
            resposta.put("mensagem", e.getMessage());
            resposta.put("resultado", "invalido");
            return resposta;
        }

        Jogada doComputador = Jogada.values()[random.nextInt(3)];
        String resultado;
        String mensagem;
        if (doJogador == doComputador) {
            resultado = "empate";
            mensagem = "Empate, " + nome + "!";
        } else if (doJogador.venceDe(doComputador)) {
            resultado = "vitoria";
            mensagem = "Parabéns, " + nome + "! Você ganhou!";
        } else {
            resultado = "derrota";
            mensagem = "Perdeu, " + nome + "! Tente novamente.";
        }

        resposta.put("mensagem", mensagem);
        resposta.put("resultado", resultado);
        resposta.put("jogador", doJogador.getDescricao());
        resposta.put("computador", doComputador.getDescricao());
        return resposta;
    }
}

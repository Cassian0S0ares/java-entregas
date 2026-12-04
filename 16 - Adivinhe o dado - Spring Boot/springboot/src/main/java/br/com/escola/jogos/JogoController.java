package br.com.escola.jogos;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jogo")
public class JogoController {

    @GetMapping("/jogar")
    public Map<String, Object> jogar(@RequestParam(defaultValue = "Jogador") String nome,
                                     @RequestParam int palpite) {
        JogadorDado jogador = new JogadorDado(nome);
        jogador.setPalpite(palpite);
        Dado dado = new Dado();

        Map<String, Object> resposta = new LinkedHashMap<>();
        resposta.put("palpite", palpite);

        if (palpite < 1 || palpite > dado.getLados()) {
            resposta.put("resultado", 0);
            resposta.put("acertou", false);
            resposta.put("mensagem", "Palpite inválido! Escolha entre 1 e " + dado.getLados() + ".");
            return resposta;
        }

        int resultado = dado.lancar();
        boolean acertou = resultado == jogador.getPalpite();
        resposta.put("resultado", resultado);
        resposta.put("acertou", acertou);
        resposta.put("mensagem", acertou
                ? "Parabéns, " + jogador.getNome() + "! Você acertou, o dado caiu em " + resultado + "!"
                : "Que pena, " + jogador.getNome() + "! O dado caiu em " + resultado + ".");
        return resposta;
    }
}

package br.com.escola.controle;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BibliotecaController {

    @GetMapping("/biblioteca/status")
    public String status() {
        return "A biblioteca está aberta e possui 3450 livros no acervo.";
    }

    @GetMapping("/livro/{codigoTombo}")
    public String consultarLivro(@PathVariable Long codigoTombo) {
        return "Você está consultando o livro de código de tombo: " + codigoTombo;
    }

    @GetMapping("/livro/pesquisar")
    public String pesquisar(@RequestParam String titulo, @RequestParam String autor) {
        return "Buscando pelo livro " + titulo + " do autor " + autor;
    }

    @GetMapping("/multa/{diasAtraso}/{tipoAluno}")
    public String calcularMulta(@PathVariable int diasAtraso, @PathVariable String tipoAluno) {
        double multa = diasAtraso * 1.00;
        if (tipoAluno.equalsIgnoreCase("VIP")) {
            multa = multa * 0.5;
        }
        return String.format("R$ %.2f", multa);
    }
}

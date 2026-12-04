package br.com.escola.controle;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaginasBibliotecaController {

    @GetMapping("/regras")
    public String regras() {
        return "forward:/regras.html";
    }
}

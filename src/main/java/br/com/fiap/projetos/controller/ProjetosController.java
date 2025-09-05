package br.com.fiap.projetos.controller;

import br.com.fiap.projetos.dto.ProjetoDTO;
import br.com.fiap.projetos.service.ProjetoService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@AllArgsConstructor
@RequestMapping("/projetos")
public class ProjetosController {

    private final ProjetoService projetoService;

    // Controller para listagem de projetos
    @GetMapping
    public String listarProjetos(Model model) {
        List<ProjetoDTO> projetos = projetoService.listar();
        model.addAttribute("projetos", projetos);
        return "projetos/lista"; // Nome do arquivo HTML (templates/listar-projetos.html)
    }

    //Controller para exibir formulário de criação de um novo projeto
   @GetMapping("/novo")
   public String mostrarFormularioCriacao(Model model) {
        model.addAttribute("projeto", new ProjetoDTO()); // Cria um objeto vazio para o formulário
        return "projetos/formulario"; // Nome do arquivo HTML (templates/form-projeto.html)
    }

    // Controller para receber os dados do formulário e criar o projeto
    @PostMapping("/novo")
    public String criarProjeto(@ModelAttribute ProjetoDTO projetoDTO) {
        projetoService.criar(projetoDTO); // Chama o método do serviço para criar o projeto
        return "redirect:/projetos"; // Redireciona para a lista de projetos após criar
    }
}

package com.mdss.infnet.front_dados_pessoais.controllers;

import com.mdss.infnet.front_dados_pessoais.models.DadosPessoaisCompletosDTO;
import com.mdss.infnet.front_dados_pessoais.services.DadosPessoaisService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class FrontDadosPessoaisController {
    DadosPessoaisService dadosPessoaisService;

    public FrontDadosPessoaisController(DadosPessoaisService dadosPessoaisService) {
        this.dadosPessoaisService = dadosPessoaisService;
    }

    @GetMapping("/cadastro")
    public String cadastro() {
        return "cadastro";
    }

    @PostMapping("/cadastrar")
    public String cadastrar(DadosPessoaisCompletosDTO dadosPessoaisCompletosDTO) {
        dadosPessoaisService.createDadosPessoais(dadosPessoaisCompletosDTO);
        return "redirect:/dados-pessoais/"+dadosPessoaisCompletosDTO.getCpf();
    }

    @GetMapping("/dados-pessoais/{cpf}")
    public ModelAndView dadosPessoais(@PathVariable String cpf) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("dados-pessoais");
        mv.addObject("dadosPessoais", dadosPessoaisService.getDadosPessoais(cpf));
        return mv;
    }
}

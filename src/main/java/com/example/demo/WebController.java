package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class WebController {

    @Autowired
    private StatusRepository repository;

    @GetMapping("/dashboard")
    public String mostrarDashboard(Model model) {
        List<StatusInfra> historico = repository.findAll();
        
        
        if (!historico.isEmpty()) {
            model.addAttribute("ultimoStatus", historico.get(historico.size() - 1));
            model.addAttribute("historico", historico.subList(Math.max(historico.size() - 5, 0), historico.size()));
        }
        
        return "index"; 
    }
    @PostMapping("/dashboard/limpar")
public String limparPeloPainel() {
    repository.deleteAll(); // Limpa o banco
    return "redirect:/dashboard"; // Recarrega a página já vazia
}
}

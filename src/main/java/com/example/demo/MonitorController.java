package com.example.demo;

import java.io.File;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MonitorController {

    private LocalDateTime ultimaVezCritico = null;
    private boolean alertaEnviado = false;

    @Autowired 
    private StatusRepository repository;

    @Autowired
    private JavaMailSender emailSender; 

    // 1. ROBÔ: Executa sozinho a cada 10 segundos
    @Scheduled(fixedRate = 10000)
    public void monitoramentoAutomatico() {
        // Chamamos a lógica passando valores fixos para o robô
        executarLogicaMonitoramento("Auto-Robot", "GB");
        System.out.println("Monitoramento automático executado...");
    }

    // 2. NAVEGADOR: Responde quando você acessa /status
    @GetMapping("/status")
    public StatusInfra checarSaude(
        @RequestParam(value = "nome", defaultValue = "Servidor-Padrao") String nome,
        @RequestParam(value = "unidade", defaultValue = "GB") String unidade
    ) {
        return executarLogicaMonitoramento(nome, unidade);
    }

    // 3. LÓGICA CENTRAL: Onde o cálculo e o banco de dados funcionam
    private StatusInfra executarLogicaMonitoramento(String nome, String unidade) {
        File disco = new File("/");
        long bytesLivres = disco.getFreeSpace();
        long valorConvertido;
        String alerta;

        if (unidade.equalsIgnoreCase("MB")) {
            valorConvertido = bytesLivres / 1024 / 1024;
        } else {
            valorConvertido = bytesLivres / 1024 / 1024 / 1024;
        }

        long referenciaGB = bytesLivres / 1024 / 1024 / 1024;

        // Lógica de Alerta 
        if (referenciaGB < 10) { 
            alerta = "CRITICAL";
            if (ultimaVezCritico == null) {
                ultimaVezCritico = LocalDateTime.now();
                System.out.println("Erro crítico detectado no " + nome + ". Aguardando persistência...");
            } else {
                long minutosPassados = ChronoUnit.MINUTES.between(ultimaVezCritico, LocalDateTime.now());
                if (minutosPassados >= 2 && !alertaEnviado) {
                    enviarAlertaEmail(nome, valorConvertido);
                    alertaEnviado = true;
                }
            }
        } else if (referenciaGB < 50) {
            alerta = "WARNING";        
            resetarTimer();
        } else {
            alerta = "OK";        
            resetarTimer();
        }

        StatusInfra novoRelatorio = new StatusInfra(nome, valorConvertido, alerta);
        return repository.save(novoRelatorio);
    }

    private void resetarTimer() {
        ultimaVezCritico = null;
        alertaEnviado = false;
    }


    @GetMapping("/historico")
    public List<StatusInfra> verHistorico() {
        return repository.findAll();
    }

    @DeleteMapping("/limpar")
    public String apagarTudo() {
        repository.deleteAll();
        return "Histórico de monitoramento deletado com sucesso!";
    }

    private void enviarAlertaEmail(String servidor, long espaco) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("seu-email@teste.com");
            message.setSubject("🚨 ALERTA CRÍTICO: " + servidor);
            message.setText("O servidor " + servidor + " está com apenas " + espaco + "GB livres.");
            emailSender.send(message);
            System.out.println("E-mail enviado com sucesso!");
        } catch (org.springframework.mail.MailException e) {       
            System.err.println("ERRO AO ENVIAR E-MAIL: " + e.getMessage());
        }
    }

    
@Scheduled(cron = "0 0 0 * * *") 
public void limpezaAutomatica() {
    long total = repository.count();
    if (total > 500) { 
        repository.deleteAll();
        System.out.println("🧹 Manutenção: Histórico limpo automaticamente para economizar recursos.");
    }
}
}
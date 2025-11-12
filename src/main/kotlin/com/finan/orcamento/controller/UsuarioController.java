package com.finan.orcamento.controller;

import com.finan.orcamento.model.UsuarioModel;
import com.finan.orcamento.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // Página principal (cadastro + update + tabela)
    @GetMapping
    public String getUsuarioPage(Model model) {
        model.addAttribute("usuarios", usuarioService.findAll());
        model.addAttribute("usuarioModel", new UsuarioModel());
        return "usuarioPage"; // HTML em templates/usuarioPage.html
    }

    // Cadastro de usuário
    @PostMapping
    public String cadastraUsuario(@ModelAttribute UsuarioModel usuarioModel) {
        usuarioService.cadastrarUsuario(usuarioModel);
        return "redirect:/usuarios"; // redireciona para a mesma página
    }

    // Update por nome
    @PostMapping("/update")
    public String updateUsuario(@RequestParam String nomeAtual,
                                @RequestParam String novoNome,
                                @RequestParam String novoNomeMae,
                                @RequestParam String novoRg,
                                @RequestParam String novoCpf) {

        UsuarioModel usuario = usuarioService.findByNome(nomeAtual)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        usuario.setNomeUsuario(novoNome);
        usuario.setNomeMae(novoNomeMae);
        usuario.setRg(novoRg);
        usuario.setCpf(novoCpf);

        usuarioService.save(usuario);

        return "redirect:/usuarios"; // volta para a mesma página
    }

    @GetMapping("/search")
    public ResponseEntity<List<UsuarioModel>> search(@RequestParam String searchTerm) {
        return ResponseEntity.ok(usuarioService.findByNomeContainingIgnoreCase(searchTerm));
    }
}

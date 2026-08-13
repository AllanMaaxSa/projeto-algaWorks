package com.estudos.projeto_algaWorks;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.UUID;


@Controller
public class ContatosControle {

    private static final ArrayList<Contato> listaContato = new ArrayList<>();


    static{
        listaContato.add(new Contato("1","Maria","+55 81 9-0000-0000"));
        listaContato.add(new Contato("2","João","+55 81 0-0000-0000"));
        listaContato.add(new Contato("3","Alexandre","+55 81 9-0000-0000"));
        listaContato.add(new Contato("4","Normandes","+55 81 9-0000-0000"));
        listaContato.add(new Contato("5","Paulo","+55 81 9-0000-0000"));
    }

    @GetMapping("/index")
    public String index(){
        return "index";
    }

    @GetMapping ("/contatos")
    public ModelAndView lista(){
        ModelAndView modelAndView = new ModelAndView("lista");
        modelAndView.addObject("contatos",listaContato);
        return modelAndView;
    }

    @GetMapping("/contatos/novo")
    public ModelAndView novo(){
        ModelAndView modelAndView = new ModelAndView("formulario");
        modelAndView.addObject("contato",new Contato());
        return modelAndView;
    }

    @PostMapping("/contatos")
    public String cadastras(Contato contato){
        // serve para gerar identificador único universal, representado como uma string de 36 caracteres aleatórios.
        String id = UUID.randomUUID().toString();
        contato.setId(id);
        listaContato.add(contato);
        return "redirect:/contatos";
    }

    @GetMapping("/contatos/{id}/editar")
    public ModelAndView editar(@PathVariable String id){
        ModelAndView modelAndView = new ModelAndView("formulario");

        Contato contato = procurarContato(id);

        modelAndView.addObject("contato", contato);

        return modelAndView;
    }

    @PutMapping("/contatos/{id}")
    public String atualizar(@PathVariable("id") String id, Contato contato) {
        contato.setId(id);
        int indice = procurarIndiceContato(id);

        if (indice != -1) {
            listaContato.set(indice, contato);
        }

        return "redirect:/contatos";
    }

    @DeleteMapping("/contatos/{id}")
    public String remover(@PathVariable String id){
        Contato contato = procurarContato(id);
        listaContato.remove(contato);

        return "redirect:/contatos";
    }

// ----------------------------------------------- Métodos auxiliares
    public Contato procurarContato(String id){
        for (int i = 0; i < listaContato.size(); i++) {
            Contato contato = listaContato.get(i);

            if (contato.getId().equals(id)) {
                return contato;
            }
        }
        return null;
    }

    public int procurarIndiceContato(String id) {
        for (int i = 0; i < listaContato.size(); i++) {
            if (listaContato.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }


}

package br.com.gerenciamento.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import br.com.gerenciamento.model.Curso;
import br.com.gerenciamento.repository.CursoRepository;

@Controller
public class CursoController {

	@Autowired
	private CursoRepository cursoRepository;
	
	@GetMapping("/inserirCurso")
	public ModelAndView insertCurso(Curso curso) {
	 ModelAndView modelAndView = new ModelAndView();
	modelAndView.setViewName("Curso/formCurso");
	modelAndView.addObject("curso", new Curso());
	return modelAndView;
	}
	
	@PostMapping("InsertCurso")
	public ModelAndView inserirCurso(@Valid Curso curso, BindingResult bindingResult) {
	       ModelAndView modelAndView = new ModelAndView();
	       if(bindingResult.hasErrors()) {
	    	   modelAndView.setViewName("Curso/formCurso");
	    		modelAndView.addObject("curso",curso);
	       }else {
	    	   modelAndView.setViewName("redirect:/curso-adicionado");
	    	   cursoRepository.save(curso);
	       }
		return modelAndView;
	}
	
	@GetMapping("/curso-adicionado")
	public ModelAndView listarCurso() {
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName("Curso/listCurso");
		modelAndView.addObject("listCurso", cursoRepository.findAll());
		return modelAndView;
	}
		
	@GetMapping("/editarc/{id}")
	public ModelAndView editar(@PathVariable ("id") Long id) {
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName("Curso/EditarC");
		Curso curso = cursoRepository.getById(id);
		modelAndView.addObject("curso",curso);
		return modelAndView;
		
	}
	@PostMapping("/editarc")
    public ModelAndView editar(Curso curso) {
		ModelAndView modelAndView = new ModelAndView();
		cursoRepository.save(curso);
		modelAndView.setViewName("redirect:/curso-adicionado");
		return modelAndView;
	}
	
	@GetMapping("/removerC/{id}")
	public String remover(@PathVariable("id") Long id) {
		cursoRepository.deleteById(id);
		return "redirect:/curso-adicionado";
	}
	
	@PostMapping("/pesquisar-curso")
	public ModelAndView pesquisarCurso(@RequestParam(required=false) String nome) {
		ModelAndView modelAndView = new ModelAndView();
		List<Curso> listaCurso;
		if(nome == null || nome.trim().isEmpty()) {
			listaCurso = cursoRepository.findAll();
		}else {
			listaCurso = cursoRepository.findByNomeContainingIgnoreCase(nome);
		}
		modelAndView.addObject("ListarCurso", listaCurso);
		modelAndView.setViewName("curso/pesquisa-resultado");
		return modelAndView;
		
	}


}


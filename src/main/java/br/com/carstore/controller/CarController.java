package br.com.carstore.controller;

import br.com.carstore.dto.CarDTO;
import br.com.carstore.service.CarServiceImpl;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class CarController {

    private final CarServiceImpl service;

    public CarController(CarServiceImpl service) {
        this.service = service;
    }

    @GetMapping("/index")
    public String exibirFormulario(Model model) {
        model.addAttribute("carDTO", new CarDTO());
        return "index"; // Retorna o nome do template
    }

    @PostMapping("/carros")
    public String salvarCarro(@Valid CarDTO carDTO, BindingResult result) {
        if (result.hasErrors()) {
            return "index";
        }

        service.save(carDTO);
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String sucesso(Model model) {
        List<CarDTO> all = service.findAll();
        model.addAttribute("cars", all);
        return "dashboard";
    }

    @GetMapping("/delete/{id}")
    public String deletarCarro(@PathVariable String id) {
        service.deleteById(id);
        return "redirect:/dashboard";
    }

    @GetMapping("/edit/{id}")
    public String editarCarro(@PathVariable String id, Model model) {
        CarDTO car = service.findAll()
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        model.addAttribute("carDTO", car);
        return "index";
    }

    @PostMapping("/update/{id}")
    public String atualizarCarro(@PathVariable String id,
                                 @Valid CarDTO carDTO) {

        service.update(id, carDTO);
        return "redirect:/dashboard";
    }

}
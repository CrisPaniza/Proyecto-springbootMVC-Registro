package mintic.misiontic.ciclo3.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import lombok.extern.slf4j.Slf4j;
import mintic.misiontic.ciclo3.dao.IUsuarioCrud;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import mintic.misiontic.ciclo3.modelo.Usuario;
import mintic.misiontic.ciclo3.servicio.IUsuarioServicio;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import org.springframework.validation.Errors;
import java.util.List;

@Controller
@Slf4j
public class ControladorInicio {
    @Autowired
    IUsuarioCrud userService;

    @GetMapping("/")
    public String inicio (Model modelo) {
        List<Usuario> listaUsuarios = (List<Usuario>) userService.findAll () ;
        modelo.addAttribute ("usuarios", listaUsuarios) ;
        log.info("Ejecutando el controlador Inicio MVC");
        return "index";
    }
    @GetMapping ("/agregar")
    public String agregar (Usuario usuario) {
        return "modificar";
    }
    @PostMapping("/guardar")
    public String guardar (@Valid Usuario usuario, Errors errors) {
        if (errors.hasErrors()) {
            return "modificar";
        }
        userService.save(usuario);
        return "redirect:/";
    }
    @GetMapping("/editar/{cedula}")
    public String editar(@PathVariable("cedula") String cedula, Model modelo) {
        Usuario usuario = userService.findById(cedula).orElse(null);
        modelo.addAttribute("usuario", usuario);
        return "modificar";
    }
    @GetMapping("/eliminar/{cedula}")
    public String eliminar(@PathVariable("cedula") String cedula) {

        userService.deleteById(cedula);

        return "redirect:/";
    }
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}

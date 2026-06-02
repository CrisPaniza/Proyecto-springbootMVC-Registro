package mintic.misiontic.ciclo3.controladores;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import mintic.misiontic.ciclo3.modelo.Pedido;
import mintic.misiontic.ciclo3.servicio.IPedidoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@Slf4j
public class ControladorPedido {

    @Autowired
    IPedidoServicio pedidoServicio;

    @GetMapping("/pedidos")
    public String listar(Model modelo) {
        List<Pedido> listaPedidos = pedidoServicio.listarPedidos();
        modelo.addAttribute("pedidos", listaPedidos);
        log.info("Listando pedidos");
        return "pedidos/index";
    }

    @GetMapping("/pedidos/agregar")
    public String agregar(Pedido pedido) {
        return "pedidos/formulario";
    }

    @PostMapping("/pedidos/guardar")
    public String guardar(@Valid Pedido pedido, Errors errors) {
        if (errors.hasErrors()) {
            return "pedidos/formulario";
        }
        pedidoServicio.guardar(pedido);
        return "redirect:/pedidos";
    }

    @GetMapping("/pedidos/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model modelo) {
        Pedido pedido = pedidoServicio.buscar(id);
        modelo.addAttribute("pedido", pedido);
        return "pedidos/formulario";
    }

    @GetMapping("/pedidos/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) {
        pedidoServicio.eliminar(id);
        return "redirect:/pedidos";
    }
}
package mintic.misiontic.ciclo3.servicio;

import mintic.misiontic.ciclo3.modelo.Pedido;
import java.util.List;

public interface IPedidoServicio {
    List<Pedido> listarPedidos();
    void guardar(Pedido pedido);
    void eliminar(Long id);
    Pedido buscar(Long id);
}
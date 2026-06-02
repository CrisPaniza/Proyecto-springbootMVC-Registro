package mintic.misiontic.ciclo3.servicio;

import mintic.misiontic.ciclo3.dao.IPedidoCrud;
import mintic.misiontic.ciclo3.modelo.Pedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PedidoServicioImp implements IPedidoServicio {

    @Autowired
    IPedidoCrud pedidoCrud;

    @Transactional(readOnly = true)
    @Override
    public List<Pedido> listarPedidos() {
        return (List<Pedido>) pedidoCrud.findAll();
    }

    @Transactional
    @Override
    public void guardar(Pedido pedido) {
        pedidoCrud.save(pedido);
    }

    @Transactional
    @Override
    public void eliminar(Long id) {
        pedidoCrud.deleteById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public Pedido buscar(Long id) {
        return pedidoCrud.findById(id).orElse(null);
    }
}
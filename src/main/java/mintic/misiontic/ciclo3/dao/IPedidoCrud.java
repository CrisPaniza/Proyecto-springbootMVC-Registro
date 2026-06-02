package mintic.misiontic.ciclo3.dao;

import mintic.misiontic.ciclo3.modelo.Pedido;
import org.springframework.data.repository.CrudRepository;

public interface IPedidoCrud extends CrudRepository<Pedido, Long> {
}
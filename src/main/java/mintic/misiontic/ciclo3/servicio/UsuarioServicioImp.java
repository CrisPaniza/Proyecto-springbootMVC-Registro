package mintic.misiontic.ciclo3.servicio;

import java.util. List;
import mintic.misiontic.ciclo3.modelo.Usuario;
import mintic.misiontic.ciclo3.dao.IUsuarioCrud;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation. Transactional;

public class UsuarioServicioImp implements IUsuarioServicio {

    @Autowired
    IUsuarioCrud crudUser;

    @Transactional (readOnly = true)
    @Override
    public List<Usuario> listarUsuarios () {
        return (List<Usuario>) crudUser.findAll();
    }
    @Transactional
    @Override
    public void guardar (Usuario user) {
        crudUser.save(user);
    }
    @Transactional
    @Override
    public void eliminar (Usuario user) {
        crudUser.delete(user);
    }
    @Transactional (readOnly = true)
    @Override
    public Usuario buscar (Usuario user) {
        return crudUser.findById(user.getCedula()).orElse(null);
    }
}

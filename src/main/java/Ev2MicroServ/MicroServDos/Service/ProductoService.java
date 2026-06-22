package Ev2MicroServ.MicroServDos.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import Ev2MicroServ.MicroServDos.Model.Producto;
import Ev2MicroServ.MicroServDos.Repository.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repo;

    public List<Producto> listar() {
        return repo.findAll(); 
    }

    public void guardar(Producto p) {
        repo.save(p); 
    }

    public void eliminar(Integer IdProducto) {
        repo.deleteById(IdProducto); 
    }

}
